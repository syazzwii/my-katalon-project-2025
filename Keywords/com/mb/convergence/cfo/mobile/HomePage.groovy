package com.mb.convergence.cfo.mobile

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.util.KeywordUtil

import internal.GlobalVariable
import com.mb.convergence.util.DataUtils as dataUtils
import com.kms.katalon.core.mobile.helper.MobileElementCommonHelper
import com.kms.katalon.core.testobject.TestObject
import org.openqa.selenium.WebElement


import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.ObjectRepository
import com.kms.katalon.core.testobject.SelectorMethod
import org.openqa.selenium.By

import io.appium.java_client.AppiumDriver

import java.math.BigDecimal
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.concurrent.locks.Condition
import java.text.DecimalFormat
import java.math.RoundingMode
import java.math.MathContext

import io.appium.java_client.ios.IOSDriver

import java.util.Map.Entry


import com.mb.convergence.cfo.mobile.SwipeUtil
import com.mb.convergence.cfo.mobile.CommonFunction
import com.mb.convergence.util.DataUtils



import java.text.SimpleDateFormat

import org.openqa.selenium.StaleElementReferenceException
import org.testng.Assert

import com.mb.convergence.cfo.mobile.CommonFunction as common_page
//import io.appium.java_client.MobileBy
//import io.appium.java_client.MobileElement


/*
 * Author Name: Syazzwii
 * Created Date: 11/06/2025
 * Modified Date: 15/07/2025
 *
 */

public class HomePage {
	static Map languageMap = DataUtils.loadLanguageData()

	def static click_cancel() {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/Android/btn_Cancel'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/Android/btn_Cancel'), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/iOS/btn_Cancel'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/iOS/btn_Cancel'), 0)
		}
	}

	def static click_close() {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/Android/btn_Close'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/Android/btn_Close'), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/iOS/btn_Close'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/iOS/btn_Close'), 0)
		}
	}

	def static click_logout_btn() {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/Android/btn_Logout'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/Android/btn_Logout'), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/iOS/btn_Logout'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/iOS/btn_Logout'), 0)
		}
	}

	def static click_pay_and_collect() {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/Android/btn_Pay_And_Collect'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/Android/btn_Pay_And_Collect'), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/iOS/btn_Pay_And_Collect'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/iOS/btn_Pay_And_Collect'), 0)
		}
	}

	def static click_secure2u() {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/Android/btn_Secure2U'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/Android/btn_Secure2U'), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/iOS/btn_Secure2U'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/iOS/btn_Secure2U'), 0)
		}
	}

	def static click_sidemenu() {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/Android/btn_Side_Menu'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/Android/btn_Side_Menu'), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/iOS/btn_Side_Menu'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/iOS/btn_Side_Menu'), 0)
		}
	}

	def static click_statements() {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/Android/btn_Statements'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/Android/btn_Statements'), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/iOS/btn_Statements'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/iOS/btn_Statements'), 0)
		}
	}

	def static click_tasks() {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/Android/btn_Tasks'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/Android/btn_Tasks'), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/iOS/btn_Tasks'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/iOS/btn_Tasks'), 0)
		}
	}

	def static click_transaction_status() {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/Android/btn_Transaction_Status'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/Android/btn_Transaction_Status'), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/iOS/btn_Transaction_Status'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/iOS/btn_Transaction_Status'), 0)
		}
	}

	def static click_virtual_accounts() {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/Android/btn_Virtual_Accounts'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/Android/btn_Virtual_Accounts'), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/iOS/btn_Virtual_Accounts'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/iOS/btn_Virtual_Accounts'), 0)
		}
	}

	def static click_logout_icon() {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/Android/icon_Logout'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/Android/icon_Logout'), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/iOS/icon_Logout'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/iOS/icon_Logout'), 0)
		}
	}

	def static verify_company_name(String expCompanyName) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/Android/txt_Company_Name_p', ['companyName': expCompanyName])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/iOS/txt_Company_Name', ['companyName': expCompanyName])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actCompanyName = Mobile.getText(testObj, 0)
		KeywordUtil.logInfo("Actual Company Name: " + actCompanyName)
		KeywordUtil.logInfo("Expected Company Name: " + expCompanyName)

		assert actCompanyName.contains(expCompanyName) : ("Company name assertion failed. Expected text to be contained: " + expCompanyName + ", but got: " + actCompanyName)
		Mobile.takeScreenshot()
	}

	def static verify_logout_text(String expLogoutTxt) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/Android/txt_Logout', ['logout': expLogoutTxt])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/HomePage/iOS/txt_Logout', ['logout': expLogoutTxt])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actLogoutTxt = Mobile.getText(testObj, 0)
		KeywordUtil.logInfo("Actual Logout Text: " + actLogoutTxt)
		KeywordUtil.logInfo("Expected Logout Text: " + expLogoutTxt)

		assert actLogoutTxt == expLogoutTxt : ("Logout message assertion failed. Expected text to be contained: " + expLogoutTxt + ", but got: " + actLogoutTxt)
		Mobile.takeScreenshot()
	}

	def static verify_deposit(String expDepositTxt) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/btn_deposit', ['deposit': expDepositTxt])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/btn_deposit', ['deposit': expDepositTxt])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actDepositTxt = Mobile.getText(testObj, 0)
		KeywordUtil.logInfo("Actual Text: " + actDepositTxt)
		KeywordUtil.logInfo("Expected Text: " + expDepositTxt)

		//		assert actDepositTxt == expDepositTxt : ("Logout message assertion failed. Expected text to be contained: " + expDepositTxt + ", but got: " + actDepositTxt)
		Mobile.verifyMatch(actDepositTxt, expDepositTxt, false, FailureHandling.OPTIONAL)
		Mobile.takeScreenshot()
	}

	def static click_deposit(String expDepositTxt) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/btn_deposit', ['deposit': expDepositTxt])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/btn_deposit', ['deposit': expDepositTxt])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		Mobile.tap(testObj, 0)
	}

	def static verify_investment(String expInvestmentTxt) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/btn_investment', ['investment': expInvestmentTxt])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/btn_investment', ['investment': expInvestmentTxt])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actInvestmentTxt = Mobile.getText(testObj, 0)
		KeywordUtil.logInfo("Actual Text: " + actInvestmentTxt)
		KeywordUtil.logInfo("Expected Text: " + expInvestmentTxt)

		//		assert actInvestmentTxt == expInvestmentTxt : ("Assertion failed. Expected text to be contained: " + expInvestmentTxt + ", but got: " + actInvestmentTxt)
		Mobile.verifyMatch(actInvestmentTxt, expInvestmentTxt, false, FailureHandling.OPTIONAL)
		Mobile.takeScreenshot()
	}

	def static click_investment(String expInvestmentTxt) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/btn_investment', ['investment': expInvestmentTxt])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/btn_investment', ['investment': expInvestmentTxt])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		Mobile.tap(testObj, 0)
	}

//	def static verify_loans_financing(String expTxt) {
//		def testObj
//
//		if(GlobalVariable.PLATFORM_NAME == 'Android') {
//			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/btn_loans_financing', ['loans_financing': expTxt])
//		} else {
//			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/btn_loans_financing', ['loans_financing': expTxt])
//		}
//
//		int maxSwipes = 5
//		int swipeCount = 0
//		boolean found = false
//
//		while (swipeCount < maxSwipes && !Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT, FailureHandling.OPTIONAL)) {
//			def container
//
//			if (GlobalVariable.PLATFORM_NAME == 'Android') {
//				container = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/container_1')
//			} else {
//				container = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/container_1')
//			}
//
//			SwipeUtil.swipeLeftInViewGroup(container)
//			swipeCount++
//		}
//		if (Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT, FailureHandling.OPTIONAL)) {
//			found = true
//			//					Mobile.tap(testObj, 0)
//			Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)
//
//			String actTxt = Mobile.getText(testObj, 0)
//			KeywordUtil.logInfo("Actual Logout Text: " + actTxt)
//			KeywordUtil.logInfo("Expected Logout Text: " + expTxt)
//
//			assert actTxt == expTxt : ("Assertion failed. Expected text to be contained: " + expTxt + ", but got: " + actTxt)
//			Mobile.takeScreenshot()
//		} else {
//			KeywordUtil.markFailed("Element not found after swiping ${swipeCount} times.")
//		}
//	}

//	def static click_loans_financing(String expTxt) {
//		def testObj
//
//		if(GlobalVariable.PLATFORM_NAME == 'Android') {
//			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/btn_loans_financing', ['loans_financing': expTxt])
//		} else {
//			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/btn_loans_financing', ['loans_financing': expTxt])
//		}
//
//		int maxSwipes = 5
//		int swipeCount = 0
//		boolean found = false
//
//		while (swipeCount < maxSwipes && !Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT, FailureHandling.OPTIONAL)) {
//			SwipeUtil.swipeLeft()
//			swipeCount++
//		}
//		if (Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT, FailureHandling.OPTIONAL)) {
//			found = true
//			Mobile.tap(testObj, 0)
//		} else {
//			KeywordUtil.markFailed("Element not found after swiping ${swipeCount} times.")
//		}
//	}
	
	def static verify_loans_financing(String expTxt) {
//		def testObj
		TestObject testObj = new TestObject()
	
//		if (GlobalVariable.PLATFORM_NAME == 'Android') {
//			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/btn_loans_financing', ['loans_financing': expTxt])
//		} else {
//			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/btn_loans_financing', ['loans_financing': expTxt])
//		}
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='"+expTxt+"']")
		} else {
			testObj.addProperty("xpath", ConditionType.EQUALS, "//XCUIElementTypeOther[@name='"+expTxt+"']")
		}
		int maxSwipes = 5
		int swipeCount = 0
		boolean found = false

		while (swipeCount < maxSwipes && !Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT, FailureHandling.OPTIONAL)) {
			def container

			if (GlobalVariable.PLATFORM_NAME == 'Android') {
				container = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/container_1')
			} else {
				container = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/container_1')
			}

			SwipeUtil.swipeLeftInViewGroup(container)
			swipeCount++
		}

		if (Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT, FailureHandling.OPTIONAL)) {
			found = true
			Mobile.tap(testObj, 0)
		} else {
			KeywordUtil.markFailed("Element not found after swiping ${swipeCount} times.")
		}
	
//		while (!Mobile.waitForElementPresent(testObj, 2, FailureHandling.OPTIONAL)) {
//			def container
//	
//			if (GlobalVariable.PLATFORM_NAME == 'Android') {
//				container = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/container_1')
//			} else {
//				container = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/container_1')
//			}
//	
//			SwipeUtil.swipeLeftInViewGroup(container)
//		}
	
		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)
		String actTxt = Mobile.getText(testObj, 0)
	
		KeywordUtil.logInfo("Actual Text: " + actTxt)
		KeywordUtil.logInfo("Expected Text: " + expTxt)
	
		Mobile.verifyMatch(actTxt, expTxt, false, FailureHandling.CONTINUE_ON_FAILURE)
		Mobile.takeScreenshot()
	}
	
	
	def static click_loans_financing(String expTxt) {
		def testObj
	
		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/btn_loans_financing', ['loans_financing': expTxt])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/btn_loans_financing', ['loans_financing': expTxt])
		}
	
		while (!Mobile.waitForElementPresent(testObj, 2, FailureHandling.OPTIONAL)) {
			SwipeUtil.swipeLeft()
		}
	
		Mobile.tap(testObj, 0)
	}

	def static verify_other_bank_acc(String expTxt) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/btn_other_bank_acc', ['other_bank_acc': expTxt])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/other_bank_acc', ['other_bank_acc': expTxt])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actDepositTxt = Mobile.getText(testObj, 0)
		KeywordUtil.logInfo("Actual Logout Text: " + actDepositTxt)
		KeywordUtil.logInfo("Expected Logout Text: " + expTxt)

		assert actDepositTxt == expTxt : ("Assertion failed. Expected text to be contained: " + expTxt + ", but got: " + actDepositTxt)
		Mobile.takeScreenshot()
	}

	def static click_other_bank_account(String expTxt) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/btn_other_bank_acc', ['other_bank_acc': expTxt])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/btn_other_bank_acc', ['other_bank_acc': expTxt])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		Mobile.tap(testObj, 0)
	}

	def static verify_trade_finance_service(String expTxt) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/btn_trade_finance_and_services', ['trade_finance_services': expTxt])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/btn_trade_finance_and_services', ['trade_finance_services': expTxt])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actTxt = Mobile.getText(testObj, 0)
		KeywordUtil.logInfo("Actual Text: " + actTxt)
		KeywordUtil.logInfo("Expected Text: " + expTxt)

		assert actTxt == expTxt : ("Assertion failed. Expected text to be contained: " + expTxt + ", but got: " + actTxt)
		Mobile.takeScreenshot()
	}

	def static click_trade_finance_service(String expTxt) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/btn_trade_finance_and_services', ['trade_finance_services': expTxt])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/btn_trade_finance_and_services', ['trade_finance_services': expTxt])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		Mobile.tap(testObj, 0)
	}

	def static verify_current_account_text(String expTxt) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/txt_current_acc', ['current_acc': expTxt])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/txt_current_acc', ['current_acc': expTxt])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actTxt = Mobile.getText(testObj, 0)
		KeywordUtil.logInfo("Actual Text: " + actTxt)
		KeywordUtil.logInfo("Expected Text: " + expTxt)

		Mobile.verifyMatch(actTxt, expTxt, false, FailureHandling.CONTINUE_ON_FAILURE)
		Mobile.takeScreenshot()
	}

	def static verify_current_account_no_of_account1(String current_acc, String expTxt) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/txt_no_of_acc_ca', ['current_acc': current_acc])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/txt_no_of_acc_ca', ['current_acc': current_acc])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actTxt = Mobile.getText(testObj, 0)
		KeywordUtil.logInfo("Actual Text: " + actTxt)
		KeywordUtil.logInfo("Expected Text: " + expTxt)

		Mobile.verifyMatch(actTxt, expTxt, false, FailureHandling.CONTINUE_ON_FAILURE)
		Mobile.takeScreenshot()
	}

	/*
	 * verifying number of sub accounts
	 */
	def static verify_current_account_no_of_account(List data, String current_acc) {
		def testObj

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/txt_no_of_acc_ca', ['current_acc': current_acc])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/txt_no_of_acc_ca', ['current_acc': current_acc])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actual_text = Mobile.getText(testObj, 0)
		String actual_no_of_accounts_based_sub_account = actual_text.replace("Accounts", "").trim()
		String expected_no_of_accounts = dataUtils.total_no_of_account_per_account(data).toString()

		KeywordUtil.logInfo("Actual accounts text: " + actual_text)
		KeywordUtil.logInfo("Extracted accounts number: " + actual_no_of_accounts_based_sub_account)
		KeywordUtil.logInfo("Expected accounts number: " + expected_no_of_accounts)

		Mobile.takeScreenshot()

		Mobile.verifyMatch(actual_no_of_accounts_based_sub_account, expected_no_of_accounts, false, FailureHandling.OPTIONAL)
	}


	def static verify_current_account_ledger_balance(String current_acc, String expTxt) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/txt_ledger_balance_ca', ['current_acc': current_acc])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/txt_ledger_balance_ca', ['current_acc': current_acc])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actTxt = Mobile.getText(testObj, 0)
		KeywordUtil.logInfo("Actual Text: " + actTxt)
		KeywordUtil.logInfo("Expected Text: " + expTxt)

//		Mobile.verifyElementExist(actTxt, 10)
		Mobile.verifyMatch(actTxt, expTxt, false, FailureHandling.CONTINUE_ON_FAILURE)
		Mobile.takeScreenshot()
	}

	def static verify_current_account_ledger_balance_amount(String current_acc, String expTxt) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/txt_ledger_balance_amount_ca', ['current_acc': current_acc])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/txt_ledger_balance_amount_ca', ['current_acc': current_acc])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actTxt = Mobile.getText(testObj, 0)
		KeywordUtil.logInfo("Actual Text: " + actTxt)
		KeywordUtil.logInfo("Expected Text: " + expTxt)

		Mobile.verifyMatch(actTxt, expTxt, false, FailureHandling.CONTINUE_ON_FAILURE)
		Mobile.takeScreenshot()
	}

	def static verify_fixed_deposit_text(String expTxt) {
		def testObj

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/txt_fixed_deposit', ['fixed_deposit': expTxt])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/txt_fixed_deposit', ['fixed_deposit': expTxt])
		}

		int maxSwipes = 5
		int swipeCount = 0
		boolean found = false

		while (swipeCount < maxSwipes && !Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT, FailureHandling.OPTIONAL)) {
			//			SwipeUtil.swipeLeft()
			def container

			if (GlobalVariable.PLATFORM_NAME == 'Android') {
				container = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/container_2')
			} else {
				container = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/container_2')
			}

			SwipeUtil.swipeLeftInViewGroup(container)
			swipeCount++
		}

		if (Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT, FailureHandling.OPTIONAL)) {
			found = true
			String actTxt = Mobile.getText(testObj, 0)
			KeywordUtil.logInfo("Actual Text: " + actTxt)
			KeywordUtil.logInfo("Expected Text: " + expTxt)

			Mobile.verifyMatch(actTxt, expTxt, false, FailureHandling.CONTINUE_ON_FAILURE)
		} else {
			KeywordUtil.markFailed("Element not found after swiping ${swipeCount} times.")
		}

		Mobile.takeScreenshot()
	}

//	def static verify_term_loans_financing(String expTxt) {
//		def testObj
//
//		if (GlobalVariable.PLATFORM_NAME == 'Android') {
//			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/txt_fixed_deposit', ['fixed_deposit': expTxt])
//		} else {
//			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/txt_fixed_deposit', ['fixed_deposit': expTxt])
//		}
//
//		int maxSwipes = 5
//		int swipeCount = 0
//		boolean found = false
//
//		while (swipeCount < maxSwipes && !Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT, FailureHandling.OPTIONAL)) {
//			def container
//
//			if (GlobalVariable.PLATFORM_NAME == 'Android') {
//				container = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/container_2')
//			} else {
//				container = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/container_2')
//			}
//
//			SwipeUtil.swipeLeftInViewGroup(container)
//			swipeCount++
//		}
//
//		if (Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT, FailureHandling.OPTIONAL)) {
//			found = true
//			String actTxt = Mobile.getText(testObj, 0)
//			KeywordUtil.logInfo("Actual Text: " + actTxt)
//			KeywordUtil.logInfo("Expected Text: " + expTxt)
//
//			Mobile.verifyMatch(actTxt, expTxt, false, FailureHandling.CONTINUE_ON_FAILURE)
//		} else {
//			KeywordUtil.markFailed("Element not found after swiping ${swipeCount} times.")
//		}
//
//		Mobile.takeScreenshot()
//	}
	def static verify_term_loans_financing(String expTxt) {
		def testObj
	
		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/txt_fixed_deposit', ['fixed_deposit': expTxt])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/txt_fixed_deposit', ['fixed_deposit': expTxt])
		}
	
		while (!Mobile.waitForElementPresent(testObj, 0, FailureHandling.OPTIONAL)) {
			def container
	
			if (GlobalVariable.PLATFORM_NAME == 'Android') {
				container = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/container_2')
			} else {
				container = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/container_2')
			}
	
			SwipeUtil.swipeLeftInViewGroup(container)
		}
	
		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)
		String actTxt = Mobile.getText(testObj, 0)
	
		KeywordUtil.logInfo("Actual Text: " + actTxt)
		KeywordUtil.logInfo("Expected Text: " + expTxt)
	
		Mobile.verifyMatch(actTxt, expTxt, false, FailureHandling.CONTINUE_ON_FAILURE)
		Mobile.takeScreenshot()
	}
	
	
	def static verify_fixed_deposit_no_of_account(String fixed_deposit, String expTxt) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/txt_no_of_acc_fd', ['fixed_deposit': fixed_deposit])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/txt_no_of_acc_fd', ['fixed_deposit': fixed_deposit])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actTxt = Mobile.getText(testObj, 0)
		KeywordUtil.logInfo("Actual Text: " + actTxt)
		KeywordUtil.logInfo("Expected Text: " + expTxt)

		//		assert actTxt == expTxt : ("Assertion failed. Expected text to be contained: " + expTxt + ", but got: " + actTxt)
		Mobile.verifyMatch(actTxt, expTxt, false, FailureHandling.CONTINUE_ON_FAILURE)
		Mobile.takeScreenshot()
	}

	def static verify_fixed_deposit_principal_amount(String fixed_deposit, String expTxt) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/txt_principal_amount_fd', ['fixed_deposit': fixed_deposit])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/txt_principal_amount_fd', ['fixed_deposit': fixed_deposit])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actTxt = Mobile.getText(testObj, 0)
		KeywordUtil.logInfo("Actual Text: " + actTxt)
		KeywordUtil.logInfo("Expected Text: " + expTxt)

		//		assert actTxt == expTxt : ("Assertion failed. Expected text to be contained: " + expTxt + ", but got: " + actTxt)
		Mobile.verifyMatch(actTxt, expTxt, false, FailureHandling.CONTINUE_ON_FAILURE)
		Mobile.takeScreenshot()
	}

	def static verify_fixed_deposit_principal_amount_amount(String fixed_deposit, String expTxt) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/txt_principal_amount_amount_fd', ['fixed_deposit': fixed_deposit])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/txt_principal_amount_amount_fd', ['fixed_deposit': fixed_deposit])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actTxt = Mobile.getText(testObj, 0)
		KeywordUtil.logInfo("Actual Text: " + actTxt)
		KeywordUtil.logInfo("Expected Text: " + expTxt)

		//		assert actTxt == expTxt : ("Assertion failed. Expected text to be contained: " + expTxt + ", but got: " + actTxt)
		Mobile.verifyMatch(actTxt, expTxt, false, FailureHandling.CONTINUE_ON_FAILURE)
		Mobile.takeScreenshot()
	}

	def static verify_fixed_deposit_date(String fixed_deposit, String expTxt) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/date_fd', ['fixed_deposit': fixed_deposit])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/date_fd', ['fixed_deposit': fixed_deposit])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actTxt = Mobile.getText(testObj, 0)
		KeywordUtil.logInfo("Actual Text: " + actTxt)
		KeywordUtil.logInfo("Expected Text: " + expTxt)

		//		assert actTxt == expTxt : ("Assertion failed. Expected text to be contained: " + expTxt + ", but got: " + actTxt)
		Mobile.verifyMatch(actTxt, expTxt, false, FailureHandling.CONTINUE_ON_FAILURE)
		Mobile.takeScreenshot()
	}

	def static click_current_account1(String current_acc) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/txt_current_acc', ['current_acc': current_acc])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/txt_current_acc', ['current_acc': current_acc])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		Mobile.tap(testObj, 0)
	}

	def static click_current_account2(String current_acc) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/txt_current_acc', ['current_acc': current_acc])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/txt_current_acc', ['current_acc': current_acc])
		}

		// Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)
		boolean isPresent = Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT, FailureHandling.OPTIONAL)

		if (!isPresent) {
			KeywordUtil.markFailed("'${current_acc}' not found.")
			return
		}

		// Mobile.tap(testObj, 0)
		try {
			Mobile.tap(testObj, 0)
		} catch (Exception e) {
			KeywordUtil.markFailed("Failed to tap on the element: ${e.message}")
		}
	}

	def static click_current_account(List<String> accountNames) {
		def testObj
		boolean tapped = false

		for (String accName : accountNames) {
			if(GlobalVariable.PLATFORM_NAME == 'Android') {
				testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/txt_current_acc', ['current_acc': accName])
			} else {
				testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/txt_current_acc', ['current_acc': accName])
			}

			boolean isPresent = Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT, FailureHandling.OPTIONAL)

			if (isPresent) {
				try {
					Mobile.tap(testObj, 0)
					KeywordUtil.logInfo("Tapped on account: ${accName}")
					tapped = true
					break
				} catch (Exception e) {
					KeywordUtil.markWarning("Failed to tap on '${accName}': ${e.message}")
				}
			} else {
				KeywordUtil.logInfo("'${accName}' not found, trying next option...")
			}
		}

		if (!tapped) {
			KeywordUtil.markFailed("None of the account names were found or tapped: " + accountNames)
		}
	}



	def static click_fixed_deposit(String expTxt) {
		def testObj

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/txt_fixed_deposit',['fixed_deposit': expTxt])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/txt_current_acc',['fixed_deposit': expTxt])
		}

		int maxSwipes = 5
		int swipeCount = 0
		boolean found = false

		while (swipeCount < maxSwipes && !Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT, FailureHandling.OPTIONAL)) {
			SwipeUtil.swipeLeft()
			swipeCount++
		}

		//		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT, FailureHandling.OPTIONAL)) {
			found = true
			Mobile.tap(testObj, 0)
		} else {
			KeywordUtil.markFailed("Element not found after swiping ${swipeCount} times.")
		}
	}







	/*
	 * click company list 
	 */
	def static click_company_list() {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/dd_company_list'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/dd_company_list'), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/dd_company_list'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/dd_company_list'), 0)
		}
	}

	/*
	 * verifying overview section total accounts
	 */	

	def static verify_overview_accounts_list(String expected_accounts_list_txt) {
		List<String> expected_account_names = expected_accounts_list_txt.split(";").toList()
		List<String> actual_account_names = []

		def driver = MobileDriverFactory.getDriver()

		TestObject testObj

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/txt_1st_overview_acc')
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/txt_1st_overview_acc')
		}

		boolean isPresent = Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (!isPresent) {
			KeywordUtil.markFailedAndStop("Overview account element not present on screen")
		}

		String xpath = testObj.getSelectorCollection().get(SelectorMethod.XPATH)

		if (!xpath) {
			KeywordUtil.markFailedAndStop("No XPath found in test object for platform: ${GlobalVariable.PLATFORM_NAME}")
		}

		List<WebElement> account_elements = driver.findElements(By.xpath(xpath))

		for (WebElement el : account_elements) {
			actual_account_names.add(el.getText())
		}

		for (int i = 0; i < expected_account_names.size(); i++) {
			String expected = expected_account_names[i]
			String actual = actual_account_names.size() > i ? actual_account_names[i] : ""

			KeywordUtil.logInfo("Expected: ${expected}")
			KeywordUtil.logInfo("Actual: ${actual}")

			Mobile.takeScreenshot()
			Mobile.verifyMatch(actual, expected, false, FailureHandling.CONTINUE_ON_FAILURE)
		}
	}


	def static verify_overview_sub_accounts_list(String expected_sub_accounts_list_txt) {
		List<String> expected_names = expected_sub_accounts_list_txt.split(";").toList()
		List<String> actual_names = []

		AppiumDriver driver = MobileDriverFactory.getDriver()

		TestObject testObj
		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/txt_current_acc')
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/txt_current_acc')
		}

		boolean isPresent = Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)
		if (!isPresent) {
			KeywordUtil.markFailedAndStop("Sub-account list element not present on screen")
		}

		String xpath = testObj.getSelectorCollection().get(SelectorMethod.XPATH)
		if (!xpath) {
			KeywordUtil.markFailedAndStop("No XPath found in test object for platform: ${GlobalVariable.PLATFORM_NAME}")
		}

		List<WebElement> elements = driver.findElements(By.xpath(xpath))
		for (WebElement el : elements) {
			actual_names.add(el.getText())
		}

		for (int i = 0; i < expected_names.size(); i++) {
			String expected = expected_names[i]
			String actual = actual_names.size() > i ? actual_names[i] : ""

			KeywordUtil.logInfo("Expected Sub-Account: ${expected}")
			KeywordUtil.logInfo("Actual Sub-Account: ${actual}")

			Mobile.takeScreenshot()
			Mobile.verifyMatch(actual, expected, false, FailureHandling.CONTINUE_ON_FAILURE)
		}
	}


	def static verify_no_of_accounts_in_overview_list(List data, String no_of_accounts) {
		AppiumDriver driver = MobileDriverFactory.getDriver()

		TestObject testObj
		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/txt_no_of_acc_ca')
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/txt_no_of_acc_ca')
		}

		boolean isPresent = Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)
		if (!isPresent) {
			KeywordUtil.markFailedAndStop("Account count label not present on screen")
		}

		String rawXpath = testObj.getSelectorCollection().get(SelectorMethod.XPATH)
		if (!rawXpath) {
			KeywordUtil.markFailedAndStop("No XPath found in test object for platform: ${GlobalVariable.PLATFORM_NAME}")
		}

		String resolvedXpath = rawXpath.replace('${no_of_accounts}', no_of_accounts)
		List<WebElement> elements = driver.findElements(By.xpath(resolvedXpath))

		if (elements.isEmpty()) {
			KeywordUtil.markFailedAndStop("No element found for xpath: ${resolvedXpath}")
		}

		String actual = elements[0].getText().replace("Accounts", "").trim()
		String expected = dataUtils.total_no_of_account_per_account(data).toString()

		KeywordUtil.logInfo("Expected Count: ${expected}")
		KeywordUtil.logInfo("Actual Count: ${actual}")

		Mobile.takeScreenshot()
		Mobile.verifyMatch(actual, expected, false, FailureHandling.CONTINUE_ON_FAILURE)
	}

//	def static verify_amount_sub_accounts_in_overview_list(String notation1, List data, String column, String sub_account) {
//		AppiumDriver driver = MobileDriverFactory.getDriver()
//	
//		BigDecimal expectedAmount = amount_validation_as_per_account(data, column)
//		DecimalFormat df = new DecimalFormat("#,##0.00")
//		String formattedAmount = df.format(expectedAmount)
//		String expectedText = "${GlobalVariable.CURRENCY} ${formattedAmount}"
//	
//		TestObject to = new TestObject()
//	
//		if (GlobalVariable.PLATFORM_NAME == 'Android') {
//			to.addProperty("xpath",ConditionType.EQUALS,"(//android.widget.TextView[@text='" + notation1 + "']/following::android.widget.TextView[contains(@text, '" + formattedAmount + "')])[1]")
//		} else {
//			to.addProperty("xpath",ConditionType.EQUALS,"(//XCUIElementTypeStaticText[@name=\"" + notation1 + "\"]/following::XCUIElementTypeStaticText[contains(@name,'" + formattedAmount + "')])[1]")
//		}
//	
//		boolean isPresent = Mobile.waitForElementPresent(to, GlobalVariable.DEFAULT_TIMEOUT)
//		if (!isPresent) {
//			KeywordUtil.markFailedAndStop("Account amount label not present for ${notation1}")
//		}
//	
//		String actTxt = Mobile.getText(to, 0)
//		actTxt = actTxt.replaceAll("\\u00A0", " ").trim()
//		expectedText = expectedText.trim()
//	
//		KeywordUtil.logInfo("Expected Amount: ${expectedText}")
//		KeywordUtil.logInfo("Actual Amount from UI: ${actTxt}")
//		takeScreenshot()
//	
//		if (!actTxt.equals(expectedText)) {
//			KeywordUtil.markFailed("Amount mismatch! Expected: '${expectedText}' | Actual: '${actTxt}'")
//		} else {
//			KeywordUtil.logInfo("Amount verified successfully")
//		}
//	}
	
	def static verify_amount_sub_accounts_in_overview_list(String current_acc, List data, String column, String sub_account) {
		AppiumDriver driver = MobileDriverFactory.getDriver()

		TestObject testObj
		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/txt_ledger_balance_amount_ca', ['current_acc': current_acc])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/txt_ledger_balance_amount_ca', ['current_acc': current_acc])
		}

		boolean isPresent = Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)
		if (!isPresent) {
			KeywordUtil.markFailedAndStop("Account amount label not present on screen")
		}

		BigDecimal expectedAmount = amount_validation_as_per_account(data, column)
//		String expectedAmount = amount_validation_as_per_account(data, column)
		String actTxt = Mobile.getText(testObj, 0)

		DecimalFormat df = new DecimalFormat("#,##0.00")
		String formattedAmount = df.format(expectedAmount)
		String expectedText = "${GlobalVariable.CURRENCY} ${formattedAmount}"
//		String expectedText = "${GlobalVariable.CURRENCY} ${expectedAmount}"

		KeywordUtil.logInfo("Expected Amount (formatted): ${expectedText}")
		KeywordUtil.logInfo("Actual Amount from UI: ${actTxt}")

		takeScreenshot()

		Mobile.verifyMatch(actTxt, expectedText, false, FailureHandling.OPTIONAL)
	}
	
	static String getElementTextSafe(WebElement el) {
		def candidates = [
			"getText",
			"label",
			"name",
			"value"
		]
		for (attr in candidates) {
			try {
				String val = (attr == "getText") ? el.getText() : el.getAttribute(attr)
				if (val && !val.trim().isEmpty()) {
					return val
				}
			} catch (Exception ignore) {}
		}
		return null
	}

	def static verify_current_account_date(String current_acc) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/date_ca', ['current_acc': current_acc])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/date_ca', ['current_acc': current_acc])
		}

		boolean isPresent = Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT, FailureHandling.OPTIONAL)

		if (!isPresent) {
			KeywordUtil.markWarning("'${current_acc}' not found.")
			return
		}

		String actTxt = Mobile.getText(testObj, 0, FailureHandling.OPTIONAL).replace("As of", "").trim()

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy")
		String expectedDate = LocalDate.now().format(formatter)

		KeywordUtil.logInfo("Actual Text: " + actTxt)
		KeywordUtil.logInfo("Expected Text: " + expectedDate)

		Mobile.verifyMatch(actTxt, expectedDate, false, FailureHandling.CONTINUE_ON_FAILURE)
		Mobile.takeScreenshot()
	}

	def static verify_unit_trust_date(String current_acc) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/date_ca', ['current_acc': current_acc])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/date_ca', ['current_acc': current_acc])
		}

		boolean isPresent = Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT, FailureHandling.OPTIONAL)

		if (!isPresent) {
			KeywordUtil.markWarning("'${current_acc}' not found.")
			return
		}

		String actTxt = Mobile.getText(testObj, 0, FailureHandling.OPTIONAL).replace("As of", "").trim()

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy")
		String expectedDate = LocalDate.now().minusDays(1).format(formatter)

		KeywordUtil.logInfo("Actual Text: " + actTxt)
		KeywordUtil.logInfo("Expected Text: " + expectedDate)

		Mobile.verifyMatch(actTxt, expectedDate, false, FailureHandling.CONTINUE_ON_FAILURE)
		Mobile.takeScreenshot()
	}

	def static verify_overdraft_date(String current_acc) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/date_ca', ['current_acc': current_acc])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/date_ca', ['current_acc': current_acc])
		}

		boolean isPresent = Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT, FailureHandling.OPTIONAL)

		if (!isPresent) {
			KeywordUtil.markWarning("'${current_acc}' not found.")
			return
		}

		String actTxt = Mobile.getText(testObj, 0, FailureHandling.OPTIONAL).replace("As of", "").trim()

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy")
		String expectedDate = LocalDate.now().minusDays(1).format(formatter)

		KeywordUtil.logInfo("Actual Text: " + actTxt)
		KeywordUtil.logInfo("Expected Text: " + expectedDate)

		Mobile.verifyMatch(actTxt, expectedDate, false, FailureHandling.CONTINUE_ON_FAILURE)
		Mobile.takeScreenshot()
	}

	def static verify_date_stamp_overview_accounts(String current_acc) {
		AppiumDriver driver = MobileDriverFactory.getDriver()

		TestObject testObj
		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/date_ca', ['current_acc': current_acc])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/date_ca', ['current_acc': current_acc])
		}

		boolean isPresent = Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)
		if (!isPresent) {
			KeywordUtil.markFailedAndStop("Timestamp label not present on screen")
		}

		String xpath = testObj.getSelectorCollection().get(SelectorMethod.XPATH)
		if (!xpath) {
			KeywordUtil.markFailedAndStop("No XPath found in test object for platform: ${GlobalVariable.PLATFORM_NAME}")
		}

		List<WebElement> matchedElements = driver.findElements(By.xpath(xpath))
		if (matchedElements.isEmpty()) {
			KeywordUtil.markFailedAndStop("Timestamp element not found")
		}
		WebElement element = matchedElements.first()
		String actualStamp = element.getText().replace("As of", "").trim()

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy")
		String expectedDate = LocalDate.now().format(formatter)

		KeywordUtil.logInfo("Expected Date: ${expectedDate}")
		KeywordUtil.logInfo("Actual Date: ${actualStamp}")

		Mobile.takeScreenshot()
		Mobile.verifyMatch(actualStamp, expectedDate, false, FailureHandling.CONTINUE_ON_FAILURE)
	}


	/*
	 * click overview sub accounts from menu displaying
	 */
	def static click_overview_sub_account_selection(String account_tab_name, String sub_account_selection) {
		TestObject testObj

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/txt_current_acc', ['current_acc': sub_account_selection])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/txt_current_acc', ['current_acc': sub_account_selection])
		}

		boolean isPresent = Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)
		if (!isPresent) {
			KeywordUtil.markFailedAndStop("Sub-account selection element not present on screen for platform: ${GlobalVariable.PLATFORM_NAME}")
		}

		Mobile.tap(testObj, 0)
		Mobile.delay(1)

	}

	/*
	 * Verifying child companies dropdown list
	 */
	def static verify_child_companies_list(String parentCompany, String expectedChildCompaniesText) {
		verify_child_companies(parentCompany, expectedChildCompaniesText)
	}

	def static verify_child_companies(String parentCompany, String expectedChildCompaniesText) {

		TestObject defaultCompanyDropdown = getTestObject('txt_default_company_name')
		Mobile.tap(defaultCompanyDropdown, GlobalVariable.DEFAULT_TIMEOUT)

		List<WebElement> actualChildCompanyElements = MobileDriverFactory.getDriver().findElements("//android.widget.TextView[contains(@resource-id,'txt_child_companies')]")

		List<String> actualCompanies = []
		for (WebElement el : actualChildCompanyElements) {
			actualCompanies.add(el.getText().trim())
		}

		List<String> expectedCompanies = expectedChildCompaniesText.split(";").toList()
		expectedCompanies.add(parentCompany)

		takeScreenshot()
		// assert actualCompanies.sort() == expectedCompanies.sort() : "Expected: ${expectedCompanies.sort()} but got: ${actualCompanies.sort()}"
		Mobile.verifyMatch(actualCompanies.sort().toString(), expectedCompanies.sort().toString(), false, FailureHandling.CONTINUE_ON_FAILURE)
	}

	/*
	 * Select company from dropdown (based on visible text)
	 */
	def static select_company_name_from_dropdown(String companyName) {
		company_dd_selection(companyName)
	}

	def static company_dd_selection(String companyName) {
		TestObject companyItem = new TestObject()
		companyItem.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='${companyName}']")
		Mobile.tap(companyItem, GlobalVariable.DEFAULT_TIMEOUT)
	}

	/*
	 * select account from overview section
	 */
	def static select_account(String account_selection) {

		TestObject account_click = new TestObject()

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			account_click.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='"+account_selection+"']")
		} else {
			account_click.addProperty("xpath", ConditionType.EQUALS, "//XCUIElementTypeOther[@name='"+account_selection+"']")
		}
		int maxSwipes = 5
		int swipeCount = 0
		boolean found = false

		while (swipeCount < maxSwipes && !Mobile.waitForElementPresent(account_click, GlobalVariable.DEFAULT_TIMEOUT, FailureHandling.OPTIONAL)) {
			def container

			if (GlobalVariable.PLATFORM_NAME == 'Android') {
				container = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/container_1')
			} else {
				container = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/container_1')
			}

			SwipeUtil.swipeLeftInViewGroup(container)
			swipeCount++
		}

		if (Mobile.waitForElementPresent(account_click, GlobalVariable.DEFAULT_TIMEOUT, FailureHandling.OPTIONAL)) {
			found = true
			Mobile.tap(account_click, 0)
		} else {
			KeywordUtil.markFailed("Element not found after swiping ${swipeCount} times.")
		}

		Mobile.takeScreenshot()
		KeywordUtil.logInfo("The User clicked on the sub account name")
	}

	/*
	 * click overview sub accounts from menu displaying
	 */
	def static select_sub_account_from_overview_section1(String sub_account_selection) {
		TestObject overview_account_click = new TestObject()

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			overview_account_click.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='"+sub_account_selection+"']")
		} else {
			overview_account_click.addProperty("xpath", ConditionType.EQUALS, "(//XCUIElementTypeOther[contains(@name,'"+sub_account_selection +"')])[1]")
		}
		int maxSwipes = 5
		int swipeCount = 0
		boolean found = false

		while (swipeCount < maxSwipes && !Mobile.waitForElementPresent(overview_account_click, GlobalVariable.DEFAULT_TIMEOUT, FailureHandling.OPTIONAL)) {
			def container

			if (GlobalVariable.PLATFORM_NAME == 'Android') {
				container = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/container_2')
			} else {
				container = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/container_2')
			}

			SwipeUtil.swipeLeftInViewGroup(container)
			swipeCount++
		}

		if (Mobile.waitForElementPresent(overview_account_click, GlobalVariable.DEFAULT_TIMEOUT, FailureHandling.OPTIONAL)) {
			found = true
			Mobile.tap(overview_account_click, 0)
		} else {
			KeywordUtil.markFailed("Element not found after swiping ${swipeCount} times.")
		}

		Mobile.takeScreenshot()
		KeywordUtil.logInfo("The User clicked on the sub account name")
	}

	def static select_sub_account_from_overview_section(String sub_account_selection) {
		TestObject overview_account_click = new TestObject()
	
		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			overview_account_click.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='" + sub_account_selection + "']")
		} else {
			overview_account_click.addProperty("xpath", ConditionType.EQUALS, "(//XCUIElementTypeOther[contains(@name,'" + sub_account_selection + "')])[1]")
		}
	
		int maxSwipes = 5
		int swipeCount = 0
		boolean found = false
	
		while (swipeCount < maxSwipes && !found) {
			// ✅ check if element is present (short timeout per loop)
			if (Mobile.waitForElementPresent(overview_account_click, 2, FailureHandling.OPTIONAL)) {
				found = true
				break
			}
	
			def container
			if (GlobalVariable.PLATFORM_NAME == 'Android') {
				container = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/Android/container_2')
			} else {
				container = findTestObject('Object Repository/cfo_mobile/Account_Management/HomePage/iOS/container_2')
			}
	
			SwipeUtil.swipeLeftInViewGroup(container)
			swipeCount++
			Mobile.delay(1) 
		}
	
		if (found) {
			Mobile.waitForElementPresent(overview_account_click, 1)
			Mobile.tap(overview_account_click, 0)
			KeywordUtil.logInfo("Tapped on sub account '${sub_account_selection}' after ${swipeCount} swipes.")
		} else {
			KeywordUtil.markFailed("Element '${sub_account_selection}' not found after ${maxSwipes} swipes.")
		}
	
		Mobile.takeScreenshot()
		KeywordUtil.logInfo("The User clicked on the sub account name")
	}


	
	


	static BigDecimal amount_validation_as_per_account(List enterprise_data, String column) {
		BigDecimal sum = BigDecimal.ZERO
		DecimalFormat df = new DecimalFormat("#,##0.00")

		println("=== Sub-account amount aggregation debug ===")
		int index = 1

		for (Map<String, String> map : enterprise_data) {
			String rawValue = map[column]?.trim()

			if (!rawValue || rawValue == "-") {
				rawValue = "0.00"
			} else {
				rawValue = rawValue.replace(",", "")
			}

			BigDecimal value = new BigDecimal(rawValue)

			if (value.compareTo(BigDecimal.ZERO) == 0) {
				println("Row ${index}: Skipped (0.00)")
			} else {
				println("Row ${index}: Raw value: ${rawValue} | Adding: ${df.format(value)}")
				// use MathContext for precise addition (avoid floating-point rounding)
				sum = sum.add(value, new MathContext(30, RoundingMode.HALF_UP))
			}
			index++
		}

		println("Total expected sum (formatted): ${df.format(sum)}")
		println("=== End aggregation debug ===")

		return sum
	}



	/* Helper: Screenshot */
	def static takeScreenshot() {
		Mobile.takeScreenshot()
	}

	/* Helper: Path */
	def static TestObject getTestObject(String baseObjectId) {
		String platform = GlobalVariable.PLATFORM_NAME
		String path = "Object Repository/cfo_mobile/Account_Management/DepositPage"
		String fullPath = path + platform + "/" + baseObjectId
		return findTestObject(fullPath)
	}
}











