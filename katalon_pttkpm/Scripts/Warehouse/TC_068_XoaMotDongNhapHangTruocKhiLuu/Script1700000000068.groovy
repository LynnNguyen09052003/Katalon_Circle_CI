import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.ScenarioUI as UI

try {
    AuthKeywords.loginAsAdmin()
    AuthKeywords.navigateTo('/imports')
    UI.click(UI.button('Thêm dòng nhập'))
    UI.visible(UI.byId('import-variant-1'))
    UI.click("(//button[normalize-space(.)='Xóa dòng'])[2]")
    UI.visible(UI.byId('import-variant-0'))
    assert !UI.js("return document.getElementById('import-variant-1')")
} finally {
    WebUI.closeBrowser()
}
