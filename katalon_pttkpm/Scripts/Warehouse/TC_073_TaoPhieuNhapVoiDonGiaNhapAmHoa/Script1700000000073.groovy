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
    Warehouse.importForm(code, imei, '-1', Warehouse.SUPPLIER, Warehouse.VARIANT, '')
    UI.submit('import-code')
    UI.rejected()
    UI.rowMissing(code)
} finally {
    WebUI.closeBrowser()
}
