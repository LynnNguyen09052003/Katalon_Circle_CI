package com.pttkpm.common

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.common.WebUiCommonHelper
import com.kms.katalon.core.webui.driver.DriverFactory
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.common.WebUIHelper as H
import org.openqa.selenium.JavascriptExecutor
import org.openqa.selenium.Keys
import org.openqa.selenium.WebElement
import org.openqa.selenium.support.ui.Select
import java.awt.image.BufferedImage
import javax.imageio.ImageIO

class ScenarioUI {
    static final int TIMEOUT = 10
    static final String SUCCESS = "//*[@role='alert' and contains(@class,'shell-alert--success')]"
    static final String ERROR = "//*[@role='alert' and contains(@class,'shell-alert--error')]"

    static void visible(String xpath) {
        assert WebUI.waitForElementVisible(H.xpath(xpath), TIMEOUT, FailureHandling.OPTIONAL) :
            "Expected a visible element matching ${xpath}"
    }

    static WebElement element(String xpath) {
        visible(xpath)
        return WebUiCommonHelper.findWebElement(H.xpath(xpath), TIMEOUT)
    }

    static void click(String xpath) {
        visible(xpath)
        WebUI.click(H.xpath(xpath), FailureHandling.STOP_ON_FAILURE)
    }

    static String byId(String id) {
        return "//*[@id='${id}']"
    }

    static void fill(Map<String, String> fields) {
        fields.each { id, value ->
            TestObject input = H.byId(id)
            visible(byId(id))
            if (value) {
                WebUI.setText(input, value, FailureHandling.STOP_ON_FAILURE)
            } else if (WebUI.getAttribute(input, 'value')) {
                WebUI.sendKeys(input, Keys.chord(Keys.CONTROL, 'a') + Keys.BACK_SPACE, FailureHandling.STOP_ON_FAILURE)
            }
            assert WebUI.getAttribute(input, 'value') == value : "Unexpected value for ${id}"
        }
    }

    static void select(String id, String label) {
        String option = "${byId(id)}/option" +
            (label == null ? "[@value!=''][1]" : "[normalize-space(.)=${literal(label)}]")
        assert WebUI.waitForElementPresent(H.xpath(option), TIMEOUT, FailureHandling.OPTIONAL) :
            "Option ${label ?: '(first data option)'} is missing from ${id}"
        String value = WebUI.getAttribute(H.xpath(option), 'value')
        WebUI.selectOptionByValue(H.byId(id), value, false, FailureHandling.STOP_ON_FAILURE)
        assert new Select(element(byId(id))).firstSelectedOption.getAttribute('value') == value
    }

    static String literal(String value) {
        if (!value.contains("'")) {
            return "'${value}'"
        }
        if (!value.contains('"')) {
            return '"'+ value + '"'
        }
        return "concat(" + value.split("'", -1).collect { "'${it}'" }.join(", \"'\", ") + ")"
    }

    static String button(String label) {
        return "//button[normalize-space(.)=${literal(label)}]"
    }

    static String action(String label) {
        return "//button[@aria-label=${literal(label)}]"
    }

    static String form(String field) {
        return "${byId(field)}/ancestor::form[1]"
    }

    static String section(String heading) {
        return "//h2[normalize-space(.)=${literal(heading)}]/ancestor::section[1]"
    }

    static void submit(String field) {
        click("${form(field)}//button[@type='submit']")
    }

    static void invalidFieldOrRejected(String field) {
        WebElement input = element(byId(field))
        if (js('return arguments[0].willValidate && !arguments[0].validity.valid', input)) {
            assert !exists(SUCCESS)
        } else {
            rejected()
        }
    }

    static void rejected(String expected = null) {
        visible(ERROR)
        if (expected) {
            String message = element(ERROR).text
            assert message.toLowerCase().contains(expected.toLowerCase()) : "Unexpected validation error: ${message}"
        }
        assert !exists(SUCCESS)
    }

    static String row(String key) {
        return "//table/tbody/tr[td[normalize-space(.)=${literal(key)}]]"
    }

    static void rowHas(String key, String... values) {
        String xpath = row(key)
        values.each { value -> xpath += "[td[normalize-space(.)=${literal(value)}]]" }
        visible(xpath)
    }

    static void saved(String key, String... values) {
        visible(SUCCESS)
        rowHas(key, *values)
    }

    static void rowMissing(String key) {
        assert !exists(row(key)) : "Unexpected row for ${key}"
    }

    static boolean exists(String xpath) {
        return js("""
            return !!document.evaluate(arguments[0], document, null, XPathResult.FIRST_ORDERED_NODE_TYPE, null)
                .singleNodeValue;
        """, xpath) as boolean
    }

    static void date(String id, String value) {
        WebElement input = element(byId(id))
        js("""
            const input = arguments[0];
            Object.getOwnPropertyDescriptor(HTMLInputElement.prototype, 'value').set.call(input, arguments[1]);
            input.dispatchEvent(new Event('input', { bubbles: true }));
            input.dispatchEvent(new Event('change', { bubbles: true }));
        """, input, value)
        assert input.getAttribute('value') == value
    }

    static Object js(String script, Object... args) {
        return ((JavascriptExecutor) DriverFactory.getWebDriver()).executeScript(script, args)
    }

    static void route(String path) {
        awaitCondition("Expected route ${path}") { js('return location.pathname') == path }
    }

    static void awaitCondition(String message, Closure condition) {
        long deadline = System.nanoTime() + java.util.concurrent.TimeUnit.SECONDS.toNanos(TIMEOUT)
        while (!condition()) {
            assert System.nanoTime() < deadline : message
            Thread.sleep(100)
        }
    }

    static void pauseLoginResponse() {
        js("""
            const originalFetch = window.fetch;
            const held = new Promise(resolve => { window.resumeScenarioLogin = resolve; });
            window.fetch = async function (url, options) {
                const response = await originalFetch.call(this, url, options);
                if (options?.method === 'POST' && new URL(url, location.href).pathname.endsWith('/auth/login')) {
                    window.fetch = originalFetch;
                    await held;
                }
                return response;
            };
        """)
    }

    static String unusedCapacity() {
        List values = js("return Array.from(document.querySelectorAll('table tbody tr td:first-child'), cell => cell.textContent.trim())") as List
        return (32..65536).find { !values.contains("${it} GB".toString()) }.toString()
    }

    static void modelForm(String code, String name, String skipped, String brand) {
        fill(['product-model-code': code, 'product-model-name': name])
        ['product-brand': brand, 'product-origin': 'Mỹ', 'product-os': 'iOS'].each { id, label ->
            if (id != skipped) {
                select(id, label)
            }
        }
    }

    static void variantForm(String code, String model, String skipped, String purchasePrice, String sellingPrice) {
        fill(['variant-code': code, 'variant-purchase-price': purchasePrice, 'variant-selling-price': sellingPrice])
        ['variant-model': model, 'variant-ram': '8 GB', 'variant-rom': '256 GB', 'variant-color': 'Đen'].each { id, label ->
            if (id != skipped) {
                select(id, label)
            }
        }
    }

    static void imageLoaded(String key) {
        WebElement image = element(row(key) + "//img[contains(@class, 'product-thumbnail')]")
        awaitCondition("Thumbnail failed to load for ${key}") {
            js('return arguments[0].complete && arguments[0].naturalWidth > 0', image)
        }
    }

    static String dateDisplay(String timestamp) {
        return js("""
            const date = new Date(arguments[0]);
            const pad = value => String(value).padStart(2, '0');
            return [pad(date.getDate()), pad(date.getMonth() + 1), date.getFullYear()].join('/') +
                ' ' + [pad(date.getHours()), pad(date.getMinutes())].join(':');
        """, timestamp) as String
    }

    static long dashboardRevenue() {
        String amount = "//span[normalize-space(.)='Doanh thu đã ghi nhận']/following-sibling::strong"
        awaitCondition('Dashboard did not show a loaded revenue amount') {
            element(amount).text ==~ /[0-9.]+ đ/
        }
        return element(amount).text.replaceAll(/[^0-9]/, '').toLong()
    }

    static void verifyStockAdjustmentValidation() {
        String adjustment = "//form[.//label[normalize-space(.)='Số lượng điều chỉnh']]"
        assert WebUI.waitForElementVisible(H.xpath(adjustment), TIMEOUT, FailureHandling.OPTIONAL) :
            'TC_172 requires a stock adjustment form, which is unavailable on the inventory page'
        WebElement quantity = element(adjustment + "//input[@type='number']")
        String id = quantity.getAttribute('id')
        fill([(id): '-50'])
        click(adjustment + "//button[@type='submit']")
        invalidFieldOrRejected(id)
    }

    static void observePost(String endpoint) {
        js("""
            const path = arguments[0];
            window.scenarioResponse = null;
            const originalFetch = window.fetch;
            window.fetch = async function (url, options) {
                const response = await originalFetch.call(this, url, options);
                if (options?.method === 'POST' && new URL(url, location.href).pathname.endsWith(path)) {
                    window.fetch = originalFetch;
                    window.scenarioResponse = await response.clone().json();
                }
                return response;
            };
        """, endpoint)
    }

    static Map postedData() {
        awaitCondition('The browser did not receive a create response') {
            js('return window.scenarioResponse !== null')
        }
        Map response = js('return window.scenarioResponse') as Map
        assert response?.data instanceof Map : 'Expected a successful create response'
        return response.data as Map
    }

    static void exportWorkbook(String xpath, String filePrefix) {
        js("""
            const originalClick = HTMLAnchorElement.prototype.click;
            const originalCreate = URL.createObjectURL;
            const blobs = new Map();
            window.scenarioDownload = null;
            URL.createObjectURL = function (blob) {
                const url = originalCreate.call(this, blob);
                blobs.set(url, blob);
                return url;
            };
            HTMLAnchorElement.prototype.click = function () {
                if (this.download) {
                    HTMLAnchorElement.prototype.click = originalClick;
                    URL.createObjectURL = originalCreate;
                    const blob = blobs.get(this.href);
                    blob?.slice(0, 4).arrayBuffer().then(bytes => {
                        window.scenarioDownload = {
                            name: this.download,
                            size: blob.size,
                            zip: Array.from(new Uint8Array(bytes)).join(',')
                        };
                    });
                }
                return originalClick.call(this);
            };
        """)
        click(xpath)
        Map download = null
        awaitCondition('Browser did not initiate a workbook download') {
            download = js('return window.scenarioDownload') as Map
            download != null
        }
        assert download?.name?.startsWith(filePrefix) && download.name.endsWith('.xlsx') :
            "Unexpected workbook download: ${download}"
        assert download.size > 4 && download.zip == '80,75,3,4' : 'Expected a nonempty XLSX workbook'
    }

    static void withImageUpload(String fixture, int minimumBytes = 0, Closure scenario) {
        File file = File.createTempFile('pttkpm-', fixture == 'text' ? '.txt' : '.png')
        try {
            if (fixture == 'text') {
                file.text = 'Plain text upload fixture'
            } else {
                assert ImageIO.write(new BufferedImage(1, 1, BufferedImage.TYPE_INT_RGB), 'png', file)
            }
            // Keep the fixture in the browser session, including when Chrome runs on TestCloud.
            js('''
                const [input, name, type, content, minimumSize] = arguments;
                const fixture = Uint8Array.from(atob(content), char => char.charCodeAt(0));
                const bytes = new Uint8Array(Math.max(fixture.length, minimumSize));
                bytes.set(fixture);
                const transfer = new DataTransfer();
                transfer.items.add(new File([bytes], name, { type }));
                input.files = transfer.files;
                input.dispatchEvent(new Event('change', { bubbles: true }));
            ''', element(byId('product-image')), file.name,
                fixture == 'text' ? 'text/plain' : 'image/png', file.bytes.encodeBase64().toString(), minimumBytes)
            scenario.call()
        } finally {
            file.delete()
        }
    }
}
