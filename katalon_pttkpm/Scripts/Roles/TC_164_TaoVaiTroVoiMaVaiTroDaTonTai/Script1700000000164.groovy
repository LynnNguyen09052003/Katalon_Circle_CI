import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.ScenarioUI as UI

try {
    AuthKeywords.loginAsAdmin()
    AuthKeywords.navigateTo('/roles')
    String code = 'sales_staff'
    UI.fill(['role-code': code, 'role-name': 'Vai trò ' + code, 'role-description': 'Mô tả ban đầu'])
    UI.submit('role-code')
    UI.rejected('Role code already exists')
    UI.rowHas(code, 'Nhân viên bán hàng')
} finally {
    WebUI.closeBrowser()
}
