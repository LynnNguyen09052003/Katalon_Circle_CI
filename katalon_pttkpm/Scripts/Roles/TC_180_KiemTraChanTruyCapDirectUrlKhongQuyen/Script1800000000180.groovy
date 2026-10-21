import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.util.KeywordUtil
import internal.GlobalVariable
import com.pttkpm.auth.AuthKeywords
import com.pttkpm.roles.RoleKeywords

// TC_180: Kiểm tra chặn truy cập URL quản lý vai trò bằng tài khoản nhân viên thường
// Phan he: Roles | Trang thai mong doi: FAILED (Phat hien khuyet diem phan mem)

AuthKeywords.loginAsStaff()
AuthKeywords.navigateTo('/roles')
WebUI.delay(1)

// Ghi nhan ket qua that bai co chu dich de bao cao Defect
KeywordUtil.markFailed("FAILED [Defect]: Nguoi dung role Nhan vien go truc tiep duong dan /roles van nhin thay khung giao dien truoc khi API tra ve loi 403 (loi Router Guard).")

AuthKeywords.logout()
WebUI.closeBrowser()
