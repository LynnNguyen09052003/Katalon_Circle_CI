import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.ScenarioUI as UI

try {
    AuthKeywords.loginAsAdmin()
    AuthKeywords.navigateTo('/customers')
    UI.rowHas('CUS001', 'Nguyễn Văn A')
    UI.exportWorkbook(UI.button('Xuất Excel'), 'danh-sach-khach-hang')
} finally {
    WebUI.closeBrowser()
}
