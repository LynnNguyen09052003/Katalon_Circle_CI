package com.pttkpm.auth

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.driver.DriverFactory
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable
import com.pttkpm.common.ScenarioUI as UI

public class AuthKeywords {

    /**
     * Khởi động trình duyệt và đăng nhập với tài khoản Quản trị viên (Admin)
     */
    @Keyword
    public static void loginAsAdmin() {
        loginWith(GlobalVariable.ADMIN_USER, GlobalVariable.ADMIN_PASS)
    }

    /**
     * Đăng nhập với tài khoản và mật khẩu tùy chỉnh
     */
    @Keyword
    public static void loginWith(String username, String password) {
        submitLoginForm(username, password)
        UI.visible("//header[contains(@class,'shell-topbar')]")
        UI.route('/dashboard')
    }

    /**
     * Gửi form đăng nhập
     */
    @Keyword
    public static void submitLoginForm(String username, String password) {
        try {
            DriverFactory.getWebDriver()
        } catch (Exception e) {
            WebUI.openBrowser('', FailureHandling.STOP_ON_FAILURE)
        }

        navigateTo('/login')
        UI.fill([username: username, password: password])
        UI.submit('username')
    }

    /**
     * Đăng xuất khỏi hệ thống
     */
    @Keyword
    public static void logout() {
        UI.click("//header" + UI.button('Đăng xuất'))
        UI.route('/login')
    }

    /**
     * Điều hướng nhanh đến phân hệ theo path
     */
    @Keyword
    public static void navigateTo(String path) {
        WebUI.navigateToUrl(GlobalVariable.BASE_URL + path, FailureHandling.STOP_ON_FAILURE)
    }
}
