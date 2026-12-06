import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.DataGenerator as Data
import com.pttkpm.common.ScenarioUI as UI
import com.pttkpm.warehouse.WarehouseScenarios as Warehouse

try {
    AuthKeywords.loginAsAdmin()
    List<String> imeis = Warehouse.stock(1)
    AuthKeywords.navigateTo('/exports')
    String code = Data.generateRandomCode('SO')
    Warehouse.exportForm(code, imeis.first() + '\n' + Data.generateRandomIMEI(), Warehouse.CUSTOMER, '')
    UI.submit('export-code')
    UI.rejected()
    UI.rowMissing(code)
    Warehouse.inventoryStatus(imeis.first(), 'Còn trong kho')
} finally {
    WebUI.closeBrowser()
}
