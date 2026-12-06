import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.ScenarioUI as UI

try {
    AuthKeywords.loginAsAdmin()
    AuthKeywords.logout()
    UI.visible(UI.byId('username'))
    UI.route('/login')
    AuthKeywords.navigateTo('/dashboard')
    UI.visible(UI.byId('username'))
    UI.route('/login')
} finally {
    WebUI.closeBrowser()
}
