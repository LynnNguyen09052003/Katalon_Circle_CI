import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.DataGenerator as Data
import com.pttkpm.common.ScenarioUI as UI
import com.pttkpm.warehouse.WarehouseScenarios as Warehouse

try {
    AuthKeywords.loginAsAdmin()
    AuthKeywords.navigateTo('/imports')
    String code = Data.generateRandomCode('PO')
    String imei = Data.generateRandomIMEI()
    String notes = 'Ghi chú nhập ' + code
    Warehouse.importForm(code, imei, '15000000', Warehouse.SUPPLIER, Warehouse.VARIANT, notes)
    UI.observePost('/imports')
    UI.submit('import-code')
    UI.saved(code, '1')
    assert UI.postedData().notes == notes
} finally {
    WebUI.closeBrowser()
}
