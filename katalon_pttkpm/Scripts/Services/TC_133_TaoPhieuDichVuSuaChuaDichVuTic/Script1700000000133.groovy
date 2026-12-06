import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.DataGenerator as Data
import com.pttkpm.common.ScenarioUI as UI
import com.pttkpm.warehouse.WarehouseScenarios as Warehouse

try {
    AuthKeywords.loginAsAdmin()
    String imei = Warehouse.soldDevice()
    AuthKeywords.navigateTo('/services')
    String code = Data.generateRandomCode('SV')
    String issue = 'Kiểm tra thiết bị ' + code
    Warehouse.ticketForm(code, imei, 'Sửa chữa', issue)
    UI.submit('service-code')
    UI.saved(code, imei, 'Sửa chữa', 'received', issue)
} finally {
    WebUI.closeBrowser()
}
