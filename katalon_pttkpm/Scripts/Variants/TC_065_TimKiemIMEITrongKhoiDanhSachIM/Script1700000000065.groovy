import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.ScenarioUI as UI

try {
    AuthKeywords.loginAsAdmin()
    AuthKeywords.navigateTo('/products')
    UI.rowHas('353123456789002')
    UI.fill(['inventory-search': '353123456789002'])
    UI.rowHas('353123456789002', 'IP14PM-8-256-BLACK')
    UI.rowMissing('352234567890002')
} finally {
    WebUI.closeBrowser()
}
