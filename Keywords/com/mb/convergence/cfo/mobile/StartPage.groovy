package com.mb.convergence.cfo.mobile

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling


import internal.GlobalVariable
import com.kms.katalon.core.util.KeywordUtil
/*
 * Author Name: Syazzwii
 * Created Date: 09/06/2025
 * Modified Date: 15/07/2025
 * Manual Cases Covered : 
 */

public class StartPage {

	def static click_login(String login) {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			println Mobile.getDeviceManufacturer()

			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/StartPage/Android/btn_Login', ['login': login]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/StartPage/Android/btn_Login', ['login': login]), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/StartPage/iOS/btn_Login', ['login': login]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/StartPage/iOS/btn_Login', ['login': login]), 0)
		}
	}

	def static click_application_verification(String appVerify) {

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/StartPage/Android/btn_Application_Verification', ['appVerify': appVerify]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/StartPage/Android/btn_Application_Verification', ['appVerify': appVerify]), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/StartPage/iOS/btn_Application_Verification', ['appVerify': appVerify]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/StartPage/iOS/btn_Application_Verification', ['appVerify': appVerify]), 0)
		}
	}

	def static click_agree() {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/StartPage/Android/btn_Agree'), GlobalVariable.DEFAULT_TIMEOUT, FailureHandling.OPTIONAL)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/StartPage/Android/btn_Agree'), 0 , FailureHandling.OPTIONAL)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/StartPage/iOS/btn_Agree'), GlobalVariable.DEFAULT_TIMEOUT, FailureHandling.OPTIONAL)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/StartPage/iOS/btn_Agree'), 0 , FailureHandling.OPTIONAL)
		}
	}

	def static click_proceed_anyway() {

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/StartPage/Android/txt_Proceed_Anyway'), GlobalVariable.DEFAULT_TIMEOUT, FailureHandling.OPTIONAL)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/StartPage/Android/txt_Proceed_Anyway'), 0 , FailureHandling.OPTIONAL)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/StartPage/iOS/txt_Proceed_Anyway'), GlobalVariable.DEFAULT_TIMEOUT, FailureHandling.OPTIONAL)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/StartPage/iOS/txt_Proceed_Anyway'), 0 , FailureHandling.OPTIONAL)
		}
	}

	def static click_agree_and_proceed() {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/StartPage/Android/btn_Agree_And_Proceed'), GlobalVariable.DEFAULT_TIMEOUT, FailureHandling.OPTIONAL)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/StartPage/Android/btn_Agree_And_Proceed'), 0 , FailureHandling.OPTIONAL)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/StartPage/iOS/btn_Agree_And_Proceed'), GlobalVariable.DEFAULT_TIMEOUT, FailureHandling.OPTIONAL)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/StartPage/iOS/btn_Agree_And_Proceed'), 0 , FailureHandling.OPTIONAL)
		}
	}

	def static click_add_new_userid() {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/StartPage/Android/btn_Add_New_Userid'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/StartPage/Android/btn_Add_New_Userid'), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/StartPage/iOS/btn_Add_New_Userid'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/StartPage/iOS/btn_Add_New_Userid'), 0)
		}
	}






	def static verify_secure_login_visible(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/StartPage/Android/txt_Secure_Login', ['secureLogin': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/StartPage/iOS/txt_Secure_Login', ['secureLogin': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Secure login is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Secure login is not visible")
		}
	}

	def static verify_details_visible(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/StartPage/Android/txt_Details', ['details': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/StartPage/iOS/txt_Details', ['details': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Details registered is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Details registered is not visible")
		}
	}

	def static verify_login_button_visible(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/StartPage/Android/btn_Login', ['login': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/StartPage/iOS/btn_Login', ['login': expText])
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

	def static verify_application_verification_button_visible(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/StartPage/Android/btn_Application_Verification', ['appVerification': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/StartPage/iOS/btn_Application_Verification', ['appVerification': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Application verification button is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Application verification button is not visible")
		}
	}
}
