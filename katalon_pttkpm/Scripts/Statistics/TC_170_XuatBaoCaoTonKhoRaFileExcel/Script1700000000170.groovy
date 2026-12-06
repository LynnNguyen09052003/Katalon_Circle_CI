import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.ScenarioUI as UI

try {
    AuthKeywords.loginAsAdmin()
    AuthKeywords.navigateTo('/statistics')
    UI.rowHas('IP14PM-8-256-BLACK')
    UI.exportWorkbook(UI.button('Xuất tồn kho Excel'), 'bao-cao-ton-kho')
} finally {
    WebUI.closeBrowser()
}
