import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.ScenarioUI as UI
import internal.GlobalVariable

try {
    AuthKeywords.submitLoginForm(GlobalVariable.ADMIN_USER, '')
    UI.rejected('Missing required fields: password')
    UI.route('/login')
    assert !UI.js("return localStorage.getItem('pttkpm_access_token')")
} finally {
    WebUI.closeBrowser()
}
