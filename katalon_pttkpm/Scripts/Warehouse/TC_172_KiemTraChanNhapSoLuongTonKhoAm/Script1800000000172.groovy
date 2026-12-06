import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.ScenarioUI as UI

try {
    AuthKeywords.loginAsAdmin()
    AuthKeywords.navigateTo('/products')
    UI.rowHas('353123456789002', 'Còn trong kho')
    UI.verifyStockAdjustmentValidation()
} finally {
    WebUI.closeBrowser()
}
