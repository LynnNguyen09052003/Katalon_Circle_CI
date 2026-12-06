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
    UI.click(UI.action('Sửa ' + code))
    String updatedName = 'Đã sửa ' + code
    String updatedContact = Data.generateRandomPhone()
    UI.fill(['customer-name': updatedName, 'customer-phone': updatedContact])
    UI.submit('customer-code')
    UI.saved(code, updatedName, updatedContact)
} finally {
    WebUI.closeBrowser()
}
