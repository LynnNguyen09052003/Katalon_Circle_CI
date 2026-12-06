import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.DataGenerator as Data
import com.pttkpm.common.ScenarioUI as UI
import com.pttkpm.warehouse.WarehouseScenarios as Warehouse

try {
    AuthKeywords.loginAsAdmin()
    List<String> imeis = Warehouse.stock(2)
    AuthKeywords.navigateTo('/exports')
    String code = Data.generateRandomCode('SO')
    Warehouse.exportForm(code, imeis.join('\n'), Warehouse.CUSTOMER, '')
    UI.observePost('/exports')
    UI.submit('export-code')
    UI.saved(code, Warehouse.CUSTOMER, '2', '40.000.000 đ', UI.dateDisplay(UI.postedData().soldAt as String))
} finally {
    WebUI.closeBrowser()
}
