package com.mb.convergence.cfo.mobile

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows

import internal.GlobalVariable

public class ResetPasswordPage {
	def static enter_new_password(String new_password) {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/ResetPasswordPage/Android/input_New_Password'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.setText(findTestObject('Object Repository/cfo_mobile/May_Release/ResetPasswordPage/Android/input_New_Password'), new_password, 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/ResetPasswordPage/iOS/input_New_Password'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.setText(findTestObject('Object Repository/cfo_mobile/May_Release/ResetPasswordPage/iOS/input_New_Password'), new_password, 0)
		}
	}

	def static re_enter_new_password(String new_password) {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/ResetPasswordPage/Android/input_Re_enter_New_Password'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.setText(findTestObject('Object Repository/cfo_mobile/May_Release/ResetPasswordPage/Android/input_Re_enter_New_Password'), new_password, 0)
			Mobile.hideKeyboard()
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/ResetPasswordPage/iOS/input_Re_enter_New_Password'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.setText(findTestObject('Object Repository/cfo_mobile/May_Release/ResetPasswordPage/iOS/input_Re_enter_New_Password'), new_password, 0)
		}
	}

	def static click_submit() {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/ResetPasswordPage/Android/btn_Submit'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/ResetPasswordPage/Android/btn_Submit'), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/ResetPasswordPage/iOS/btn_Submit'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/ResetPasswordPage/iOS/btn_Submit'), 0)
		}
	}
}
