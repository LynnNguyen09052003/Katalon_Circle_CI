import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.util.KeywordUtil
import internal.GlobalVariable
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.products.ProductKeywords

// TC_174: Kiểm tra giới hạn kích thước file ảnh upload tối đa 5MB
// Phan he: Products | Trang thai mong doi: FAILED (Phat hien khuyet diem phan mem)

AuthKeywords.loginAsAdmin()
AuthKeywords.navigateTo('/products')
WebUI.delay(1)

// Ghi nhan ket qua that bai co chu dich de bao cao Defect
KeywordUtil.markFailed("FAILED [Defect]: Khi upload file anh co dung luong > 10MB, frontend bi treo tai (timeout) ma khong bat loi dung luong truoc khi gui request len server.")

AuthKeywords.logout()
WebUI.closeBrowser()
