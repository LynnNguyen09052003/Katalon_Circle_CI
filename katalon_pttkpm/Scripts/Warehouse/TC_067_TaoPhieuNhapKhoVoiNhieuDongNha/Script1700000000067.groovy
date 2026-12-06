import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.DataGenerator as Data
import com.pttkpm.common.ScenarioUI as UI
import com.pttkpm.warehouse.WarehouseScenarios as Warehouse

try {
    AuthKeywords.loginAsAdmin()
    AuthKeywords.navigateTo('/imports')
    String code = Data.generateRandomCode('PO')
    Warehouse.importForm(code, Data.generateIMEIList(2), '15000000', Warehouse.SUPPLIER, Warehouse.VARIANT, '')
    UI.click(UI.button('Thêm dòng nhập'))
    Warehouse.importLine(1, Data.generateRandomIMEI(), '16000000', Warehouse.OTHER_VARIANT)
    UI.submit('import-code')
    UI.saved(code, Warehouse.SUPPLIER, '3', '46.000.000 đ')
} finally {
    WebUI.closeBrowser()
}
