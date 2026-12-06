import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.ScenarioUI as UI
import internal.GlobalVariable

try {
    AuthKeywords.loginWith(GlobalVariable.WAREHOUSE_USER, GlobalVariable.ADMIN_PASS)
    UI.visible("//div[contains(@class,'shell-user-chip') and contains(.,'Quản lý kho')]")
    UI.route('/dashboard')
} finally {
    WebUI.closeBrowser()
}
