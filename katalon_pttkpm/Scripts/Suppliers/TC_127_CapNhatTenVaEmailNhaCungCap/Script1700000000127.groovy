import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.DataGenerator as Data
import com.pttkpm.common.ScenarioUI as UI

try {
    AuthKeywords.loginAsAdmin()
    AuthKeywords.navigateTo('/suppliers')
    String code = Data.generateRandomCode('SUPPLIER')
    String name = 'Kiểm thử ' + code
    UI.fill(['supplier-code': code, 'supplier-name': name, 'supplier-phone': Data.generateRandomPhone(), 'supplier-email': Data.generateRandomEmail('supplier')])
    UI.submit('supplier-code')
    UI.saved(code, name)
    UI.click(UI.action('Sửa ' + code))
    String updatedName = 'Đã sửa ' + code
    String updatedContact = Data.generateRandomEmail('updated')
    UI.fill(['supplier-name': updatedName, 'supplier-email': updatedContact])
    UI.submit('supplier-code')
    UI.saved(code, updatedName, updatedContact)
} finally {
    WebUI.closeBrowser()
}
