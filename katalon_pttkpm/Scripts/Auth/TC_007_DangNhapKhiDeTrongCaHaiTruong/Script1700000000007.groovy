import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.ScenarioUI as UI

try {
    AuthKeywords.submitLoginForm('', '')
    UI.rejected('Missing required fields: username, password')
    UI.route('/login')
    assert !UI.js("return localStorage.getItem('pttkpm_access_token')")
} finally {
    WebUI.closeBrowser()
}
