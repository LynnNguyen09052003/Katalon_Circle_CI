import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.ScenarioUI as UI

try {
    AuthKeywords.loginAsAdmin()
    AuthKeywords.navigateTo('/suppliers')
    UI.rowHas('SUP001', 'Apple Việt Nam')
    UI.exportWorkbook(UI.button('Xuất Excel'), 'danh-sach-nha-cung-cap')
} finally {
    WebUI.closeBrowser()
}
