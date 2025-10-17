package com.mb.convergence.cfo.mobile
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.util.KeywordUtil

import internal.GlobalVariable

/*
 * Author Name: Syazzwii
 * Created Date: 10/06/2025
 * Modified Date: 15/07/2025
 *
 */

class ForgotPasswordPage {

	def static verify_forgot_password(String expectedForgotPasswordTxt) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/ForgotPasswordPage/Android/txt_Forgot_Password', ['forgotPasswordTxt': expectedForgotPasswordTxt])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/ForgotPasswordPage/iOS/txt_Forgot_Password', ['forgotPasswordTxt': expectedForgotPasswordTxt])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actualForgotPasswordTxt = Mobile.getText(testObj, 0)
		KeywordUtil.logInfo("Actual Forgot Password Text: " + actualForgotPasswordTxt)
		KeywordUtil.logInfo("Expected Forgot Password Text: " + expectedForgotPasswordTxt)

		assert actualForgotPasswordTxt == expectedForgotPasswordTxt : ("Forgot password text assertion failed. Expected text to be contained: " + expectedForgotPasswordTxt + ", but got: " + actualForgotPasswordTxt)
		Mobile.takeScreenshot()
	}

	def static enter_userId(String userId) {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/ForgotPasswordPage/Android/input_UserId'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.setText(findTestObject('Object Repository/cfo_mobile/May_Release/ForgotPasswordPage/Android/input_UserId'), userId, 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/ForgotPasswordPage/iOS/input_UserId'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.setText(findTestObject('Object Repository/cfo_mobile/May_Release/ForgotPasswordPage/iOS/input_UserId'), userId, 0)
		}
	}

	def static enter_idNumber(String idNumber) {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/ForgotPasswordPage/Android/input_Id_Number'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.setText(findTestObject('Object Repository/cfo_mobile/May_Release/ForgotPasswordPage/Android/input_Id_Number'), idNumber, 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/ForgotPasswordPage/iOS/input_Id_Number'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.setText(findTestObject('Object Repository/cfo_mobile/May_Release/ForgotPasswordPage/iOS/input_Id_Number'), idNumber, 0)
		}
	}

	def static click_next() {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/ForgotPasswordPage/Android/btn_Next'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/ForgotPasswordPage/Android/btn_Next'), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/ForgotPasswordPage/iOS/btn_Next'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/ForgotPasswordPage/iOS/btn_Next'), 0)
		}
	}

	def static click_cancel() {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject(''), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/ForgotPasswordPage/Android/btn_Cancel'), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject(''), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/ForgotPasswordPage/iOS/btn_Cancel'), 0)
		}
	}

	def static click_security_question() {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/ForgotPasswordPage/Android/btn_Select_Question'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/ForgotPasswordPage/Android/btn_Select_Question'), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/ForgotPasswordPage/iOS/btn_Select_Question'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/ForgotPasswordPage/iOS/btn_Select_Question'), 0)
		}
	}

	def static choose_security_question(String securityQuestion) {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/ForgotPasswordPage/Android/dd_Select_Question', ['securityQuestion' : securityQuestion]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/ForgotPasswordPage/Android/dd_Select_Question', ['securityQuestion' : securityQuestion]), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/ForgotPasswordPage/iOS/dd_Select_Question', ['securityQuestion' : securityQuestion]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/ForgotPasswordPage/iOS/dd_Select_Question', ['securityQuestion' : securityQuestion]), 0)
		}
	}

	def static enter_answer(String answer) {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/ForgotPasswordPage/Android/input_Answer'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.setText(findTestObject('Object Repository/cfo_mobile/May_Release/ForgotPasswordPage/Android/input_Answer'), answer, 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/ForgotPasswordPage/iOS/input_Answer'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.setText(findTestObject('Object Repository/cfo_mobile/May_Release/ForgotPasswordPage/iOS/input_Answer'), answer, 0)
		}
	}

	def static click_submit() {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/ForgotPasswordPage/Android/btn_Submit'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/ForgotPasswordPage/Android/btn_Submit'), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/ForgotPasswordPage/iOS/btn_Submit'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/ForgotPasswordPage/iOS/btn_Submit'), 0)
		}
	}
}