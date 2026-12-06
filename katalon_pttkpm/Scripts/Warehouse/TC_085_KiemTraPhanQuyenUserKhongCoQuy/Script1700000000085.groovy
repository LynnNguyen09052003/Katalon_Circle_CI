import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.ScenarioUI as UI
import internal.GlobalVariable

try {
    AuthKeywords.loginWith('cskh01', GlobalVariable.ADMIN_PASS)
    UI.visible("//div[contains(@class,'shell-user-chip') and contains(.,'Nhân viên CSKH')]")
    AuthKeywords.navigateTo('/imports')
    UI.route('/dashboard')
    assert !UI.js("return document.getElementById('import-code')")
} finally {
    WebUI.closeBrowser()
}
