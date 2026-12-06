import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.DataGenerator as Data
import com.pttkpm.common.ScenarioUI as UI

try {
    AuthKeywords.loginAsAdmin()
    AuthKeywords.navigateTo('/products')
    String code = Data.generateRandomCode('MDL')
    UI.modelForm(code, 'Model ' + code, '', 'Apple')
    UI.withImageUpload('png', 5 * 1024 * 1024 + 1) {
        UI.submit('product-model-code')
        UI.rejected('File too large')
        UI.rowHas(code, 'Chưa có ảnh')
    }
} finally {
    WebUI.closeBrowser()
}
