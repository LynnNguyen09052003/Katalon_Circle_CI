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
    UI.click(UI.action('Ngưng model ' + code))
    UI.rowHas(code, 'Ngưng hoạt động')
    UI.click(UI.action('Kích hoạt model ' + code))
    UI.rowHas(code, 'Đang hoạt động')
} finally {
    WebUI.closeBrowser()
}
