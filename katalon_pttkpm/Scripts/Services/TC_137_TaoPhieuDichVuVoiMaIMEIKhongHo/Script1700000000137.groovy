import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.DataGenerator as Data
import com.pttkpm.common.ScenarioUI as UI
import com.pttkpm.warehouse.WarehouseScenarios as Warehouse

try {
    AuthKeywords.loginAsAdmin()
    AuthKeywords.navigateTo('/services')
    String code = Data.generateRandomCode('SV')
    String issue = 'Kiểm tra thiết bị ' + code
    UI.select('service-imei', '353123456789001')
    String invalidImei = 'IMEI-KHONG-HOP-LE'
    assert !new org.openqa.selenium.support.ui.Select(UI.element(UI.byId('service-imei'))).options.any { it.text == invalidImei }
    UI.select('service-imei', 'Chọn IMEI đã bán')
    Warehouse.ticketForm(code, null, 'Bảo hành', issue)
    UI.submit('service-code')
    UI.rejected('Missing required fields: imei')
    UI.rowMissing(code)
} finally {
    WebUI.closeBrowser()
}
