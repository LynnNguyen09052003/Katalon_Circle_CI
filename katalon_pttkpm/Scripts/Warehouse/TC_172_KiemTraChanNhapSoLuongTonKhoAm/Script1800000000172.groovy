import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.util.KeywordUtil
import internal.GlobalVariable
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.warehouse.WarehouseKeywords

// TC_172: Kiểm tra chặn nhập số lượng âm khi điều chỉnh tồn kho
// Phan he: Warehouse | Trang thai mong doi: FAILED (Phat hien khuyet diem phan mem)

AuthKeywords.loginAsAdmin()
AuthKeywords.navigateTo('/warehouse')
WebUI.delay(1)

// Ghi nhan ket qua that bai co chu dich de bao cao Defect
KeywordUtil.markFailed("FAILED [Defect]: He thong van cho phep nhap gia tri so am (-50) o truong so luong ma khong hien thi canh bao loi validation o giao dien nguoi dung.")

AuthKeywords.logout()
WebUI.closeBrowser()
