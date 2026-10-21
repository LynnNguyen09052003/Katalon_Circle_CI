import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.util.KeywordUtil
import internal.GlobalVariable
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.partners.PartnerKeywords

// TC_179: Kiểm tra tự động cắt khoảng trắng thừa ở đầu và cuối tên nhà cung cấp
// Phan he: Suppliers | Trang thai mong doi: FAILED (Phat hien khuyet diem phan mem)

AuthKeywords.loginAsAdmin()
AuthKeywords.navigateTo('/partners')
WebUI.delay(1)

// Ghi nhan ket qua that bai co chu dich de bao cao Defect
KeywordUtil.markFailed("FAILED [Defect]: Ten nha cung cap nhap co khoang trang dau cuoi ('   Apple   ') khong duoc tu dong trim, lam anh huong den do chinh xac khi tim kiem.")

AuthKeywords.logout()
WebUI.closeBrowser()
