import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.ScenarioUI as UI

try {
    AuthKeywords.loginAsAdmin()
    UI.visible("//div[contains(@class,'shell-user-chip') and contains(.,'Quản trị viên')]")
    UI.route('/dashboard')
} finally {
    WebUI.closeBrowser()
}
