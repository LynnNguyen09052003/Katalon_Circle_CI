import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.DataGenerator as Data
import com.pttkpm.common.ScenarioUI as UI

try {
    AuthKeywords.loginAsAdmin()
    AuthKeywords.navigateTo('/products')
    String code = Data.generateRandomCode('MDL')
    UI.modelForm(code, 'Model ' + code, '', 'Apple')
    UI.submit('product-model-code')
    UI.saved(code, 'Model ' + code)
    UI.click(UI.action('Sửa model ' + code))
    assert UI.element(UI.byId('product-model-name')).getAttribute('value') == 'Model ' + code
    UI.fill(['product-model-name': 'Model mới ' + code])
    UI.select('product-brand', 'Samsung')
    UI.submit('product-model-code')
    UI.saved(code, 'Model mới ' + code, 'Samsung')
} finally {
    WebUI.closeBrowser()
}
