import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.DataGenerator as Data
import com.pttkpm.common.ScenarioUI as UI

try {
    AuthKeywords.loginAsAdmin()
    AuthKeywords.navigateTo('/products')
    String code = Data.generateRandomCode('MDL')
    String markup = '<em data-qa=pttkpm-marker>Model</em>'
    UI.modelForm(code, markup, '', 'Apple')
    UI.submit('product-model-code')
    UI.saved(code)
    WebUI.refresh()
    assert UI.element(UI.row(code)).text.contains('Model')
    assert !UI.js("return document.querySelector('[data-qa=pttkpm-marker]')")
} finally {
    WebUI.closeBrowser()
}
