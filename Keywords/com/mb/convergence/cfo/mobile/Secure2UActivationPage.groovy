package com.mb.convergence.cfo.mobile

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.util.KeywordUtil

import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile

import internal.GlobalVariable

public class Secure2UActivationPage {

	def static enter_id_number(String idNo) {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/Android/input_Id_Number'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.setText(findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/Android/input_Id_Number'), idNo, 0)
			Mobile.hideKeyboard()
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/iOS/input_Id_Number'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.setText(findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/iOS/input_Id_Number'), idNo, 0)
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/iOS/btn_Next3'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/iOS/btn_Next3'), 0)
		}
	}

	def static click_next(String next) {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/Android/btn_Next', ['next': next]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/Android/btn_Next', ['next': next]), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/iOS/btn_Next', ['next': next]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/iOS/btn_Next', ['next': next]), 0)
		}
	}

	def static click_tooltip() {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/Android/icon_tooltip'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/Android/icon_tooltip'), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/iOS/icon_tooltip'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/iOS/icon_tooltip'), 0)
		}
	}

	def static click_next2(String next) {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/Android/btn_Next2', ['next': next]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/Android/btn_Next2', ['next': next]), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/iOS/btn_Next2', ['next': next]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/iOS/btn_Next2', ['next': next]), 0)
		}
	}

	def static click_got_it(String got_it) {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/Android/btn_Got_It', ['got_it': got_it]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/Android/btn_Got_It', ['got_it': got_it]), 0)
		}
		else {
			Mobile.delay(1)
			Mobile.tapAtPosition(200, 650)
			Mobile.delay(1)
			Mobile.tapAtPosition(300, 650)
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/iOS/btn_Got_It', ['got_it': got_it]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/iOS/btn_Got_It', ['got_it': got_it]), 0)
		}
	}

	def static tap_keypad_digit(String digit) {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Map<String, String> vars = [('digit') : digit]
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/Android/keypad_Digit', vars), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/Android/keypad_Digit', vars), 0)
		}
		else {
			Map<String, String> vars = [('digit') : digit]
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/iOS/keypad_Digit', vars), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/iOS/keypad_Digit', vars), 0)
		}
	}

	def static enter_otp() {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/Android/txt_OTP'), GlobalVariable.DEFAULT_TIMEOUT)
			String otp = Mobile.getText(findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/Android/txt_OTP'), 0)
			for (int i = 0; i < otp.length(); i++) {
				//				String digit = otp.charAt(i)
				String digit = otp.charAt(i).toString()
				tap_keypad_digit(digit)
				Mobile.takeScreenshot()
			}
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/iOS/txt_OTP'), GlobalVariable.DEFAULT_TIMEOUT)
			String otp = Mobile.getText(findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/iOS/txt_OTP'), 0)
			for (int i = 0; i < otp.length(); i++) {
				//				String digit = otp.charAt(i)
				String digit = otp.charAt(i).toString()
				tap_keypad_digit(digit)
				Mobile.takeScreenshot()
			}
		}
	}

	def static tap_keyboard_OK() {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/Android/keypad_OK'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/Android/keypad_OK'), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/iOS/keypad_OK'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/iOS/keypad_OK'), 0)
		}
	}


	def static verify_secure2u_activation(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/Android/txt_Secure2u_Activation', ['secure2u': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/iOS/txt_Secure2u_Activation', ['secure2u': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Secure2U activation is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Secure2U activation is not visible")
		}
	}

	def static verify_id_number(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/Android/txt_Id_Number', ['idNumber': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/iOS/txt_Id_Number', ['idNumber': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Id number is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Id number is not visible")
		}
	}

	def static verify_id_number_field() {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/Android/input_Id_Number')
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/iOS/input_Id_Number')
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			KeywordUtil.markPassed("Id number field is visible")
		} else {
			KeywordUtil.markFailed("Id number field is not visible")
		}
	}

	def static verify_tooltip(String expText) {
		def testObj

		click_tooltip()

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/Android/txt_Tooltip', ['tooltip': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/iOS/txt_Tooltip', ['tooltip': expText])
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

	def static verify_next_button(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/Android/btn_Next', ['next': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/iOS/btn_Next', ['next': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Next button is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Next button is not visible")
		}
	}

	def static verify_cancel_button(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/Android/btn_Cancel', ['cancel': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/iOS/btn_Cancel', ['cancel': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Cancel button is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Cancel button is not visible")
		}
	}

	def static verify_phone_number_confirmation(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/Android/txt_Phone_No_Confirmation', ['phoneNoConfirmation': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/iOS/txt_Phone_No_Confirmation', ['phoneNoConfirmation': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Phone number confirmation is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Phone number confirmation is not visible")
		}
	}

	def static verify_otp_will_sent_to(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/Android/txt_OTP_will_sent_to', ['otp_sent': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/iOS/txt_OTP_will_sent_to', ['otp_sent': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("'OTP will sent to' text is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("'OTP will sent to' text is not visible")
		}
	}

	def static verify_phone_number(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/Android/txt_Phone_No', ['phoneNo': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/iOS/txt_Phone_No', ['phoneNo': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Phone number is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Phone number is not visible")
		}
	}

	def static verify_details(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/Android/txt_Details', ['details': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/iOS/txt_Details', ['details': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Details is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Details not visible")
		}
	}

	def static verify_enter_otp_sent_to(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/Android/txt_Enter_OTP', ['enterOtp': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/iOS/txt_Enter_OTP', ['enterOtp': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Enter OTP is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Enter OTP is not visible")
		}
	}

	def static verify_successful(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/Android/txt_Successful', ['successful': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/iOS/txt_Successful', ['successful': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Successful is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Successful is not visible")
		}
	}

	def static verify_successful_details(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/Android/txt_Successful_Details', ['successfulDetails': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/iOS/txt_Successful_Details', ['successfulDetails': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Successful Details is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Successful Details is not visible")
		}
	}

	def static verify_got_it_button(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/Android/btn_Got_It', ['gotIt': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/iOS/btn_Got_It', ['gotIt': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Got it button is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Got it button is not visible")
		}
	}

	def static verify_add_another_user_id(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/Android/btn_Add_Another_User_Id', ['addAnotherUserId': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/iOS/btn_Add_Another_User_Id', ['addAnotherUserId': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Add Another User Id is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Add Another User Id is not visible")
		}
	}
}
