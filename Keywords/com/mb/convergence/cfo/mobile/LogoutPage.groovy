package com.mb.convergence.cfo.mobile

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.util.KeywordUtil

import internal.GlobalVariable

/*
 * Author Name: Syazzwii
 * Created Date: 11/06/2025
 * Modified Date: 20/06/2025
 *
 */

public class LogoutPage {

	def static verify_successful_logout(String expSuccessLogoutTxt) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/LogoutPage/Android/txt_Success_Logout_p', ['successLogout': expSuccessLogoutTxt])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/LogoutPage/iOS/txt_Success_Logout', ['successLogout': expSuccessLogoutTxt])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actSuccessLogoutTxt = Mobile.getText(testObj, 0)
		KeywordUtil.logInfo("Actual Success Logout Message: " + actSuccessLogoutTxt)
		KeywordUtil.logInfo("Expected Success Logout Message: " + expSuccessLogoutTxt)

		assert actSuccessLogoutTxt == expSuccessLogoutTxt : ("Success logout message assertion failed. Expected text to be contained: " + expSuccessLogoutTxt + ", but got: " + actSuccessLogoutTxt)
		Mobile.takeScreenshot()
	}

	def static click_login_button() {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/LogoutPage/Android/btn_Login'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/LogoutPage/Android/btn_Login'), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/LogoutPage/iOS/btn_Login'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/LogoutPage/iOS/btn_Login'), 0)
		}
	}
}
