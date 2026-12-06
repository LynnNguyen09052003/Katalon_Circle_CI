import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.ScenarioUI as UI
import internal.GlobalVariable

try {
    AuthKeywords.loginWith('sales01', GlobalVariable.ADMIN_PASS)
    UI.visible("//div[contains(@class,'shell-user-chip') and contains(.,'Nhân viên bán hàng')]")
    AuthKeywords.navigateTo('/roles')
    UI.route('/dashboard')
    assert !UI.js("return document.getElementById('role-code')")
} finally {
    WebUI.closeBrowser()
}
