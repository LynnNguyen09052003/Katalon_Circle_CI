import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.DataGenerator as Data
import com.pttkpm.common.ScenarioUI as UI

try {
    AuthKeywords.loginAsAdmin()
    AuthKeywords.navigateTo('/employees')
    String code = Data.generateRandomCode('EMPLOYEE')
    String name = 'Kiểm thử ' + code
    UI.fill(['employee-code': code, 'employee-full-name': name, 'employee-phone': Data.generateRandomPhone(), 'employee-email': Data.generateRandomEmail('employee')])
    UI.submit('employee-code')
    UI.saved(code, name)
    UI.click(UI.action('Ngưng ' + code))
    UI.rowHas(code, 'Ngưng hoạt động')
    UI.click(UI.action('Kích hoạt ' + code))
    UI.rowHas(code, 'Đang hoạt động')
} finally {
    WebUI.closeBrowser()
}
