import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.ScenarioUI as UI

try {
    AuthKeywords.loginAsAdmin()
    AuthKeywords.navigateTo('/attributes')
    UI.select('attribute-type', 'RAM')
    UI.rowHas('6 GB')
    String size = UI.unusedCapacity()
    UI.fill(['attribute-size': size])
    UI.submit('attribute-size')
    UI.saved(size + ' GB')
} finally {
    WebUI.closeBrowser()
}
