import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.DataGenerator as Data
import com.pttkpm.common.ScenarioUI as UI

try {
    AuthKeywords.loginAsAdmin()
    AuthKeywords.navigateTo('/employees')
    String employeeCode = Data.generateRandomCode('EMP')
    String employeeName = 'Nhân viên ' + employeeCode
    UI.fill(['employee-code': employeeCode, 'employee-full-name': employeeName, 'employee-phone': Data.generateRandomPhone(), 'employee-email': Data.generateRandomEmail('employee')])
    UI.submit('employee-code')
    UI.saved(employeeCode, employeeName)
    AuthKeywords.navigateTo('/accounts')
    String username = Data.generateRandomCode('user')
    UI.fill(['account-username': username, 'account-password': 'Abc@12345'])
    UI.select('account-employee', employeeCode + ' - ' + employeeName)
    UI.select('account-role', 'Nhân viên bán hàng')
    UI.submit('account-username')
    UI.saved(username, employeeName, 'Nhân viên bán hàng', 'Đang hoạt động')
    UI.click(UI.action('Khóa ' + username))
    UI.saved(username, 'Đã khóa')
    AuthKeywords.logout()
    AuthKeywords.submitLoginForm(username, 'Abc@12345')
    UI.rejected('Account is inactive')
    UI.route('/login')
} finally {
    WebUI.closeBrowser()
}
