package com.mb.convergence.cfo.mobile

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.util.KeywordUtil

import internal.GlobalVariable

/*
 * Author Name: Syazzwii
 * Created Date: 13/06/2025
 * Modified Date: 20/06/2025
 *
 */

public class EnterPinPage {

	def static verify_enter_6_digit_pin(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/EnterPinPage/Android/txt_Enter_6_Digit_Pin_p', ['txt_enter_6_digit_pin': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/EnterPinPage/iOS/txt_Enter_6_Digit_Pin', ['txt_enter_6_digit_pin': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actText = Mobile.getText(testObj, 0)
		KeywordUtil.logInfo("Actual Enter 6-Digit PIN Text: " + actText)
		KeywordUtil.logInfo("Expected Enter 6-Digit PIN Text: " + expText)

		assert actText == expText : ("Enter 6 digit PIN assertion failed. Expected text to be contained: " + expText + ", but got: " + actText)
		Mobile.takeScreenshot()
	}

	def static tap_keypad_digit(String digit) {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Map<String, String> vars = [('digit') : digit]
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/EnterPinPage/Android/keypad_Digit_p', vars), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/EnterPinPage/Android/keypad_Digit_p', vars), 0)
		}
		else {
			Map<String, String> vars = [('digit') : digit]
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/EnterPinPage/iOS/keypad_Digit', vars), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/EnterPinPage/iOS/keypad_Digit', vars), 0)
		}
	}

	def static enter_pin(String pin) {
		Mobile.delay(1)
		for (int i = 0; i < pin.length(); i++) {
			String digit = pin.charAt(i)
			tap_keypad_digit(digit)
		}
	}

	def static tap_keyboard_OK() {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/EnterPinPage/Android/keypad_OK'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/EnterPinPage/Android/keypad_OK'), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/EnterPinPage/iOS/keypad_OK'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/EnterPinPage/iOS/keypad_OK'), 0)
		}
	}


	def static verify_profile_setup(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/EnterPinPage/Android/txt_Profile_Setup_p', ['profileSetup': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/EnterPinPage/iOS/txt_Profile_Setup', ['profileSetup': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Profile setup is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Profile setup is not visible")
		}
	}

	def static verify_create_6_digit_pin(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/EnterPinPage/Android/txt_Create_6_Digit_Pin_p', ['createPin': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/EnterPinPage/iOS/txt_Create_6_Digit_Pin', ['createPin': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Create 6-Digit PIN is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Create 6-Digit PIN is not visible")
		}
	}

	def static verify_confirm_6_digit_pin(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/EnterPinPage/Android/txt_Confirm_6_Digit_Pin_p', ['confirmPin': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/EnterPinPage/iOS/txt_Confirm_6_Digit_Pin', ['confirmPin': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Confirm 6-Digit PIN is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Confirm 6-Digit PIN is not visible")
		}
	}
}
