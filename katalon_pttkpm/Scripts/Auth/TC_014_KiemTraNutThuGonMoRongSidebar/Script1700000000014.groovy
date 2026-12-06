import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.ScenarioUI as UI

try {
    AuthKeywords.loginAsAdmin()
    UI.click(UI.action('Thu gọn menu'))
    UI.visible("//aside[contains(@class,'shell-sidebar--collapsed')]")
    UI.click(UI.action('Mở rộng menu'))
    UI.visible("//aside[@class='shell-sidebar']")
} finally {
    WebUI.closeBrowser()
}
