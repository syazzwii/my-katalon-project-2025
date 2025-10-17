package com.mb.convergence.cfo.mobile

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.util.KeywordUtil

import internal.GlobalVariable

public class DeviceLinkedPage {
	def static verify_cancel_button_visible(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/DeviceLinkedPage/Android/btn_Cancel_p', ['cancel': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/DeviceLinkedPage/iOS/btn_Cancel', ['cancel': expText])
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

	def static verify_link_button_visible(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/DeviceLinkedPage/Android/btn_Link_p', ['link': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/DeviceLinkedPage/iOS/btn_Link', ['link': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Link button is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Link button is not visible")
		}
	}

	def static verify_date_registered_visible1(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/DeviceLinkedPage/Android/txt_Date_Registered', ['dateRegistered': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/DeviceLinkedPage/iOS/txt_Date_Registered', ['dateRegistered': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Date registered is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Date registered is not visible")
		}
	}

	def static verify_details_visible(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/DeviceLinkedPage/Android/txt_Details_p', ['details': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/DeviceLinkedPage/iOS/txt_Details', ['details': expText])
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

	def static verify_device_linked_visible(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/DeviceLinkedPage/Android/txt_Device_Linked_p', ['deviceLinked': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/DeviceLinkedPage/iOS/txt_Device_Linked', ['deviceLinked': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Device linked is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Device linked is not visible")
		}
	}

	def static verify_device_name_visible1(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/DeviceLinkedPage/Android/txt_Device_Name')
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/DeviceLinkedPage/iOS/txt_Device_Name')
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Device name is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Device name is not visible")
		}
	}

	def static verify_device_name_visible() {
		def testObj
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/DeviceLinkedPage/Android/txt_Device_Name')
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/DeviceLinkedPage/iOS/txt_Device_Name')
		}
		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)
		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			KeywordUtil.markPassed("Device name is visible: '${actText}'")
		} else {
			KeywordUtil.markFailed("Device name is not visible")
		}
	}





	def static verify_date_registered_visible() {
		def testObj
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/DeviceLinkedPage/Android/txt_Date_Registered')
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/DeviceLinkedPage/iOS/txt_Date_Registered')
		}
		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)
		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			KeywordUtil.markPassed("Date registered is visible: '${actText}'")
		} else {
			KeywordUtil.markFailed("Date registered is not visible")
		}
	}
}
