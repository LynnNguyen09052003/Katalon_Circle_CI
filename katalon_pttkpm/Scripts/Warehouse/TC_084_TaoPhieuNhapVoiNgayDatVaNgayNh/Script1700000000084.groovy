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
    Warehouse.importForm(code, imei, '15000000', Warehouse.SUPPLIER, Warehouse.VARIANT, '')
    UI.date('import-ordered-at', '2026-03-18T09:30')
    UI.date('import-received-at', '2026-03-18T10:45')
    UI.observePost('/imports')
    UI.submit('import-code')
    UI.saved(code, '18/03/2026 10:45')
    assert UI.postedData().orderedAt != UI.postedData().receivedAt
    assert UI.dateDisplay(UI.postedData().orderedAt as String) == '18/03/2026 09:30'
} finally {
    WebUI.closeBrowser()
}
