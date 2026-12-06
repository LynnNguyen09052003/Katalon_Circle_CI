import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.ScenarioUI as UI

try {
    AuthKeywords.loginAsAdmin()
    AuthKeywords.navigateTo('/imports')
    UI.visible(UI.byId('import-variant-0'))
    assert !UI.element(UI.button('Xóa dòng')).enabled
    assert !UI.js("return document.getElementById('import-variant-1')")
} finally {
    WebUI.closeBrowser()
}
