import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.ScenarioUI as UI

try {
    AuthKeywords.loginAsAdmin()
    AuthKeywords.navigateTo('/products')
    String code = 'IP14PM'
    UI.modelForm(code, 'Tên khác', '', 'Apple')
    UI.submit('product-model-code')
    UI.rejected('already exists')
    UI.rowHas(code, 'iPhone 14 Pro Max')
} finally {
    WebUI.closeBrowser()
}
