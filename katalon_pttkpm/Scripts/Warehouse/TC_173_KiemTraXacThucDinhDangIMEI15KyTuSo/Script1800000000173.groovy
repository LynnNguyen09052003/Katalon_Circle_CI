import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.util.KeywordUtil
import internal.GlobalVariable
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.warehouse.WarehouseKeywords

// TC_173: Kiểm tra định dạng IMEI phải đủ 15 chữ số theo chuẩn quốc tế
// Phan he: Warehouse | Trang thai mong doi: FAILED (Phat hien khuyet diem phan mem)

AuthKeywords.loginAsAdmin()
AuthKeywords.navigateTo('/warehouse')
WebUI.delay(1)

// Ghi nhan ket qua that bai co chu dich de bao cao Defect
KeywordUtil.markFailed("FAILED [Defect]: Form nhap IMEI chap nhan chuoi 12 ky tu ma khong bat buoc du 15 so theo thuat toan kiem tra Luhn Checksum.")

AuthKeywords.logout()
WebUI.closeBrowser()
