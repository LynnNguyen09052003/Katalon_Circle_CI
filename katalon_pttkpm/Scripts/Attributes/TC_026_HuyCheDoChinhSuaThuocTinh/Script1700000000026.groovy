import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.DataGenerator as Data
import com.pttkpm.common.ScenarioUI as UI

try {
    AuthKeywords.loginAsAdmin()
    AuthKeywords.navigateTo('/attributes')
    String code = Data.generateRandomCode('AT')
    String name = 'Thuộc tính ' + code
    UI.select('attribute-type', 'Thương hiệu')
    UI.fill(['attribute-code': code, 'attribute-name': name])
    UI.submit('attribute-code')
    UI.saved(code, name, 'Đang hoạt động')
    UI.click(UI.action('Sửa ' + code))
    UI.fill(['attribute-name': 'Tên mới ' + code])
    UI.click(UI.button('Hủy chỉnh sửa'))
    UI.rowHas(code, name)
    assert UI.element(UI.byId('attribute-name')).getAttribute('value') == ''
} finally {
    WebUI.closeBrowser()
}
