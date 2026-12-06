import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.ScenarioUI as UI

try {
    AuthKeywords.loginAsAdmin()
    AuthKeywords.navigateTo('/attributes')
    UI.select('attribute-type', 'Xuất xứ')
    UI.rowHas('vn', 'Việt Nam')
    UI.select('attribute-type', 'Màu sắc')
    UI.rowHas('black', 'Đen')
    UI.rowMissing('vn')
} finally {
    WebUI.closeBrowser()
}
