import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.ScenarioUI as UI

try {
    AuthKeywords.loginAsAdmin()
    AuthKeywords.navigateTo('/attributes')
    UI.rowHas('apple', 'Apple')
    UI.exportWorkbook(UI.button('Xuất Excel'), 'danh-sach-thương-hiệu')
} finally {
    WebUI.closeBrowser()
}
