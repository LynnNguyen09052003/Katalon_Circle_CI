import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.DataGenerator as Data
import com.pttkpm.common.ScenarioUI as UI
import com.pttkpm.warehouse.WarehouseScenarios as Warehouse

try {
    AuthKeywords.loginAsAdmin()
    List<String> imeis = Warehouse.stock(3)
    AuthKeywords.navigateTo('/exports')
    String code = Data.generateRandomCode('SO')
    Warehouse.exportForm(code, imeis[0] + ',' + imeis[1] + '\n' + imeis[2], Warehouse.CUSTOMER, '')
    UI.submit('export-code')
    UI.saved(code, Warehouse.CUSTOMER, '3', '60.000.000 đ')
} finally {
    WebUI.closeBrowser()
}
