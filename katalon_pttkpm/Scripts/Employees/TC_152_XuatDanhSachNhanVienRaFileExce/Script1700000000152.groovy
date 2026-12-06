import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.ScenarioUI as UI

try {
    AuthKeywords.loginAsAdmin()
    AuthKeywords.navigateTo('/employees')
    UI.rowHas('EMP001', 'Nguyễn Thị Mai')
    UI.exportWorkbook(UI.button('Xuất Excel'), 'danh-sach-nhan-vien')
} finally {
    WebUI.closeBrowser()
}
