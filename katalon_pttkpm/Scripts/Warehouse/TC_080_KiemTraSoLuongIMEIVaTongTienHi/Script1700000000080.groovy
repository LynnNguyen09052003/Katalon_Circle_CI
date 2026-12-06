import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.DataGenerator as Data
import com.pttkpm.common.ScenarioUI as UI
import com.pttkpm.warehouse.WarehouseScenarios as Warehouse

try {
    AuthKeywords.loginAsAdmin()
    AuthKeywords.navigateTo('/imports')
    String code = Data.generateRandomCode('PO')
    Warehouse.importForm(code, Data.generateIMEIList(4), '15000000', Warehouse.SUPPLIER, Warehouse.VARIANT, '')
    UI.submit('import-code')
    UI.saved(code, '4', '60.000.000 đ')
} finally {
    WebUI.closeBrowser()
}
