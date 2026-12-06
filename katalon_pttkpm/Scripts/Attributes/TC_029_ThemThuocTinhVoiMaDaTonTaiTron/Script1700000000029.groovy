import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.ScenarioUI as UI

try {
    AuthKeywords.loginAsAdmin()
    AuthKeywords.navigateTo('/attributes')
    String code = 'apple'
    String name = 'Tên khác'
    UI.select('attribute-type', 'Thương hiệu')
    UI.fill(['attribute-code': code, 'attribute-name': name])
    UI.submit('attribute-code')
    UI.rejected('already exists')
    UI.rowHas(code, 'Apple')
} finally {
    WebUI.closeBrowser()
}
