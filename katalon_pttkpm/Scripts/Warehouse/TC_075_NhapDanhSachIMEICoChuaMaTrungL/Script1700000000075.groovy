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
    Warehouse.importForm(code, imei + '\n' + imei, '15000000', Warehouse.SUPPLIER, Warehouse.VARIANT, '')
    UI.submit('import-code')
    UI.rejected('Duplicate IMEI')
    UI.rowMissing(code)
} finally {
    WebUI.closeBrowser()
}
