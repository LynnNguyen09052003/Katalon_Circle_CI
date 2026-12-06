import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.ScenarioUI as UI
import internal.GlobalVariable

try {
    WebUI.openBrowser('')
    AuthKeywords.navigateTo('/customers')
    UI.visible(UI.byId('username'))
    UI.route('/login')
    UI.fill([username: GlobalVariable.ADMIN_USER, password: GlobalVariable.ADMIN_PASS])
    UI.submit('username')
    UI.visible(UI.byId('customer-code'))
    UI.route('/customers')
} finally {
    WebUI.closeBrowser()
}
