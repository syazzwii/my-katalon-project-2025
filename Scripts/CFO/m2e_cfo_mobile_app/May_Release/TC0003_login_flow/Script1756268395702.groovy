import com.mb.convergence.cfo.mobile.EnterPinPage
import com.mb.convergence.cfo.mobile.SubsequentLoginPage
import com.mb.convergence.util.DataUtils

import internal.GlobalVariable as GlobalVariable
import com.mb.convergence.util.mobile.DataUtils
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile

Map<String, Map> allUsers = DataUtils.getUserRegistration(GlobalVariable.DATA_FILE_NAME)

Map<String, String> user_details = allUsers.get('USER_3')

'Click user id for subsequent login with PIN'
SubsequentLoginPage.click_userId(user_details.get('FULL_USER_ID'))

'Click login with pin'
SubsequentLoginPage.click_login_with_pin()

'Enter 6 digit PIN'
EnterPinPage.enter_pin(user_details.get('PIN'))

EnterPinPage.tap_keyboard_OK()