import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.DataGenerator as Data
import com.pttkpm.common.ScenarioUI as UI
import internal.GlobalVariable

try {
    AuthKeywords.submitLoginForm(Data.generateRandomCode('unknown'), GlobalVariable.ADMIN_PASS)
    UI.rejected('Invalid username or password')
    UI.route('/login')
    assert !UI.js("return localStorage.getItem('pttkpm_access_token')")
} finally {
    WebUI.closeBrowser()
}
