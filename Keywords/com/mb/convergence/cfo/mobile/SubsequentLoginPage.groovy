package com.mb.convergence.cfo.mobile

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.util.KeywordUtil

import internal.GlobalVariable

/*
 * Author Name: Syazzwii
 * Created Date: 10/06/2025
 * Modified Date: 20/06/2025
 *
 */

public class SubsequentLoginPage {

	def static click_add_new_userId() {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/SubsequentLoginPage/Android/btn_Add_New_UserId'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/SubsequentLoginPage/Android/btn_Add_New_UserId'), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/SubsequentLoginPage/iOS/btn_Add_New_UserId'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/SubsequentLoginPage/iOS/btn_Add_New_UserId'), 0)
		}
	}

	def static click_login_with_pin() {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/SubsequentLoginPage/Android/btn_Login_With_Pin'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/SubsequentLoginPage/Android/btn_Login_With_Pin'), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/SubsequentLoginPage/iOS/btn_Login_With_Pin'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/SubsequentLoginPage/iOS/btn_Login_With_Pin'), 0)
		}
	}

	def static verify_welcome_text(String expWelcomeTxt) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/SubsequentLoginPage/Android/txt_Welcome', ['welcomeTxt': expWelcomeTxt])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/SubsequentLoginPage/iOS/txt_Welcome', ['welcomeTxt': expWelcomeTxt])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actWelcomeTxt = Mobile.getText(testObj, 0)
		KeywordUtil.logInfo("Actual Welcome Text: " + actWelcomeTxt)
		KeywordUtil.logInfo("Expected Welcome Text: " + expWelcomeTxt)

		assert actWelcomeTxt.contains(expWelcomeTxt) : ("Welcome text assertion failed. Expected text to be contained: " + expWelcomeTxt + ", but got: " + actWelcomeTxt)
		Mobile.takeScreenshot()
	}

	def static verify_userId(String fullUserId) {

		String maskedUserId = fullUserId.substring(0, 2) + "******" + fullUserId.substring(fullUserId.length() - 2)
		def testObj
		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/SubsequentLoginPage/Android/txt_Full_User_Id', ['maskedUserId': maskedUserId])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/SubsequentLoginPage/iOS/txt_Full_User_Id', ['maskedUserId': maskedUserId])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		String expUserId = maskedUserId
		String actualUserId = Mobile.getText(testObj, 0)

		KeywordUtil.logInfo("Actual User Id: " + actualUserId)
		KeywordUtil.logInfo("Expected User Id: " + expUserId)

		assert actualUserId.contains(expUserId) : ("Company name assertion failed. Expected text to be contained: " + actualUserId + ", but got: " + actualUserId)
		Mobile.takeScreenshot()
	}


	def static click_userId(String fullUserId) {
		String maskedUserId = fullUserId.substring(0, 2) + "******" + fullUserId.substring(fullUserId.length() - 2)
		//		String maskedUserId = fullUserId.substring(0, 2) + "*****" + fullUserId.substring(fullUserId.length() - 2)
		def testObj
		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/SubsequentLoginPage/Android/txt_Full_User_Id', ['maskedUserId': maskedUserId])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/SubsequentLoginPage/iOS/txt_Full_User_Id', ['maskedUserId': maskedUserId])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actualUserId = Mobile.getText(testObj, 0)
		//		assert actualUserId == maskedUserId
		Mobile.tap(testObj, 0)
	}
}
