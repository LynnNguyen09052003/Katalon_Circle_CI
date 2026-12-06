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
    UI.click(UI.action('Ngưng ' + code))
    UI.rowHas(code, 'Ngưng hoạt động')
    UI.click(UI.action('Kích hoạt ' + code))
    UI.rowHas(code, 'Đang hoạt động')
} finally {
    WebUI.closeBrowser()
}
