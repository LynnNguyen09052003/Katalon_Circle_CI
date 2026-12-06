import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.ScenarioUI as UI

try {
    AuthKeywords.loginAsAdmin()
    AuthKeywords.navigateTo('/products')
    UI.rowHas('IP14PM-8-256-BLACK')
    UI.exportWorkbook(UI.section('Danh sách biến thể') + UI.button('Xuất Excel'), 'danh-sach-bien-the-san-pham')
} finally {
    WebUI.closeBrowser()
}
