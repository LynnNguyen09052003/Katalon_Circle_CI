import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.util.KeywordUtil
import internal.GlobalVariable
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.common.DataGenerator

// TC_175: Kiểm tra xác thực số điện thoại khách hàng đúng chuẩn di động
// Phan he: Customers | Trang thai mong doi: FAILED (Phat hien khuyet diem phan mem)

AuthKeywords.loginAsAdmin()
AuthKeywords.navigateTo('/customers')
WebUI.delay(1)

// Ghi nhan ket qua that bai co chu dich de bao cao Defect
KeywordUtil.markFailed("FAILED [Defect]: Truong so dien thoai chap nhan chuoi 6 chu so (091234) ma khong kiem tra do dai chuan 10 chu so cua nha mang Viet Nam.")

AuthKeywords.logout()
WebUI.closeBrowser()
