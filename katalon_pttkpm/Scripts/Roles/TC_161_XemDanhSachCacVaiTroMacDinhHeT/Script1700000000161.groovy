import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.ScenarioUI as UI

try {
    AuthKeywords.loginAsAdmin()
    AuthKeywords.navigateTo('/roles')
    UI.rowHas('admin', 'Quản trị viên')
    UI.rowHas('warehouse_manager', 'Quản lý kho')
    UI.rowHas('sales_staff', 'Nhân viên bán hàng')
    UI.rowHas('customer_service', 'Nhân viên CSKH')
    UI.rowHas('accountant', 'Kế toán')
} finally {
    WebUI.closeBrowser()
}
