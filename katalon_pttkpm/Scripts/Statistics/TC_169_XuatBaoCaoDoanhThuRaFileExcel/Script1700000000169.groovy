import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.ScenarioUI as UI

try {
    AuthKeywords.loginAsAdmin()
    AuthKeywords.navigateTo('/statistics')
    UI.rowHas('08/03/2026')
    UI.exportWorkbook(UI.button('Xuất doanh thu Excel'), 'bao-cao-doanh-thu')
} finally {
    WebUI.closeBrowser()
}
