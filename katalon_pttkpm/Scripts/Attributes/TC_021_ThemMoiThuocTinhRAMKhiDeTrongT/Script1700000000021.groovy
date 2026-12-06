import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.ScenarioUI as UI

try {
    AuthKeywords.loginAsAdmin()
    AuthKeywords.navigateTo('/attributes')
    UI.select('attribute-type', 'RAM')
    UI.rowHas('6 GB')
    UI.submit('attribute-size')
    UI.rejected()
    UI.rowMissing('0 GB')
} finally {
    WebUI.closeBrowser()
}
