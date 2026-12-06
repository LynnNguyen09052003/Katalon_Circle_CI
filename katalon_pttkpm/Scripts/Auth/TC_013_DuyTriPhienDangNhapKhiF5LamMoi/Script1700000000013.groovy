import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.ScenarioUI as UI

try {
    AuthKeywords.loginAsAdmin()
    WebUI.refresh()
    UI.visible("//header[contains(@class,'shell-topbar')]")
    UI.route('/dashboard')
} finally {
    WebUI.closeBrowser()
}
