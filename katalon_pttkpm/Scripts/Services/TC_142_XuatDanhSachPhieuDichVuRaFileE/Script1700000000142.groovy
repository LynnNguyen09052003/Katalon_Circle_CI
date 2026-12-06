import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.ScenarioUI as UI

try {
    AuthKeywords.loginAsAdmin()
    AuthKeywords.navigateTo('/services')
    UI.rowHas('SV0001')
    UI.exportWorkbook(UI.button('Xuất Excel'), 'danh-sach-phieu-dich-vu')
} finally {
    WebUI.closeBrowser()
}
