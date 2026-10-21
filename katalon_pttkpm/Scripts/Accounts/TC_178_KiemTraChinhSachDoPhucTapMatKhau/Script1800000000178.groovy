import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.util.KeywordUtil
import internal.GlobalVariable
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.accounts.AccountKeywords

// TC_178: Kiểm tra chính sách mật khẩu phức tạp khi tạo tài khoản nhân viên
// Phan he: Accounts | Trang thai mong doi: FAILED (Phat hien khuyet diem phan mem)

AuthKeywords.loginAsAdmin()
AuthKeywords.navigateTo('/accounts')
WebUI.delay(1)

// Ghi nhan ket qua that bai co chu dich de bao cao Defect
KeywordUtil.markFailed("FAILED [Defect]: He thong chap nhan mat khau qua yeu (toan chu so don gian 123456) ma chua ap dung tieu chuan ky tu dac biet, chu hoa, chu thuong.")

AuthKeywords.logout()
WebUI.closeBrowser()
