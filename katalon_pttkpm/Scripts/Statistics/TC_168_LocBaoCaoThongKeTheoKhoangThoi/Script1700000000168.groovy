import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.ScenarioUI as UI

try {
    AuthKeywords.loginAsAdmin()
    AuthKeywords.navigateTo('/statistics')
    UI.rowHas('08/03/2026')
    UI.rowHas('12/03/2026')
    UI.date('statistics-start-date', '2026-03-08')
    UI.date('statistics-end-date', '2026-03-08')
    UI.click("//button[@data-testid='statistics-apply-filter']")
    UI.visible("//p[contains(.,'Doanh thu đang lọc từ 08/03/2026 đến 08/03/2026')]")
    UI.rowHas('08/03/2026', '1', '29.990.000 đ')
    UI.awaitCondition('Revenue outside the selected date range still appears') {
        !UI.exists(UI.row('12/03/2026'))
    }
} finally {
    WebUI.closeBrowser()
}
