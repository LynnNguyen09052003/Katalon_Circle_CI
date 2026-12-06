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
    String variant = Data.generateRandomCode('VAR')
    UI.variantForm(variant, 'Model ' + code, '', '20000000', '25000000')
    UI.submit('variant-code')
    UI.saved(variant, 'Model ' + code, '25.000.000 đ')
    UI.click(UI.action('Ngưng biến thể ' + variant))
    UI.rowHas(variant, 'Ngưng hoạt động')
    UI.click(UI.action('Kích hoạt biến thể ' + variant))
    UI.rowHas(variant, 'Đang hoạt động')
} finally {
    WebUI.closeBrowser()
}
