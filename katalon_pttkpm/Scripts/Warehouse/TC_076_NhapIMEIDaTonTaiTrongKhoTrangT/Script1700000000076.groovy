import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.DataGenerator as Data
import com.pttkpm.common.ScenarioUI as UI
import com.pttkpm.warehouse.WarehouseScenarios as Warehouse

try {
    AuthKeywords.loginAsAdmin()
    AuthKeywords.navigateTo('/imports')
    String code = Data.generateRandomCode('PO')
    String imei = '353123456789002'
    Warehouse.importForm(code, imei, '15000000', Warehouse.SUPPLIER, Warehouse.VARIANT, '')
    UI.submit('import-code')
    UI.rejected('IMEI already exists')
    UI.rowMissing(code)
} finally {
    WebUI.closeBrowser()
}
