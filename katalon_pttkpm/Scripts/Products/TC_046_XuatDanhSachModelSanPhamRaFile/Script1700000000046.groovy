import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.ScenarioUI as UI

try {
    AuthKeywords.loginAsAdmin()
    AuthKeywords.navigateTo('/products')
    UI.rowHas('IP14PM', 'iPhone 14 Pro Max')
    UI.exportWorkbook(UI.section('Danh sách model') + UI.button('Xuất Excel'), 'danh-sach-model-san-pham')
} finally {
    WebUI.closeBrowser()
}
