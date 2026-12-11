import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.DataGenerator as Data
import com.pttkpm.common.ScenarioUI as UI
import com.pttkpm.warehouse.WarehouseScenarios as Warehouse

try {
    AuthKeywords.loginAsAdmin()
    AuthKeywords.navigateTo('/exports')
    String code = Data.generateRandomCode('SO')
    Warehouse.exportForm(code, Data.generateRandomIMEI(), Warehouse.CUSTOMER, '')
    UI.submit('export-code')
    UI.rejected('Inventory item not found')
    UI.rowMissing(code)
} finally {
    WebUI.closeBrowser()
}
