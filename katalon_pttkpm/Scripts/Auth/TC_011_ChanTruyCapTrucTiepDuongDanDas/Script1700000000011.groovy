import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.ScenarioUI as UI

try {
    WebUI.openBrowser('')
    AuthKeywords.navigateTo('/dashboard')
    UI.visible(UI.byId('username'))
    UI.route('/login')
    assert !UI.js("return document.querySelector('.shell-topbar')")
} finally {
    WebUI.closeBrowser()
}
