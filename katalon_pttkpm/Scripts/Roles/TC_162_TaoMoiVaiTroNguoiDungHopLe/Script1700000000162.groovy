import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.DataGenerator as Data
import com.pttkpm.common.ScenarioUI as UI

try {
    AuthKeywords.loginAsAdmin()
    AuthKeywords.navigateTo('/roles')
    String code = Data.generateRandomCode('role')
    UI.fill(['role-code': code, 'role-name': 'Vai trò ' + code, 'role-description': 'Mô tả ban đầu'])
    UI.submit('role-code')
    UI.saved(code, 'Vai trò ' + code, 'Mô tả ban đầu')
} finally {
    WebUI.closeBrowser()
}
