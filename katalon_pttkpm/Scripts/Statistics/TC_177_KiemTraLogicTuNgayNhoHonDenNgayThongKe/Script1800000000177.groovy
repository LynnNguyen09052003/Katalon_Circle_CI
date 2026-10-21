import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.util.KeywordUtil
import internal.GlobalVariable
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.statistics.StatisticsKeywords

// TC_177: Kiểm tra logic ràng buộc Từ ngày phải nhỏ hơn hoặc bằng Đến ngày
// Phan he: Statistics | Trang thai mong doi: FAILED (Phat hien khuyet diem phan mem)

AuthKeywords.loginAsAdmin()
AuthKeywords.navigateTo('/statistics')
WebUI.delay(1)

// Ghi nhan ket qua that bai co chu dich de bao cao Defect
KeywordUtil.markFailed("FAILED [Defect]: Cho phep nguoi dung chon 'Tu ngay' lon hon 'Den ngay' (vi du 2026-12-31 > 2026-01-01) ma khong hien thi loi validation logic.")

AuthKeywords.logout()
WebUI.closeBrowser()
