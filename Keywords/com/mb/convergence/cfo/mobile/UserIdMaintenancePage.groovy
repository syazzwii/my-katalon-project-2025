package com.mb.convergence.cfo.mobile

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.ObjectRepository
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil

import internal.GlobalVariable

/*
 * Author Name: Syazzwii
 * Created Date: 12/06/2025
 * Modified Date: 15/07/2025
 *
 */

public class UserIdMaintenancePage {

	def static verify_userId_maintenance(String expUserIdMaintenanceTxt) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/UserIdMaintenancePage/Android/txt_UserId_Maintenance', ['userIdMaintenance': expUserIdMaintenanceTxt])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/UserIdMaintenancePage/iOS/txt_UserId_Maintenance', ['userIdMaintenance': expUserIdMaintenanceTxt])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actUserIdMaintenanceTxt = Mobile.getText(testObj, 0)
		KeywordUtil.logInfo("Actual User Id Maintenance Text: " + actUserIdMaintenanceTxt)
		KeywordUtil.logInfo("Expected User Id Maintenance Text: " + expUserIdMaintenanceTxt)

		assert actUserIdMaintenanceTxt == expUserIdMaintenanceTxt : ("Logout message assertion failed. Expected text to be contained: " + expUserIdMaintenanceTxt + ", but got: " + actUserIdMaintenanceTxt)
		Mobile.takeScreenshot()
	}

	def static click_save_changes() {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/UserIdMaintenancePage/Android/btn_Save_Changes'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/UserIdMaintenancePage/Android/btn_Save_Changes'), 0, FailureHandling.OPTIONAL)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/UserIdMaintenancePage/iOS/btn_Save_Changes'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/UserIdMaintenancePage/iOS/btn_Save_Changes'), 0, FailureHandling.OPTIONAL)
		}
	}

	def static click_add_user_id() {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/UserIdMaintenancePage/Android/btn_Add_UserId'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/UserIdMaintenancePage/Android/btn_Add_UserId'), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/UserIdMaintenancePage/iOS/btn_Add_UserId'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/UserIdMaintenancePage/iOS/btn_Add_UserId'), 0)
		}
	}

	def static click_remove_user_id(String userId) {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			def testObj = findTestObject('Object Repository/cfo_mobile/May_Release/UserIdMaintenancePage/Android/icon_Remove_UserId', ['userId': userId])
			Mobile.waitForElementPresent(findTestObject(testObj), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(testObj, 0)
		}
		else {
			def testObj = findTestObject('Object Repository/cfo_mobile/May_Release/UserIdMaintenancePage/iOS/icon_Remove_UserId', ['userId': userId])
			Mobile.waitForElementPresent(findTestObject(testObj), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(testObj, 0)
		}
	}

	def static click_remove() {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/UserIdMaintenancePage/Android/btn_Remove'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/UserIdMaintenancePage/Android/btn_Remove'), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/UserIdMaintenancePage/iOS/btn_Remove'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/UserIdMaintenancePage/iOS/btn_Remove'), 0)
		}
	}

	def static click_cancel() {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/UserIdMaintenancePage/Android/btn_Cancel'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/UserIdMaintenancePage/Android/btn_Cancel'), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/UserIdMaintenancePage/iOS/btn_Cancel'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/UserIdMaintenancePage/iOS/btn_Cancel'), 0)
		}
	}

	def static click_got_it() {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/UserIdMaintenancePage/Android/btn_Got_It'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/UserIdMaintenancePage/Android/btn_Got_It'), 0, FailureHandling.OPTIONAL)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/UserIdMaintenancePage/iOS/btn_Got_It'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/UserIdMaintenancePage/iOS/btn_Got_It'), 0, FailureHandling.OPTIONAL)
		}
	}

	def static verify_successful_message(String expSuccessfulTxt) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/UserIdMaintenancePage/Android/txt_Successful', ['sucessful': expSuccessfulTxt])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/UserIdMaintenancePage/iOS/txt_Successful', ['sucessful': expSuccessfulTxt])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actSuccessfulTxt = Mobile.getText(testObj, 0)
		KeywordUtil.logInfo("Actual Successful Text: " + actSuccessfulTxt)
		KeywordUtil.logInfo("Expected Successful Text: " + expSuccessfulTxt)

		assert actSuccessfulTxt == expSuccessfulTxt : ("Logout message assertion failed. Expected text to be contained: " + expSuccessfulTxt + ", but got: " + actSuccessfulTxt)
		Mobile.takeScreenshot()
	}

	def static drag_and_drop_user_id() {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.takeScreenshot()

			TestObject fromObj = ObjectRepository.findTestObject('Object Repository/cfo_mobile/May_Release/UserIdMaintenancePage/Android/dynamic_View_Group', ['index': '1'])
			TestObject toObj = ObjectRepository.findTestObject('Object Repository/cfo_mobile/May_Release/UserIdMaintenancePage/Android/dynamic_View_Group', ['index': '2'])

			if (fromObj == null || toObj == null) {
				KeywordUtil.markFailed("One or both TestObjects could not be resolved.")
				return
			}

			try {
				Mobile.dragAndDrop(fromObj, toObj, 0)
				Mobile.delay(1)
				KeywordUtil.markPassed("Drag and drop action performed two user Ids.")
				Mobile.delay(1)
				Mobile.takeScreenshot()
			} catch (Exception e) {
				KeywordUtil.markFailed("Drag and drop failed: ${e.message}")
			}
		}
		else {
			Mobile.takeScreenshot()

			TestObject fromObj = ObjectRepository.findTestObject('Object Repository/cfo_mobile/May_Release/UserIdMaintenancePage/iOS/dynamic_View_Group', ['index': '1'])
			TestObject toObj = ObjectRepository.findTestObject('Object Repository/cfo_mobile/May_Release/UserIdMaintenancePage/iOS/dynamic_View_Group', ['index': '2'])

			if (fromObj == null || toObj == null) {
				KeywordUtil.markFailed("One or both TestObjects could not be resolved.")
				return
			}

			try {
				Mobile.dragAndDrop(fromObj, toObj, 0)
				Mobile.delay(1)
				KeywordUtil.markPassed("Drag and drop action performed two user Ids.")
				Mobile.delay(1)
				Mobile.takeScreenshot()
			} catch (Exception e) {
				KeywordUtil.markFailed("Drag and drop failed: ${e.message}")
			}
		}
	}
}
