import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.DataGenerator as Data
import com.pttkpm.common.ScenarioUI as UI

try {
    AuthKeywords.loginAsAdmin()
    AuthKeywords.navigateTo('/accounts')
    String username = Data.generateRandomCode('user')
    UI.fill(['account-username': username, 'account-password': 'Abc@12345'])
    UI.select('account-role', 'Nhân viên bán hàng')
    UI.submit('account-username')
    UI.rejected('Employee not found')
    UI.rowMissing(username)
} finally {
    WebUI.closeBrowser()
}
