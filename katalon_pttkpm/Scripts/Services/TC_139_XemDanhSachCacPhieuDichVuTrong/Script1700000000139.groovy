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
    Warehouse.ticketForm(code, imei, 'Bảo hành', issue)
    UI.submit('service-code')
    UI.saved(code, imei, 'Bảo hành', 'received', issue)
    WebUI.refresh()
    UI.rowHas(code, imei, 'Bảo hành', 'received', issue)
    UI.visible(UI.action('Hoàn tất ' + code))
} finally {
    WebUI.closeBrowser()
}
