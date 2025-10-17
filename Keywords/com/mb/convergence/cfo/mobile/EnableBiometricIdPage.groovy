package com.mb.convergence.cfo.mobile

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling

import internal.GlobalVariable
import com.kms.katalon.core.util.KeywordUtil

public class EnableBiometricIdPage {
	def static click_skip(String skip) {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/EnableBiometricIdPage/Android/btn_Skip_p', ['skip': skip]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/EnableBiometricIdPage/Android/btn_Skip_p', ['skip': skip]), 0 ,FailureHandling.OPTIONAL)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/EnableBiometricIdPage/iOS/btn_Skip', ['skip': skip]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/EnableBiometricIdPage/iOS/btn_Skip', ['skip': skip]), 0 ,FailureHandling.OPTIONAL)
		}
	}


	def static verify_enable_biometric_id_title(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/EnableBiometricIdPage/Android/title_Enable_Biometric_Id_p', ['enableBiometricId': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/EnableBiometricIdPage/iOS/title_Enable_Biometric_Id', ['enableBiometricId': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Enable biometric id title is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Enable biometric id title is not visible")
		}
	}

	def static verify_enable_biometric_id(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/EnableBiometricIdPage/Android/txt_Enable_Biometric_Id_p', ['enableBiometricId': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/EnableBiometricIdPage/iOS/txt_Enable_Biometric_Id', ['enableBiometricId': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Enable biometric id is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Enable biometric id is not visible")
		}
	}

	def static verify_details(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/EnableBiometricIdPage/Android/txt_Details_p', ['details': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/EnableBiometricIdPage/iOS/txt_Details', ['details': expText])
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
			KeywordUtil.markFailed("Details is not visible")
		}
	}
	def static verify_enable_now_button(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/EnableBiometricIdPage/Android/btn_Enable_Now_p', ['enable': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/EnableBiometricIdPage/iOS/btn_Enable_Now', ['enable': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Enable now button is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Enable now button is not visible")
		}
	}
	def static verify_skip_button(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/EnableBiometricIdPage/Android/btn_Skip_p', ['skip': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/EnableBiometricIdPage/iOS/btn_Skip', ['skip': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Skip button is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Skip button is not visible")
		}
	}
}
