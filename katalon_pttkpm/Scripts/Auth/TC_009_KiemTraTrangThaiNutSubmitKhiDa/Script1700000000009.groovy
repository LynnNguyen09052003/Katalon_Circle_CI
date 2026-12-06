import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.ScenarioUI as UI
import internal.GlobalVariable

try {
    WebUI.openBrowser('')
    AuthKeywords.navigateTo('/login')
    UI.fill([username: GlobalVariable.ADMIN_USER, password: GlobalVariable.ADMIN_PASS])
    UI.pauseLoginResponse()
    UI.submit('username')
    assert !UI.element(UI.button('Đang xác thực...')).enabled
    UI.js('window.resumeScenarioLogin()')
    UI.route('/dashboard')
} finally {
    WebUI.closeBrowser()
}
