import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.DataGenerator as Data
import com.pttkpm.common.ScenarioUI as UI

try {
    AuthKeywords.loginAsAdmin()
    AuthKeywords.navigateTo('/customers')
    String code = Data.generateRandomCode('CUSTOMER')
    String name = 'Kiểm thử ' + code
    UI.fill(['customer-code': code, 'customer-name': name, 'customer-phone': Data.generateRandomPhone(), 'customer-email': Data.generateRandomEmail('customer')])
    UI.submit('customer-code')
    UI.saved(code, name)
    UI.click(UI.action('Ngưng ' + code))
    UI.rowHas(code, 'Ngưng hoạt động')
    UI.click(UI.action('Kích hoạt ' + code))
    UI.rowHas(code, 'Đang hoạt động')
} finally {
    WebUI.closeBrowser()
}
