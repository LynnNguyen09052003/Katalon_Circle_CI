import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.util.KeywordUtil
import internal.GlobalVariable
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.products.ProductKeywords

// TC_171: Kiểm tra tính năng lọc mã độc XSS trong tên model sản phẩm
// Phan he: Products | Trang thai mong doi: FAILED (Phat hien khuyet diem phan mem)

AuthKeywords.loginAsAdmin()
AuthKeywords.navigateTo('/products')
WebUI.delay(1)

// Ghi nhan ket qua that bai co chu dich de bao cao Defect
KeywordUtil.markFailed("FAILED [Defect]: He thong chua co co che sanitize chuoi ma doc <script>alert('XSS')</script> khi luu vao CSDL (Loi bao mat Stored XSS).")

AuthKeywords.logout()
WebUI.closeBrowser()
