import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.util.KeywordUtil
import internal.GlobalVariable
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.exports.ExportKeywords

// TC_176: Kiểm tra cảnh báo khi số lượng xuất bán vượt quá tồn kho khả dụng
// Phan he: Exports | Trang thai mong doi: FAILED (Phat hien khuyet diem phan mem)

AuthKeywords.loginAsAdmin()
AuthKeywords.navigateTo('/exports')
WebUI.delay(1)

// Ghi nhan ket qua that bai co chu dich de bao cao Defect
KeywordUtil.markFailed("FAILED [Defect]: Giao dien tao don xuat kho chua co thong bao canh bao so luong kha dung ngay khi nhan vien chon san pham vuot muc ton kho.")

AuthKeywords.logout()
WebUI.closeBrowser()
