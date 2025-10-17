package com.mb.convergence.cfo.mobile

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile

import internal.GlobalVariable
import com.kms.katalon.core.util.KeywordUtil

public class ProfileNamePage {

	def static enter_name(String name, String txt_name) {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/ProfileNamePage/Android/input_Name', ['txt_name': txt_name]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.setText(findTestObject('Object Repository/cfo_mobile/May_Release/ProfileNamePage/Android/input_Name', ['txt_name': txt_name]), name, 0)
			Mobile.hideKeyboard()
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/ProfileNamePage/iOS/input_Name', ['txt_name': txt_name]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.setText(findTestObject('Object Repository/cfo_mobile/May_Release/ProfileNamePage/iOS/input_Name', ['txt_name': txt_name]), name, 0)
			dismissKeyboard()
		}
	}

	def static dismissKeyboard() {
		if (GlobalVariable.PLATFORM_NAME == 'iOS') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/iOS/btn_keyboard_Next'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/iOS/btn_keyboard_Next'), 0)
		} else {
			Mobile.hideKeyboard()
		}
	}

	def static click_submit(String submit) {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/ProfileNamePage/Android/btn_Submit', ['submit': submit]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/ProfileNamePage/Android/btn_Submit', ['submit': submit]), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/ProfileNamePage/iOS/btn_Submit', ['submit': submit]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/ProfileNamePage/iOS/btn_Submit', ['submit': submit]), 0)
		}
	}



	def static verify_profile_name(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/ProfileNamePage/Android/txt_Profile_Name', ['profileName': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/ProfileNamePage/iOS/txt_Profile_Name', ['profileName': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Profile name is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Profile name is not visible")
		}
	}

	def static verify_welcome_onboard(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/ProfileNamePage/Android/txt_Welcome_Onboard', ['welcomeOnboard': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/ProfileNamePage/iOS/txt_Welcome_Onboard', ['welcomeOnboard': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Welcome onboard is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Welcome onboard is not visible")
		}
	}

	def static verify_create_6_digit_pin(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/ProfileNamePage/Android/txt_Create_6_Digit_Pin', ['create6DigitPin': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/ProfileNamePage/iOS/txt_Create_6_Digit_Pin', ['create6DigitPin': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Create 6-digit PIN is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Create 6-digit PIN is not visible")
		}
	}

	def static verify_enter_your_name_placeholder(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/ProfileNamePage/Android/txt_Enter_Your_Name', ['enterYourName': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/ProfileNamePage/iOS/txt_Enter_Your_Name', ['enterYourName': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Enter your name is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Enter your name is not visible")
		}
	}

	def static verify_submit_button(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/ProfileNamePage/Android/btn_Submit', ['submit': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/ProfileNamePage/iOS/btn_Submit', ['submit': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Submit button is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Submit button is not visible")
		}
	}
}

