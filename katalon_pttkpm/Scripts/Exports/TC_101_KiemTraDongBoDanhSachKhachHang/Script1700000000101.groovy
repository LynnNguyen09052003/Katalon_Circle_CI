import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.DataGenerator as Data
import com.pttkpm.common.ScenarioUI as UI

try {
    AuthKeywords.loginAsAdmin()
    AuthKeywords.navigateTo('/customers')
    String code = Data.generateRandomCode('CUS')
    String name = 'Khách ' + code
    UI.fill(['customer-code': code, 'customer-name': name, 'customer-phone': Data.generateRandomPhone(), 'customer-email': Data.generateRandomEmail('cus')])
    UI.submit('customer-code')
    UI.saved(code, name)
    AuthKeywords.navigateTo('/exports')
    UI.select('export-customer', name)
} finally {
    WebUI.closeBrowser()
}
