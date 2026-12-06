import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.ScenarioUI as UI
import com.pttkpm.warehouse.WarehouseScenarios as Warehouse

try {
    AuthKeywords.loginAsAdmin()
    List<String> imeis = Warehouse.stock(3)
    AuthKeywords.navigateTo('/products')
    imeis.each { UI.rowHas(it, 'Còn trong kho') }
} finally {
    WebUI.closeBrowser()
}
