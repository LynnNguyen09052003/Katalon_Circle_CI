import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.DataGenerator as Data
import com.pttkpm.common.ScenarioUI as UI
import com.pttkpm.warehouse.WarehouseScenarios as Warehouse

try {
    AuthKeywords.loginAsAdmin()
    Warehouse.inventoryStatus('353123456789003', 'Đang dịch vụ')
    AuthKeywords.navigateTo('/exports')
    String code = Data.generateRandomCode('SO')
    Warehouse.exportForm(code, '353123456789003', Warehouse.CUSTOMER, '',
        'IP14PM-8-512-GOLD - iPhone 14 Pro Max')
    UI.submit('export-code')
    UI.rejected('IMEI is not available for export')
    UI.rowMissing(code)
} finally {
    WebUI.closeBrowser()
}
