package com.mb.convergence.cfo.mobile

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.testobject.TestObject

import internal.GlobalVariable

/*
 * Author Name: Syazzwii
 * Created Date: 09/06/2025
 * Modified Date: 15/07/2025
 *
 */

public class LoginPage {

	def static click_select_country(String selectCountry) {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/Android/btn_Select_Country_p', ['selectCountry': selectCountry]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/Android/btn_Select_Country_p', ['selectCountry': selectCountry]), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/iOS/btn_Select_Country', ['selectCountry': selectCountry]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/iOS/btn_Select_Country', ['selectCountry': selectCountry]), 0)
		}
	}

	def static choose_country(String country) {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/Android/dd_Select_Country_p', ['country' : country]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/Android/dd_Select_Country_p', ['country' : country]), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/iOS/dd_Select_Country', ['country' : country]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/iOS/dd_Select_Country', ['country' : country]), 0)
		}
	}

	def static enter_userId(String userId, String txt_userId) {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/Android/input_UserId_p', ['enterUserId' : txt_userId]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.setText(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/Android/input_UserId_p', ['enterUserId' : txt_userId]), userId, 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/iOS/input_UserId', ['enterUserId' : txt_userId]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.setText(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/iOS/input_UserId', ['enterUserId' : txt_userId]), userId, 0)
		}
	}

	def static enter_password(String password, String txt_enter_pass) {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/Android/input_Password_p', ['password' : txt_enter_pass]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.setText(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/Android/input_Password_p', ['password' : txt_enter_pass]), password, 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/iOS/input_Password', ['password' : txt_enter_pass]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.setText(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/iOS/input_Password', ['password' : txt_enter_pass]), password, 0)
		}
	}

	def static click_tnc(String txt_tnc) {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/Android/checkboard_TNC_p', ['txt_tnc' : txt_tnc]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/Android/checkboard_TNC_p', ['txt_tnc' : txt_tnc]), 0)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/Android/checkboard_TNC_p', ['txt_tnc' : txt_tnc]), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/iOS/checkboard_TNC', ['txt_tnc' : txt_tnc]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/iOS/checkboard_TNC', ['txt_tnc' : txt_tnc]), 0)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/iOS/checkboard_TNC', ['txt_tnc' : txt_tnc]), 0)
		}
	}

	def static click_forgot_password(String txt_forgot_pass) {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/Android/txt_Forgot_Password_p', ['txt_forgot_pass' : txt_forgot_pass]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/Android/txt_Forgot_Password_p', ['txt_forgot_pass' : txt_forgot_pass]), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/iOS/txt_Forgot_Password', ['txt_forgot_pass' : txt_forgot_pass]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/iOS/txt_Forgot_Password', ['txt_forgot_pass' : txt_forgot_pass]), 0)
		}
	}

	def static click_login(String txt_login) {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/Android/btn_Login_p', ['txt_login' : txt_login]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/Android/btn_Login_p', ['txt_login' : txt_login]), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/iOS/btn_Login', ['txt_login' : txt_login]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/iOS/btn_Login', ['txt_login' : txt_login]), 0)
		}
	}

	def static click_tooltip() {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/Android/icon_Tooltip'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/Android/icon_Tooltip'), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/iOS/icon_Tooltip'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/iOS/icon_Tooltip'), 0)
		}
	}

	def static verify_login_text(String expectedLoginText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/Android/txt_Login_p', ['loginText': expectedLoginText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/iOS/txt_Login', ['loginText': expectedLoginText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actualLoginText = Mobile.getText(testObj, 0)
		KeywordUtil.logInfo("Actual Login Text: " + actualLoginText)
		KeywordUtil.logInfo("Expected Login Text: " + expectedLoginText)

		assert actualLoginText == expectedLoginText : ("Login text assertion failed. Expected text to be contained: " + expectedLoginText + ", but got: " + actualLoginText)
		Mobile.takeScreenshot()
	}

	def static verify_login_error(String expectedErrorMessage) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/Android/txt_Error_Message_p', ['errorMessage': expectedErrorMessage])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/iOS/txt_Error_Message', ['errorMessage': expectedErrorMessage])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actualErrorMessage = Mobile.getText(testObj, 0)
		KeywordUtil.logInfo("Actual Error Message Text: " + actualErrorMessage)
		KeywordUtil.logInfo("Expected Error Message Text: " + expectedErrorMessage)

		assert actualErrorMessage == expectedErrorMessage : ("Error message assertion failed. Expected text to be contained: " + expectedErrorMessage + ", but got: " + actualErrorMessage)
		Mobile.takeScreenshot()
	}

	def static get_error_message_details() {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/Android/txt_Error_Message_Details_p'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.getText(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/Android/txt_Error_Message_Details_p'), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/iOS/txt_Error_Message_Details'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.getText(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/iOS/txt_Error_Message_Details'), 0)
		}
	}

	def static click_got_it(String txt_got_it) {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/Android/btn_Got_It_p', ['txt_got_it': txt_got_it]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/Android/btn_Got_It_p', ['txt_got_it': txt_got_it]), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/iOS/btn_GotIt', ['txt_got_it': txt_got_it]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/iOS/btn_GotIt', ['txt_got_it': txt_got_it]), 0)
		}
	}

	def static click_link(String txt_link) {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			//			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/Android/btn_Link_p', ['txt_link': txt_link]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/Android/btn_Link_p', ['txt_link': txt_link]), 0, FailureHandling.OPTIONAL)
		}
		else {
			//			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/Android/btn_Link', ['txt_link': txt_link]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/iOS/btn_Link', ['txt_link': txt_link]), 0, FailureHandling.OPTIONAL)
		}
	}

	def static verify_login_visible(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/Android/txt_Login_p', ['loginText': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/iOS/txt_Login', ['loginText': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Login is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Login is not visible")
		}
	}

	def static verify_country_visible(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/Android/txt_Country_p', ['country': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/iOS/txt_Country', ['country': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Country is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Country is not visible")
		}
	}

	def static verify_tooltip_visible(String expText) {
		def testObj

		click_tooltip()

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/Android/txt_Tooltip_p', ['tooltip': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/iOS/txt_Tooltip', ['tooltip': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Tooltip is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Tooltip is not visible")
		}
	}

	def static verify_select_country_visible(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/Android/btn_Select_Country_p', ['selectCountry': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/iOS/btn_Select_Country', ['selectCountry': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Select country is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Select country is not visible")
		}
	}

	def static verify_user_id_visible(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/Android/txt_UserId_p', ['userId': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/iOS/txt_UserId', ['userId': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("User id is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("User id is not visible")
		}
	}

	def static verify_enter_user_id_visible(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/Android/input_UserId_p', ['enterUserId': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/iOS/input_UserId', ['enterUserId': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Enter user id is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Enter user id is not visible")
		}
	}

	def static verify_password_visible(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/Android/txt_Password_p', ['password': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/iOS/txt_Password', ['password': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Password is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Password is not visible")
		}
	}

	def static verify_enter_password_visible(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/Android/input_Password_p', ['password': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/iOS/input_Password', ['password': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Enter password is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Enter password is not visible")
		}
	}

	def static verify_tnc_text_visible(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/Android/txt_TNC_p', ['tnc': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/iOS/txt_TNC', ['tnc': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("TNC is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("TNC is not visible")
		}
	}

	def static verify_forgot_password_visible(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/Android/txt_Forgot_Password_p', ['txt_forgot_pass': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/iOS/txt_Forgot_Password', ['txt_forgot_pass': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Forgot password is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Forgot password is not visible")
		}
	}

	def static verify_login_button_visible(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/Android/btn_Login_p', ['txt_login': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/LoginPage/iOS/btn_Login', ['txt_login': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Login button is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Login button is not visible")
		}
	}
}
