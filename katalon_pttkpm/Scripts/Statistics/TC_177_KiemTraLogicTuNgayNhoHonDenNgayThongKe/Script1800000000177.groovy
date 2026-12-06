import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.ScenarioUI as UI

try {
    AuthKeywords.loginAsAdmin()
    AuthKeywords.navigateTo('/statistics')
    UI.rowHas('08/03/2026')
    UI.date('statistics-start-date', '2026-12-31')
    UI.date('statistics-end-date', '2026-01-01')
    UI.click("//button[@data-testid='statistics-apply-filter']")
    UI.rejected('Khoảng thời gian không hợp lệ')
    UI.rowHas('08/03/2026')
} finally {
    WebUI.closeBrowser()
}
