import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.DataGenerator as Data
import com.pttkpm.common.ScenarioUI as UI
import com.pttkpm.warehouse.WarehouseScenarios as Warehouse

try {
    AuthKeywords.loginAsAdmin()
    AuthKeywords.navigateTo('/dashboard')
    long before = UI.dashboardRevenue()
    List<String> imeis = Warehouse.stock(1)
    AuthKeywords.navigateTo('/exports')
    String code = Data.generateRandomCode('SO')
    Warehouse.exportForm(code, imeis.first(), Warehouse.CUSTOMER, '')
    UI.submit('export-code')
    UI.saved(code, '20.000.000 đ')
    AuthKeywords.navigateTo('/dashboard')
    assert UI.dashboardRevenue() == before + 20000000L
} finally {
    WebUI.closeBrowser()
}
