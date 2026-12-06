import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.ScenarioUI as UI

try {
    AuthKeywords.loginAsAdmin()
    AuthKeywords.navigateTo('/dashboard')
    UI.awaitCondition('Dashboard did not load its metrics') {
        List values = UI.js("return Array.from(document.querySelectorAll('.dashboard-card__value'), cell => cell.textContent.trim())") as List
        values.size() == 4 && values.every { it ==~ /[0-9]+ (mẫu máy|biến thể|IMEI|thiết bị)/ } && !UI.js("return document.querySelector('.shell-alert--error')")
    }
    assert UI.dashboardRevenue() > 0
} finally {
    WebUI.closeBrowser()
}
