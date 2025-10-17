package com.mb.convergence.cfo.mobile.accountmanagement

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import java.math.BigDecimal
import java.time.LocalDate
import java.time.format.DateTimeFormatter

import org.openqa.selenium.WebElement

import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import com.mb.convergence.util.DataUtils as dataUtils

import internal.GlobalVariable
import io.appium.java_client.AppiumDriver

import java.util.concurrent.locks.Condition
import java.text.DecimalFormat
import java.math.RoundingMode
import java.math.MathContext

import io.appium.java_client.MobileCommand
import org.openqa.selenium.By


public class DepositPage {

	AppiumDriver driver = MobileDriverFactory.getDriver()

	def static verify_show_yesterday_details_text(String expTxt) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Android/AccountManagement/DepositPage/Android/txt_show_yesterday_details', ['yesterday_details': expTxt])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Android/AccountManagement/DepositPage/iOS/txt_show_yesterday_details', ['yesterday_details': expTxt])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actTxt = Mobile.getText(testObj, 0)
		KeywordUtil.logInfo("Actual Text: " + actTxt)
		KeywordUtil.logInfo("Expected Text: " + expTxt)

		Mobile.verifyMatch(actTxt, expTxt, false, FailureHandling.CONTINUE_ON_FAILURE)
		Mobile.takeScreenshot()
	}

	def static verify_toggle_button_visible(String yesterday_details) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Android/AccountManagement/DepositPage/Android/icon_toggle', ['yesterday_details': yesterday_details])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Android/AccountManagement/DepositPage/iOS/icon_toggle', ['yesterday_details': yesterday_details])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		Mobile.verifyElementExist(testObj, 0, FailureHandling.OPTIONAL)

		Mobile.takeScreenshot()
	}

	def static verify_company_text(String expTxt) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Android/AccountManagement/DepositPage/Android/txt_company', ['company': expTxt])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Android/AccountManagement/DepositPage/iOS/txt_company', ['company': expTxt])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actTxt = Mobile.getText(testObj, 0)
		KeywordUtil.logInfo("Actual Text: " + actTxt)
		KeywordUtil.logInfo("Expected Text: " + expTxt)

		Mobile.verifyMatch(actTxt, expTxt, false, FailureHandling.CONTINUE_ON_FAILURE)
		Mobile.takeScreenshot()
	}

	def static verify_current_account_button(String expTxt) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Android/AccountManagement/DepositPage/Android/btn_curr_acc', ['curr_acc': expTxt])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Android/AccountManagement/DepositPage/iOS/btn_curr_acc', ['curr_acc': expTxt])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actTxt = Mobile.getText(testObj, 0)
		KeywordUtil.logInfo("Actual Text: " + actTxt)
		KeywordUtil.logInfo("Expected Text: " + expTxt)

		Mobile.verifyMatch(actTxt, expTxt, false, FailureHandling.CONTINUE_ON_FAILURE)
		Mobile.takeScreenshot()
	}

	def static verify_consolidated_ledger_balance_text(String expTxt) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Android/AccountManagement/DepositPage/Android/txt_cons_ledger_bal', ['cons_ledger_bal': expTxt])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Android/AccountManagement/DepositPage/iOS/txt_cons_ledger_bal', ['cons_ledger_bal': expTxt])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actTxt = Mobile.getText(testObj, 0)
		KeywordUtil.logInfo("Actual Text: " + actTxt)
		KeywordUtil.logInfo("Expected Text: " + expTxt)

		Mobile.verifyMatch(actTxt, expTxt, false, FailureHandling.CONTINUE_ON_FAILURE)
		Mobile.takeScreenshot()
	}

	def static verify_consolidated_ledger_balance_amount_text(String cons_ledger_bal,String expTxt) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Android/AccountManagement/DepositPage/Android/txt_cons_ledger_bal_amount', ['cons_ledger_bal': cons_ledger_bal])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Android/AccountManagement/DepositPage/iOS/txt_cons_ledger_bal_amount', ['cons_ledger_bal': cons_ledger_bal])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actTxt = Mobile.getText(testObj, 0)
		KeywordUtil.logInfo("Actual Text: " + actTxt)
		KeywordUtil.logInfo("Expected Text: " + expTxt)

		Mobile.verifyMatch(actTxt, expTxt, false, FailureHandling.CONTINUE_ON_FAILURE)
		Mobile.takeScreenshot()
	}

	def static verify_consolidated_ledger_balance_tooltips_icon(String cons_ledger_bal) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Android/AccountManagement/DepositPage/Android/tooltips_icon_cons_ledger_bal', ['cons_ledger_bal': cons_ledger_bal])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Android/AccountManagement/DepositPage/iOS/tooltips_icon_cons_ledger_bal', ['cons_ledger_bal': cons_ledger_bal])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		Mobile.verifyElementExist(testObj, 0, FailureHandling.OPTIONAL)

		Mobile.takeScreenshot()
	}

	def static click_consolidated_ledger_balance_tooltips_icon(String cons_ledger_bal) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Android/AccountManagement/DepositPage/Android/tooltips_icon_cons_ledger_bal', ['cons_ledger_bal': cons_ledger_bal])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Android/AccountManagement/DepositPage/iOS/tooltips_icon_cons_ledger_bal', ['cons_ledger_bal': cons_ledger_bal])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		Mobile.tap(testObj, 0)
	}

	def static verify_consolidated_ledger_balance_tooltips_text(String expTxt) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Android/AccountManagement/DepositPage/Android/tooltips_details_cons_ledger_bal', ['expTxt': expTxt])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Android/AccountManagement/DepositPage/iOS/tooltips_details_cons_ledger_bal', ['expTxt': expTxt])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actTxt = Mobile.getText(testObj, 0)
		KeywordUtil.logInfo("Actual Text: " + actTxt)
		KeywordUtil.logInfo("Expected Text: " + expTxt)

		Mobile.verifyMatch(actTxt, expTxt, false, FailureHandling.CONTINUE_ON_FAILURE)
		Mobile.takeScreenshot()
		Mobile.tap(testObj, 0)
	}

	def static verify_consolidated_available_balance_text(String expTxt) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Android/AccountManagement/DepositPage/Android/txt_cons_available_bal', ['cons_available_bal': expTxt])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Android/AccountManagement/DepositPage/iOS/txt_cons_available_bal', ['cons_available_bal': expTxt])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actTxt = Mobile.getText(testObj, 0)
		KeywordUtil.logInfo("Actual Text: " + actTxt)
		KeywordUtil.logInfo("Expected Text: " + expTxt)

		Mobile.verifyMatch(actTxt, expTxt, false, FailureHandling.CONTINUE_ON_FAILURE)
		Mobile.takeScreenshot()
	}

	def static verify_consolidated_available_balance_amount_text(String cons_available_bal,String expTxt) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Android/AccountManagement/DepositPage/Android/txt_cons_available_bal_amount', ['cons_available_bal': cons_available_bal])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Android/AccountManagement/DepositPage/iOS/txt_cons_available_bal_amount', ['cons_available_bal': cons_available_bal])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actTxt = Mobile.getText(testObj, 0)
		KeywordUtil.logInfo("Actual Text: " + actTxt)
		KeywordUtil.logInfo("Expected Text: " + expTxt)

		Mobile.verifyMatch(actTxt, expTxt, false, FailureHandling.CONTINUE_ON_FAILURE)
		Mobile.takeScreenshot()
	}

	def static verify_consolidated_available_balance_tooltips_icon(String cons_available_bal) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Android/AccountManagement/DepositPage/Android/tooltips_icon_cons_available_bal', ['cons_available_bal': cons_available_bal])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Android/AccountManagement/DepositPage/iOS/tooltips_icon_cons_available_bal', ['cons_available_bal': cons_available_bal])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		Mobile.verifyElementExist(testObj, 0, FailureHandling.OPTIONAL)

		Mobile.takeScreenshot()
	}

	def static verify_consolidated_available_balance_tooltips_text(String expTxt) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Android/AccountManagement/DepositPage/Android/tooltips_details_cons_available_bal', ['expTxt': expTxt])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Android/AccountManagement/DepositPage/iOS/tooltips_details_cons_available_bal', ['expTxt': expTxt])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actTxt = Mobile.getText(testObj, 0)
		KeywordUtil.logInfo("Actual Text: " + actTxt)
		KeywordUtil.logInfo("Expected Text: " + expTxt)

		Mobile.verifyMatch(actTxt, expTxt, false, FailureHandling.CONTINUE_ON_FAILURE)
		Mobile.takeScreenshot()
		Mobile.tap(testObj, 0)
	}

	def static click_consolidated_available_balance_tooltips_icon(String cons_available_bal) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Android/AccountManagement/DepositPage/Android/tooltips_icon_cons_available_bal', ['cons_available_bal': cons_available_bal])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Android/AccountManagement/DepositPage/iOS/tooltips_icon_cons_available_bal', ['cons_available_bal': cons_available_bal])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		Mobile.tap(testObj, 0)
	}


	def static verify_fixed_deposit_button(String expTxt) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Android/AccountManagement/DepositPage/Android/btn_fixed_deposit', ['fixed_depo': expTxt])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Android/AccountManagement/DepositPage/iOS/btn_fixed_deposit', ['fixed_depo': expTxt])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actTxt = Mobile.getText(testObj, 0)
		KeywordUtil.logInfo("Actual Text: " + actTxt)
		KeywordUtil.logInfo("Expected Text: " + expTxt)

		Mobile.verifyMatch(actTxt, expTxt, false, FailureHandling.CONTINUE_ON_FAILURE)
		Mobile.takeScreenshot()
	}

	def static click_fixed_deposit_button(String expTxt) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Android/AccountManagement/DepositPage/Android/btn_fixed_deposit', ['fixed_depo': expTxt])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Android/AccountManagement/DepositPage/iOS/btn_fixed_deposit', ['fixed_depo': expTxt])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		Mobile.tap(testObj, 0)
	}

	def static verify_total_no_of_deposit_text(String expTxt) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Android/AccountManagement/DepositPage/Android/txt_total_no_of_depo', ['total_no_of_depo': expTxt])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Android/AccountManagement/DepositPage/iOS/txt_total_no_of_depo', ['total_no_of_depo': expTxt])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actTxt = Mobile.getText(testObj, 0)
		KeywordUtil.logInfo("Actual Text: " + actTxt)
		KeywordUtil.logInfo("Expected Text: " + expTxt)

		Mobile.verifyMatch(actTxt, expTxt, false, FailureHandling.CONTINUE_ON_FAILURE)
		Mobile.takeScreenshot()
	}

	def static verify_total_no_of_deposit_amount_text(String total_no_of_depo,String expTxt) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Android/AccountManagement/DepositPage/Android/txt_total_no_of_depo_amount', ['total_no_of_depo': total_no_of_depo])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Android/AccountManagement/DepositPage/iOS/txt_total_no_of_depo_amount', ['total_no_of_depo': total_no_of_depo])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actTxt = Mobile.getText(testObj, 0)
		KeywordUtil.logInfo("Actual Text: " + actTxt)
		KeywordUtil.logInfo("Expected Text: " + expTxt)

		Mobile.verifyMatch(actTxt, expTxt, false, FailureHandling.CONTINUE_ON_FAILURE)
		Mobile.takeScreenshot()
	}

	def static verify_consolidated_principal_amount_text(String expTxt) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Android/AccountManagement/DepositPage/Android/txt_cons_principal_amount', ['cons_principal_amount': expTxt])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Android/AccountManagement/DepositPage/iOS/txt_cons_principal_amount', ['cons_principal_amount': expTxt])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actTxt = Mobile.getText(testObj, 0)
		KeywordUtil.logInfo("Actual Text: " + actTxt)
		KeywordUtil.logInfo("Expected Text: " + expTxt)

		Mobile.verifyMatch(actTxt, expTxt, false, FailureHandling.CONTINUE_ON_FAILURE)
		Mobile.takeScreenshot()
	}

	def static verify_consolidated_principal_amount_amount_text(String cons_principal_amount,String expTxt) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Android/AccountManagement/DepositPage/Android/txt_cons_principal_amount_amount', ['cons_principal_amount': cons_principal_amount])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Android/AccountManagement/DepositPage/iOS/txt_cons_principal_amount_amount', ['cons_principal_amount': cons_principal_amount])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actTxt = Mobile.getText(testObj, 0)
		KeywordUtil.logInfo("Actual Text: " + actTxt)
		KeywordUtil.logInfo("Expected Text: " + expTxt)

		Mobile.verifyMatch(actTxt, expTxt, false, FailureHandling.CONTINUE_ON_FAILURE)
		Mobile.takeScreenshot()
	}







	/*
	 * Verify header of the page
	 */
	def static verify_header_of_deposit_ca(String expectedHeader) {
		TestObject testObj
		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/Android/txt_header_of_deposit_page', ['deposits': expectedHeader])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/iOS/txt_header_of_deposit_page', ['deposits': expectedHeader])
		}

		boolean isPresent = Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)
		if (!isPresent) {
			KeywordUtil.markFailedAndStop("Header element not present on screen")
		}

		String actualHeader = Mobile.getText(testObj, GlobalVariable.DEFAULT_TIMEOUT)
		Mobile.takeScreenshot()
		Mobile.verifyMatch(actualHeader, expectedHeader, false, FailureHandling.CONTINUE_ON_FAILURE)
	}

	/*
	 * Verify header of the page
	 */
	def static verify_header_of_investment_ut(String invesment) {
		if (invesment.endsWith('s')) {
			invesment = invesment.substring(0, invesment.length() - 1)
		}

		String containerXPath

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			containerXPath = "//android.widget.TextView[@text='${invesment}']"
			containerXPath = containerXPath.replace('${invesment}', invesment)
		} else if (GlobalVariable.PLATFORM_NAME == 'iOS') {
			containerXPath = "//XCUIElementTypeStaticText[@name='${invesment}']"
			containerXPath = containerXPath.replace('${invesment}', invesment)
		}

		TestObject container = new TestObject('btnContainer')
		container.addProperty('xpath', ConditionType.EQUALS, containerXPath)
		Mobile.waitForElementPresent(container, GlobalVariable.DEFAULT_TIMEOUT)

		String actTxt = Mobile.getText(container, 0)

		KeywordUtil.logInfo("Actual Text: " + actTxt)
		KeywordUtil.logInfo("Expected Text: " + invesment)

		Mobile.verifyMatch(actTxt, invesment, false, FailureHandling.CONTINUE_ON_FAILURE)
		Mobile.takeScreenshot()
	}

	/*
	 * Verify default toggle button is Off or not
	 */
	def static verify_toggle_btn_is_off(String yesterday_details) {
		String partialText = yesterday_details.substring(0, "Show Yesterday".length())

		TestObject toggleBtn
		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			toggleBtn = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/Android/icon_toggle',['yesterday_details': partialText])
		} else {
			//			toggleBtn = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/iOS/icon_toggle',['yesterday_details': partialText])
			toggleBtn = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/iOS/icon_toggle')
		}

		Mobile.takeScreenshot()
		boolean isToggleOff = Mobile.verifyElementNotChecked(toggleBtn, 2, FailureHandling.STOP_ON_FAILURE)

		TestObject toggleReminder
		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			toggleReminder = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/Android/toggle_reminder')
		} else {
			toggleReminder = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/iOS/toggle_reminder')
		}
		Mobile.verifyElementNotVisible(toggleReminder, 0, FailureHandling.STOP_ON_FAILURE)
	}

	/*
	 * Verify text of Toggle button
	 */
	def static verify_toggle_btn_txt(String yesterday_details) {
		String partialText = yesterday_details.substring(0, "Show Yesterday".length())
		TestObject testObj
		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/Android/txt_show_yesterday_details', ['yesterday_details': partialText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/iOS/txt_show_yesterday_details', ['yesterday_details': partialText])
		}
		String actualText = Mobile.getText(testObj, GlobalVariable.DEFAULT_TIMEOUT)
		Mobile.verifyMatch(actualText, yesterday_details, false, FailureHandling.OPTIONAL)
	}

	/*
	 * Verify default value open tagging dropdowns
	 */
	def static verify_list_of_company_button_default1(String company, String expTxt) {
		String containerXPath
		String textInsideXPath

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			containerXPath = "//android.widget.TextView[@text='${company}']/following-sibling::android.view.ViewGroup[1]"
			containerXPath = containerXPath.replace('${company}', company)

			textInsideXPath = containerXPath + "//android.widget.TextView"
		} else if (GlobalVariable.PLATFORM_NAME == 'iOS') {
			containerXPath = "//XCUIElementTypeStaticText[@name='${company}']/following-sibling::XCUIElementTypeOther[1]"
			containerXPath = containerXPath.replace('${company}', company)

			textInsideXPath = containerXPath + "//XCUIElementTypeStaticText"
		}

		TestObject container = new TestObject('btnContainer')
		container.addProperty('xpath', ConditionType.EQUALS, containerXPath)
		Mobile.waitForElementPresent(container, GlobalVariable.DEFAULT_TIMEOUT)

		TestObject childTextObj = new TestObject('childTextObj')
		childTextObj.addProperty('xpath', ConditionType.EQUALS, textInsideXPath)
		Mobile.waitForElementPresent(childTextObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actTxt = Mobile.getText(childTextObj, 0)

		KeywordUtil.logInfo("Actual Text: " + actTxt)
		KeywordUtil.logInfo("Expected Text: " + expTxt)

		Mobile.verifyMatch(actTxt, expTxt, false, FailureHandling.CONTINUE_ON_FAILURE)
		Mobile.takeScreenshot()
	}


	def static verify_list_of_company_button_default2(String company, String expTxt) {
		if (company.endsWith(':')) {
			company = company.substring(0, company.length() - 1)
		}
		TestObject to = new TestObject()
		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			to.addProperty("xpath", ConditionType.EQUALS,"//android.widget.TextView[@text='${company}']/following-sibling::android.view.ViewGroup[1]")
		} else {
			to.addProperty("xpath", ConditionType.EQUALS,"//XCUIElementTypeStaticText[@name='${company}']/following-sibling::XCUIElementTypeOther[1]")
		}
		Mobile.waitForElementPresent(to, 5)
		Mobile.verifyElementExist(to, 5)
		String actTxt = to


		KeywordUtil.logInfo("Actual Text: " + actTxt)
		KeywordUtil.logInfo("Expected Text: " + expTxt)

		Mobile.verifyMatch(actTxt, expTxt, false, FailureHandling.CONTINUE_ON_FAILURE)
		Mobile.takeScreenshot()
	}

	def static verify_list_of_company_button_default(String company, String expTxt) {
		if (company.endsWith(':')) {
			company = company.substring(0, company.length() - 1)
		}

		TestObject to = new TestObject()

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			to.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='${company}']/following-sibling::android.view.ViewGroup[1]")
		} else {
			to.addProperty("xpath", ConditionType.EQUALS, "//XCUIElementTypeStaticText[@name='${company}']/following-sibling::XCUIElementTypeOther[1]")
		}

		Mobile.waitForElementPresent(to, 5)
		Mobile.verifyElementExist(to, 5)

		String actTxt = Mobile.getText(to, 5).replace("", "").trim()

		KeywordUtil.logInfo("Actual Text: " + actTxt)
		KeywordUtil.logInfo("Expected Text: " + expTxt)

		Mobile.verifyMatch(actTxt, expTxt, false, FailureHandling.CONTINUE_ON_FAILURE)
		Mobile.takeScreenshot()
	}


	def static verify_default_value_open_tagging(String expectedCompany, String expectedAllCompanies) {
		TestObject companyObj, allCompaniesObj

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			companyObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/Android/txt_company')
			allCompaniesObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/Android/dd_all_companies_open_tagging')
		} else {
			companyObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/iOS/txt_company')
			allCompaniesObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/iOS/dd_all_companies_open_tagging')
		}

		String actualCompany = Mobile.getText(companyObj, GlobalVariable.DEFAULT_TIMEOUT)
		Mobile.takeScreenshot()
		Mobile.verifyMatch(actualCompany, expectedCompany, false, FailureHandling.CONTINUE_ON_FAILURE)

		String actualAllCompanies = Mobile.getText(allCompaniesObj, GlobalVariable.DEFAULT_TIMEOUT)
		Mobile.takeScreenshot()
		Mobile.verifyMatch(actualAllCompanies, expectedAllCompanies, false, FailureHandling.CONTINUE_ON_FAILURE)
	}

	/* Verify consolidated number of accounts in Deposit CA page */
	def static verify_no_of_accounts_in_deposit_ca_page(List data, String txAccounts, String expectedTxtNoOfAccounts) {
		TestObject txtNoOfAccountsObj, txtNoOfAccountsValueObj, ledgerBalPresentObj

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			txtNoOfAccountsObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/Android/txt_no_of_accounts')
			txtNoOfAccountsValueObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/Android/txt_no_of_accounts_value')
			ledgerBalPresentObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/Android/element_ledger_bal_present')
		} else {
			txtNoOfAccountsObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/iOS/txt_no_of_accounts')
			txtNoOfAccountsValueObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/iOS/txt_no_of_accounts_value')
			ledgerBalPresentObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/iOS/element_ledger_bal_present')
		}

		String actualTxtNoOfAccounts = Mobile.getText(txtNoOfAccountsObj, GlobalVariable.DEFAULT_TIMEOUT)
		Mobile.verifyMatch(actualTxtNoOfAccounts, expectedTxtNoOfAccounts, false, FailureHandling.CONTINUE_ON_FAILURE)

		String actualNoOfAccounts = Mobile.getText(txtNoOfAccountsValueObj, GlobalVariable.DEFAULT_TIMEOUT)
		String number = total_no_of_account_per_account(data).toString()
		String expectedNoOfAccounts = "${number}\n${txAccounts}"
		Mobile.takeScreenshot()
		Mobile.verifyMatch(actualNoOfAccounts, expectedNoOfAccounts, false, FailureHandling.CONTINUE_ON_FAILURE)

		int numberInt = number.toInteger()
		if (numberInt <= 20) {
			Mobile.verifyElementExist(ledgerBalPresentObj, 2)
		} else {
			Mobile.verifyElementNotExist(ledgerBalPresentObj, 2)
		}
	}

	/* Verify consolidated ledger balance in Deposit CA page */
	def static verify_consolidated_ledger_balance_in_deposit_ca_page(List data, String column, String expectedTxtConsolidatedLedgerBalance) {
		TestObject ledgerBalanceTxtObj, ledgerAmountObj

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			ledgerBalanceTxtObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/Android/txt_cons_ledger_bal', ['cons_ledger_bal': expectedTxtConsolidatedLedgerBalance])
			ledgerAmountObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/Android/txt_cons_ledger_bal_amount', ['cons_ledger_bal': expectedTxtConsolidatedLedgerBalance])
		} else {
			ledgerBalanceTxtObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/iOS/txt_cons_ledger_bal', ['cons_ledger_bal': expectedTxtConsolidatedLedgerBalance])
			ledgerAmountObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/iOS/txt_cons_ledger_bal_amount', ['cons_ledger_bal': expectedTxtConsolidatedLedgerBalance])
		}

		Mobile.waitForElementPresent(ledgerAmountObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actualTxtLedgerAmount = Mobile.getText(ledgerBalanceTxtObj, GlobalVariable.DEFAULT_TIMEOUT)
		Mobile.verifyMatch(actualTxtLedgerAmount, expectedTxtConsolidatedLedgerBalance, false, FailureHandling.CONTINUE_ON_FAILURE)

		String ledgerAmount = Mobile.getText(ledgerAmountObj, GlobalVariable.DEFAULT_TIMEOUT)
		String actualConsolidatedLedgerAmount = ledgerAmount.replace(",", "")

		BigDecimal expectedAmount = amount_validation_as_per_account(data, column)
		DecimalFormat df = new DecimalFormat("#,##0.00")
		String expectedConsolidatedLedgerAmount = df.format(expectedAmount)

		String expectedWithCurrency = GlobalVariable.CURRENCY + " " + expectedConsolidatedLedgerAmount

		Mobile.takeScreenshot()

		Mobile.verifyMatch(ledgerAmount, expectedWithCurrency, false, FailureHandling.OPTIONAL)
	}

	/* Verify consolidated available balance in Deposit CA page */
	def static verify_consolidated_available_balance_in_deposit_ca_page(List data, String column, String expectedTxtConsolidatedAvailableBalance) {
		TestObject ledgerBalanceTxtObj, ledgerAmountObj

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			ledgerBalanceTxtObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/Android/txt_cons_available_bal', ['cons_available_bal': expectedTxtConsolidatedAvailableBalance])
			ledgerAmountObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/Android/txt_cons_available_bal_amount', ['cons_available_bal': expectedTxtConsolidatedAvailableBalance])
		} else {
			ledgerBalanceTxtObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/iOS/txt_cons_available_bal', ['cons_available_bal': expectedTxtConsolidatedAvailableBalance])
			ledgerAmountObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/iOS/txt_cons_available_bal_amount', ['cons_available_bal': expectedTxtConsolidatedAvailableBalance])
		}

		Mobile.waitForElementPresent(ledgerAmountObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actualTxtLedgerAmount = Mobile.getText(ledgerBalanceTxtObj, GlobalVariable.DEFAULT_TIMEOUT)
		Mobile.verifyMatch(actualTxtLedgerAmount, expectedTxtConsolidatedAvailableBalance, false, FailureHandling.CONTINUE_ON_FAILURE)

		String ledgerAmount = Mobile.getText(ledgerAmountObj, GlobalVariable.DEFAULT_TIMEOUT)
		String actualConsolidatedLedgerAmount = ledgerAmount.replace(",", "")

		BigDecimal expectedAmount = amount_validation_as_per_account(data, column)
		DecimalFormat df = new DecimalFormat("#,##0.00")
		String expectedConsolidatedLedgerAmount = df.format(expectedAmount)

		String expectedWithCurrency = GlobalVariable.CURRENCY + " " + expectedConsolidatedLedgerAmount

		Mobile.takeScreenshot()

		Mobile.verifyMatch(ledgerAmount, expectedWithCurrency, false, FailureHandling.OPTIONAL)
	}

	/* Click on Toggle button */
	def static click_toggle_btn(String yesterday_details) {
		String partialText = yesterday_details.substring(0, "Show Yesterday".length())

		TestObject toggleBtn
		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			toggleBtn = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/Android/icon_toggle',['yesterday_details': partialText])
		} else {
			//			toggleBtn = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/iOS/icon_toggle',['yesterday_details': partialText])
			toggleBtn = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/iOS/icon_toggle')
		}

		Mobile.waitForElementPresent(toggleBtn, GlobalVariable.DEFAULT_TIMEOUT)

		Mobile.tap(toggleBtn, 0)
	}

	//Updated
	/* Verify toggle reminder message after toggle button click */
	def static verify_toggle_reminder_message(String expectedReminderMessage) {
		TestObject to = new TestObject()
		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			to.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[contains(@name,'${expectedReminderMessage}')]")
		} else {
			to.addProperty("xpath", ConditionType.EQUALS, "//XCUIElementTypeStaticText[contains(@name,'${expectedReminderMessage}')]")
		}
		Mobile.verifyElementExist(to, 3)

		String actualReminderMessage = Mobile.getText(to, 0)
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy")
		String expectedDate = LocalDate.now().minusDays(1).format(formatter)
		String expectedReminderMessageWithDate = expectedReminderMessage + " " + expectedDate

		Mobile.takeScreenshot()
		Mobile.verifyMatch(actualReminderMessage, expectedReminderMessageWithDate, false, FailureHandling.CONTINUE_ON_FAILURE)
	}

	/* Verify company dropdown is present */
	def static verify_company_dd_present(String company) {
		if (company.endsWith(':')) {
			company = company.substring(0, company.length() - 1)
		}

		String containerXPath

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			containerXPath = "//android.widget.TextView[@text='${company}']/following-sibling::android.view.ViewGroup[1]"
			containerXPath = containerXPath.replace('${company}', company)
		} else if (GlobalVariable.PLATFORM_NAME == 'iOS') {
			containerXPath = "//XCUIElementTypeStaticText[@name='${company}']/following-sibling::XCUIElementTypeOther[1]"
			containerXPath = containerXPath.replace('${company}', company)
		}

		TestObject container = new TestObject('btnContainer')
		container.addProperty('xpath', ConditionType.EQUALS, containerXPath)
		Mobile.waitForElementPresent(container, GlobalVariable.DEFAULT_TIMEOUT)

		Mobile.takeScreenshot()
		Mobile.verifyElementExist(container, 2)
	}

	/* Verify default value of company dropdown */
	def static verify_default_value_company_dd(String company, String allCompanies) {
		TestObject companyDropdown
		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			companyDropdown = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/Android/btn_list_of_company',['company': company])
		} else {
			companyDropdown = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/iOS/btn_list_of_company',['company': company])
		}

		String actualDefaultValue = Mobile.getText(companyDropdown, 0)
		String expectedDefaultValue = "${company}\n${allCompanies}"
		Mobile.takeScreenshot()
		Mobile.verifyMatch(actualDefaultValue, expectedDefaultValue, false, FailureHandling.CONTINUE_ON_FAILURE)
	}

	/* Select company from dropdown */
	def static select_company_name_from_dd(List allCompanies) {
		List companyNames = get_company_name(allCompanies)
		for (String companyName : companyNames) {
			click_company_dd()
			TestObject companyItem = new TestObject().addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='${companyName}']")
			Mobile.tap(companyItem, GlobalVariable.DEFAULT_TIMEOUT)
		}
	}

	/* Select company from dropdown using provided value */
	def static select_company_name_from_dropdown(String selectionValue) {
		company_dd_selection(selectionValue)
	}

	def static company_dd_selection(String selectionValue) {
		TestObject selectionItem = new TestObject()

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			selectionItem.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='${selectionValue}']")
		} else {
			selectionItem.addProperty("xpath", ConditionType.EQUALS, "//XCUIElementTypeOther[@name='${selectionValue}']")
		}
		Mobile.tap(selectionItem, GlobalVariable.DEFAULT_TIMEOUT)
	}

	/* Verify navigation after switching company */
	def static verify_page_navigation_after_company_switch(String expectedTitleObjectId) {
		TestObject titleObject
		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			titleObject = findTestObject("Object Repository/cfo_mobile/Account_Management/DepositPage/Android/${expectedTitleObjectId}")
		} else {
			titleObject = findTestObject("Object Repository/cfo_mobile/Account_Management/DepositPage/iOS/${expectedTitleObjectId}")
		}

		boolean isPresent = Mobile.waitForElementPresent(titleObject, GlobalVariable.DEFAULT_TIMEOUT)
		Mobile.takeScreenshot()
		assert isPresent : "Expected page not displayed after company switch"
	}


	/* Click on a specific account by its name */
	def static click_account(String accountSelection) {
		TestObject accountObj = new TestObject()
		accountObj.addProperty("xpath", ConditionType.EQUALS, "//android.widget.Button[@text='${accountSelection}']")

		Mobile.scrollToText(accountSelection) // scroll to the account if not visible
		Mobile.tap(accountObj, GlobalVariable.DEFAULT_TIMEOUT)
	}

	/* Verify the selected sub-account is in bold */
	def static verify_sub_account_in_bold(List data, String subAccountSelection) {
		String fullAccountName = subAccountSelection + "s"
		TestObject boldTextElement = new TestObject()
		boldTextElement.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='${fullAccountName}']")

		String fontWeight = Mobile.getAttribute(boldTextElement, 'fontWeight', 10)
		Mobile.takeScreenshot()

		assert fontWeight == 'bold' || fontWeight == '700' :
		"❌ Expected bold text, but found font-weight: ${fontWeight}"
	}

	/* Verify consolidated number of accounts in Unit Trust page */
	def static verify_no_of_accounts_in_unit_trust_page(List data, String txAccounts, String expectedTxtNoOfAccounts) {
		TestObject txtNoOfAccountsObj, txtNoOfAccountsValueObj, ledgerBalPresentObj

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			txtNoOfAccountsObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/Android/txt_no_of_accounts')
			txtNoOfAccountsValueObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/Android/txt_no_of_accounts_value')
			ledgerBalPresentObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/Android/element_ledger_bal_present')
		} else {
			txtNoOfAccountsObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/iOS/txt_no_of_accounts')
			txtNoOfAccountsValueObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/iOS/txt_no_of_accounts_value')
			ledgerBalPresentObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/iOS/element_ledger_bal_present')
		}

		String actualTxtNoOfAccounts = Mobile.getText(txtNoOfAccountsObj, GlobalVariable.DEFAULT_TIMEOUT)
		Mobile.verifyMatch(actualTxtNoOfAccounts, expectedTxtNoOfAccounts, false, FailureHandling.CONTINUE_ON_FAILURE)

		String actualNoOfAccounts = Mobile.getText(txtNoOfAccountsValueObj, GlobalVariable.DEFAULT_TIMEOUT)
		String number = total_no_of_account_per_account(data).toString()
		String expectedNoOfAccounts = "${number}\n${txAccounts}"
		Mobile.takeScreenshot()
		Mobile.verifyMatch(actualNoOfAccounts, expectedNoOfAccounts, false, FailureHandling.CONTINUE_ON_FAILURE)

		int numberInt = number.toInteger()
		if (numberInt <= 20) {
			Mobile.verifyElementExist(ledgerBalPresentObj, 2)
		} else {
			Mobile.verifyElementNotExist(ledgerBalPresentObj, 2)
		}
	}

	def static verify_no_of_accounts_in_unit_trust_page1(List data, String txAccounts, String expectedTxtNoOfAccounts) {
		TestObject txtNoOfAccountsObj = findTestObject('Object Repository/deposit_ca/txt_no_of_accounts')
		String actualTxtNoOfAccounts = Mobile.getText(txtNoOfAccountsObj, GlobalVariable.DEFAULT_TIMEOUT)
		Mobile.verifyMatch(actualTxtNoOfAccounts, expectedTxtNoOfAccounts, false)

		TestObject noOfAccountsValueObj = findTestObject('Object Repository/deposit_ca/txt_no_of_accounts_value')
		String actualNoOfAccounts = Mobile.getText(noOfAccountsValueObj, GlobalVariable.DEFAULT_TIMEOUT)

		String expectedNo = total_no_of_account_per_account(data).toString()
		String expectedFormatted = "${expectedNo}\n${txAccounts}"

		Mobile.takeScreenshot()
		Mobile.verifyMatch(actualNoOfAccounts, expectedFormatted, false)
	}
	static int total_no_of_account_per_account(List enterprise_data) {
		return enterprise_data.size()
	}

	/* Verify consolidated ledger balance in Deposit CA page */
	def static verify_no_of_funds_in_deposit_fd_page(List data, String column, String expectedTxtConsolidatedLedgerBalance) {
		TestObject ledgerBalanceTxtObj, ledgerAmountObj

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			ledgerBalanceTxtObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/Android/txt_cons_ledger_bal', ['cons_ledger_bal': expectedTxtConsolidatedLedgerBalance])
			ledgerAmountObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/Android/txt_cons_ledger_bal_amount', ['cons_ledger_bal': expectedTxtConsolidatedLedgerBalance])
		} else {
			ledgerBalanceTxtObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/iOS/txt_cons_ledger_bal', ['cons_ledger_bal': expectedTxtConsolidatedLedgerBalance])
			ledgerAmountObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/iOS/txt_cons_ledger_bal_amount', ['cons_ledger_bal': expectedTxtConsolidatedLedgerBalance])
		}

		String actualTxtLedgerAmount = Mobile.getText(ledgerBalanceTxtObj, GlobalVariable.DEFAULT_TIMEOUT)
		Mobile.verifyMatch(actualTxtLedgerAmount, expectedTxtConsolidatedLedgerBalance, false, FailureHandling.CONTINUE_ON_FAILURE)

		String ledgerAmount = Mobile.getText(ledgerAmountObj, GlobalVariable.DEFAULT_TIMEOUT)
		String actualConsolidatedLedgerAmount = ledgerAmount.replace(",", "")
		String expectedConsolidatedLedgerAmount = amount_validation_as_per_account(data, column).toString()
		String expectedWithCurrency = "${GlobalVariable.CURRENCY}\n${expectedConsolidatedLedgerAmount}"
		Mobile.takeScreenshot()
		Mobile.verifyMatch(actualConsolidatedLedgerAmount, expectedWithCurrency, false, FailureHandling.CONTINUE_ON_FAILURE)
	}

	/* Verify total estimated market value in Unit Trust page */
	def static verify_total_estimated_market_value_in_unit_trust_page(List data, String column, String expectedTxtConsolidatedLedgerBalance) {
		TestObject ledgerBalanceTxtObj, ledgerAmountObj

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			ledgerBalanceTxtObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/Android/txt_cons_ledger_bal', ['cons_ledger_bal': expectedTxtConsolidatedLedgerBalance])
			ledgerAmountObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/Android/txt_cons_ledger_bal_amount', ['cons_ledger_bal': expectedTxtConsolidatedLedgerBalance])
		} else {
			ledgerBalanceTxtObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/iOS/txt_cons_ledger_bal', ['cons_ledger_bal': expectedTxtConsolidatedLedgerBalance])
			ledgerAmountObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/iOS/txt_cons_ledger_bal_amount', ['cons_ledger_bal': expectedTxtConsolidatedLedgerBalance])
		}

		Mobile.waitForElementPresent(ledgerAmountObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actualTxtLedgerAmount = Mobile.getText(ledgerBalanceTxtObj, GlobalVariable.DEFAULT_TIMEOUT)
		Mobile.verifyMatch(actualTxtLedgerAmount, expectedTxtConsolidatedLedgerBalance, false, FailureHandling.CONTINUE_ON_FAILURE)

		String ledgerAmount = Mobile.getText(ledgerAmountObj, GlobalVariable.DEFAULT_TIMEOUT)
		String actualConsolidatedLedgerAmount = ledgerAmount.replace(",", "")

		BigDecimal expectedAmount = amount_validation_as_per_account(data, column)
		DecimalFormat df = new DecimalFormat("#,##0.00")
		String expectedConsolidatedLedgerAmount = df.format(expectedAmount)

		String expectedWithCurrency = GlobalVariable.CURRENCY + " " + expectedConsolidatedLedgerAmount

		Mobile.takeScreenshot()

		Mobile.verifyMatch(ledgerAmount, expectedWithCurrency, false, FailureHandling.CONTINUE_ON_FAILURE)
	}


	def static verify_total_estimated_market_value_in_unit_trust_page3(List data, String column, String expectedTxtConsolidatedLedgerBalance) {
		TestObject ledgerBalanceTxtObj, ledgerAmountObj

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			ledgerBalanceTxtObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/Android/txt_cons_ledger_bal', ['cons_ledger_bal': expectedTxtConsolidatedLedgerBalance])
			ledgerAmountObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/Android/txt_cons_ledger_bal_amount', ['cons_ledger_bal': expectedTxtConsolidatedLedgerBalance])
		} else {
			ledgerBalanceTxtObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/iOS/txt_cons_ledger_bal', ['cons_ledger_bal': expectedTxtConsolidatedLedgerBalance])
			ledgerAmountObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/iOS/txt_cons_ledger_bal_amount', ['cons_ledger_bal': expectedTxtConsolidatedLedgerBalance])
		}

		String actualTxtLedgerAmount = Mobile.getText(ledgerBalanceTxtObj, GlobalVariable.DEFAULT_TIMEOUT)
		Mobile.verifyMatch(actualTxtLedgerAmount, expectedTxtConsolidatedLedgerBalance, false, FailureHandling.CONTINUE_ON_FAILURE)

		String ledgerAmount = Mobile.getText(ledgerAmountObj, GlobalVariable.DEFAULT_TIMEOUT)
		String actualConsolidatedLedgerAmount = ledgerAmount.replace(",", "")
		String expectedConsolidatedLedgerAmount = amount_validation_as_per_account(data, column).toString()
		//		String expectedWithCurrency = "${GlobalVariable.CURRENCY}\n${expectedConsolidatedLedgerAmount}"
		String expectedWithCurrency = GlobalVariable.CURRENCY + " " + expectedConsolidatedLedgerAmount

		Mobile.takeScreenshot()
		Mobile.verifyMatch(actualConsolidatedLedgerAmount, expectedWithCurrency, false, FailureHandling.CONTINUE_ON_FAILURE)
	}
	def static verify_total_estimated_market_value_in_unit_trust_page1(List data, String txAccounts, String expectedTxtNoOfAccounts) {
		TestObject txtNoOfAccountsObj, txtNoOfAccountsValueObj, ledgerBalPresentObj

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			txtNoOfAccountsObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/Android/txt_no_of_accounts')
			txtNoOfAccountsValueObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/Android/txt_no_of_accounts_value')
			ledgerBalPresentObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/Android/element_ledger_bal_present')
		} else {
			txtNoOfAccountsObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/iOS/txt_no_of_accounts')
			txtNoOfAccountsValueObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/iOS/txt_no_of_accounts_value')
			ledgerBalPresentObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/iOS/element_ledger_bal_present')
		}

		String actualTxtNoOfAccounts = Mobile.getText(txtNoOfAccountsObj, GlobalVariable.DEFAULT_TIMEOUT)
		Mobile.verifyMatch(actualTxtNoOfAccounts, expectedTxtNoOfAccounts, false, FailureHandling.CONTINUE_ON_FAILURE)

		String actualNoOfAccounts = Mobile.getText(txtNoOfAccountsValueObj, GlobalVariable.DEFAULT_TIMEOUT)
		String number = total_no_of_account_per_account(data).toString()
		String expectedNoOfAccounts = "${number}\n${txAccounts}"
		Mobile.takeScreenshot()
		Mobile.verifyMatch(actualNoOfAccounts, expectedNoOfAccounts, false, FailureHandling.CONTINUE_ON_FAILURE)

		int numberInt = number.toInteger()
		if (numberInt <= 20) {
			Mobile.verifyElementExist(ledgerBalPresentObj, 2)
		} else {
			Mobile.verifyElementNotExist(ledgerBalPresentObj, 2)
		}
	}
	def static verify_total_estimated_market_value_in_unit_trust_page2(List data, String column, String expectedTxtConsolidatedAvailableBalance) {
		TestObject availableBalanceTxtObj, availableAmountObj

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			availableBalanceTxtObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/Android/txt_cons_available_bal', ['cons_available_bal': expectedTxtConsolidatedAvailableBalance])
			availableAmountObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/Android/txt_cons_available_bal_amount', ['cons_available_bal': expectedTxtConsolidatedAvailableBalance])
		} else {
			availableBalanceTxtObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/iOS/txt_cons_available_bal', ['cons_available_bal': expectedTxtConsolidatedAvailableBalance])
			availableAmountObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/iOS/txt_cons_available_bal_amount', ['cons_available_bal': expectedTxtConsolidatedAvailableBalance])
		}

		String actualTxtAvailableAmount = Mobile.getText(availableBalanceTxtObj, GlobalVariable.DEFAULT_TIMEOUT)
		Mobile.verifyMatch(actualTxtAvailableAmount, expectedTxtConsolidatedAvailableBalance, false, FailureHandling.CONTINUE_ON_FAILURE)

		String availableAmount = Mobile.getText(availableAmountObj, GlobalVariable.DEFAULT_TIMEOUT)
		String actualConsolidatedAvailableAmount = availableAmount.replace(",", "")
		String expectedConsolidatedAvailableAmount = amount_validation_as_per_account(data, column).toString()
		String expectedWithCurrency = "${GlobalVariable.CURRENCY}\n${expectedConsolidatedAvailableAmount}"
		Mobile.takeScreenshot()
		Mobile.verifyMatch(actualConsolidatedAvailableAmount, expectedWithCurrency, false, FailureHandling.CONTINUE_ON_FAILURE)
	}

	/*
	 * Verify open tagging dropdown values
	 */
	def static verify_company_open_tagging_dd_list1(List<Map<String, String>> enterpriseData, String column, String allCompanies) {
		Set<String> expectedDropdownSet = company_name_dd(enterpriseData, column)
		expectedDropdownSet.add(allCompanies)
		List<String> expectedSorted = expectedDropdownSet.sort()

		// Log all expected companies
		KeywordUtil.logInfo("Expected company list: " + expectedSorted.join(", "))

		String platform = GlobalVariable.PLATFORM_NAME

		expectedSorted.eachWithIndex { expectedCompany, index ->
			TestObject itemObj = new TestObject("CompanyDropdownItem-${index}")

			if (platform == 'Android') {
				String xpath = "//android.widget.TextView[@text='${expectedCompany}']"
				itemObj.addProperty("xpath", ConditionType.EQUALS, xpath)
			} else {
				String xpath = "//XCUIElementTypeStaticText[@name='${expectedCompany}']"
				itemObj.addProperty("xpath", ConditionType.EQUALS, xpath)
			}

			Mobile.waitForElementPresent(itemObj, GlobalVariable.DEFAULT_TIMEOUT)
			String actualCompany = Mobile.getText(itemObj, GlobalVariable.DEFAULT_TIMEOUT).trim()

			// Log the actual company text read from UI
			KeywordUtil.logInfo("Read company from UI at index ${index}: '${actualCompany}'")

			KeywordUtil.logInfo("Company index ${index}: Actual = '${actualCompany}', Expected = '${expectedCompany}'")
			Mobile.takeScreenshot()
			Mobile.verifyMatch(actualCompany, expectedCompany, false, FailureHandling.CONTINUE_ON_FAILURE)
		}
	}


	/*
	 * Extract list of unique company names from data list.
	 */
	def static get_company_name1(List<Map<String, String>> allCompanies) {
		return company_data_list1(allCompanies).keySet().toList()
	}

	/*
	 * Map company names to lists of company maps.
	 */
	static Map<String, List<Map<String, String>>> company_data_list1(List<Map<String, String>> allCompanies) {
		Map<String, List<Map<String, String>>> result = [:]
		allCompanies.each { companyMap ->
			String name = companyMap.get("company_name")?.trim()
			if (name) {
				result.computeIfAbsent(name) { [] }.add(companyMap)
			}
		}
		return result
	}



	/*
	 * Tap each company option in dropdown by visible name.
	 */
	def static select_company_name_from_dd1(List<Map<String, String>> allCompanies) {
		get_company_name1(allCompanies).each { companyName ->
			click_company_dd('Object Repository/path/to/your/company_dropdown')
			TestObject choice = new TestObject("SelectCompany-${companyName}")
			String xpath = GlobalVariable.PLATFORM_NAME == 'Android'
					? "//android.widget.TextView[@text='${companyName}']"
					: "//XCUIElementTypeStaticText[@name='${companyName}']"
			choice.addProperty("xpath", ConditionType.EQUALS, xpath)
			Mobile.waitForElementPresent(choice, GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(choice, GlobalVariable.DEFAULT_TIMEOUT)
		}
	}

	/* Tap a specific company by name in the dropdown. */
	def static select_company_name_from_dropdown1(String selectionValue) {
		TestObject selectionObj = new TestObject("SelectCompany-${selectionValue}")

		String xpath = GlobalVariable.PLATFORM_NAME == 'Android'
				? "//android.widget.TextView[@text='${selectionValue}']"
				: "//XCUIElementTypeStaticText[@name='${selectionValue}']"
		selectionObj.addProperty("xpath", ConditionType.EQUALS, xpath)

		Mobile.waitForElementPresent(selectionObj, GlobalVariable.DEFAULT_TIMEOUT)
		Mobile.tap(selectionObj, GlobalVariable.DEFAULT_TIMEOUT)
	}

	/* Verify open tagging dropdown values */
	def static verify_company_open_tagging_dd_list(List<Map<String, String>> enterpriseData, String column, String allCompanies) {
		Set<String> expectedDropdownSet = company_name_dd(enterpriseData, column)
		expectedDropdownSet.add(allCompanies)
		List<String> expectedSorted = expectedDropdownSet.sort()

		String platform = GlobalVariable.PLATFORM_NAME

		expectedSorted.eachWithIndex { expectedCompany, index ->
			TestObject itemObj = new TestObject("CompanyDropdownItem-${index}")

			if (platform == 'Android') {
				String xpath = "//android.widget.TextView[@text='${expectedCompany}']"
				itemObj.addProperty("xpath", ConditionType.EQUALS, xpath)
			} else {
				String xpath = "//XCUIElementTypeOther[@name='${expectedCompany}']"
				itemObj.addProperty("xpath", ConditionType.EQUALS, xpath)
			}

			Mobile.waitForElementPresent(itemObj, GlobalVariable.DEFAULT_TIMEOUT)
			String actualCompany = Mobile.getText(itemObj, GlobalVariable.DEFAULT_TIMEOUT).trim()
			KeywordUtil.logInfo("Company index ${index}: Actual = '${actualCompany}', Expected = '${expectedCompany}'")
			Mobile.takeScreenshot()
			Mobile.verifyMatch(actualCompany, expectedCompany, false, FailureHandling.CONTINUE_ON_FAILURE)
		}
	}

	def static company_name_dd(List<Map<String, String>> enterprise_data, String column) {
		Set<String> companies = new HashSet<>()
		for (Map<String, String> map : enterprise_data) {
			String company = map[column]?.trim()
			if (company) {
				companies.add(company)
			}
		}
		return companies
	}

	/* Get company names from data */
	def static get_company_name(List<Map<String, String>> allCompanies) {
		return company_data_list(allCompanies).keySet().toList()
	}

	static Map<String, List<Map<String, String>>> company_data_list(List<Map<String, String>> allCompanies) {
		Map<String, List<Map<String, String>>> result = [:]
		allCompanies.each { companyMap ->
			String name = companyMap.get("company_name")?.trim()
			if (name) {
				result.computeIfAbsent(name) { [] }.add(companyMap)
			}
		}
		return result
	}

	/* Click company dropdown */
	def static click_company_dd(String company) {
		if (company.endsWith(':')) {
			company = company.substring(0, company.length() - 1)
		}

		String containerXPath

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			containerXPath = "//android.widget.TextView[@text='${company}']/following-sibling::android.view.ViewGroup[1]"
			containerXPath = containerXPath.replace('${company}', company)
		} else if (GlobalVariable.PLATFORM_NAME == 'iOS') {
			containerXPath = "//XCUIElementTypeStaticText[@name='${company}']/following-sibling::XCUIElementTypeOther[1]"
			containerXPath = containerXPath.replace('${company}', company)
		}

		TestObject container = new TestObject('btnContainer')
		container.addProperty('xpath', ConditionType.EQUALS, containerXPath)
		Mobile.waitForElementPresent(container, GlobalVariable.DEFAULT_TIMEOUT)

		Mobile.tap(container, 0)
		KeywordUtil.logInfo("Clicked company dropdown toggle")
		Mobile.takeScreenshot()
	}

	def static verify_child_companies_list(String parentCompany, String expectedChildCompaniesText) {
		// Step 1: Use platform-specific Test Object
		TestObject childListObj

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			childListObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/Android/list_child_company')
		} else {
			childListObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/iOS/list_child_company')
		}

		// Step 2: Extract the XPath from Test Object
		String childListXPath = childListObj.findPropertyValue('xpath')

		KeywordUtil.logInfo("Using child company list XPath: ${childListXPath}")

		// Step 3: Wait for visibility to stabilize
		Mobile.delay(2)

		// Step 4: Find elements using Appium driver
		List<WebElement> actualChildElems = MobileDriverFactory.getDriver().findElements(By.xpath(childListXPath))

		// Step 5: Extract visible text
		List<String> actualNames = actualChildElems.collect { it.getText().trim() }

		// Step 6: Split expected string and add parent
		List<String> expectedNames = expectedChildCompaniesText?.split(";")?.collect { it.trim() } ?: []
		expectedNames.add(parentCompany)

		// Step 7: Log details
		KeywordUtil.logInfo("Actual child companies: ${actualNames.sort().join(";")}")
		KeywordUtil.logInfo("Expected child companies: ${expectedNames.sort().join(";")}")
		Mobile.takeScreenshot()

		// Step 8: Compare sorted strings
		String actualStr = actualNames.sort().join(";")
		String expectedStr = expectedNames.sort().join(";")

		Mobile.verifyMatch(actualStr, expectedStr, false, FailureHandling.CONTINUE_ON_FAILURE)
	}


	def static verify_company_dropdown_and_children(
			List<Map<String, String>> enterpriseData,
			String companyColumn,
			String allCompaniesText,
			Map<String, String> expectedChildCompaniesMap,
			String companyLabel
	) {
		KeywordUtil.logInfo("=== Starting company dropdown and child company verification ===")

		// Step 0: Click dropdown initially to load all options
		click_company_dd(companyLabel)
		Mobile.takeScreenshot()

		// Step 1 & 2: Verify all companies present in dropdown
		verify_company_open_tagging_dd_list(enterpriseData, companyColumn, allCompaniesText)

		// Step 3: Get unique company names
		List<String> companyNames = get_company_name(enterpriseData)
		KeywordUtil.logInfo("Companies to verify: " + companyNames)
		click_back_button()

		// Step 4: Loop through and verify each
		companyNames.each { companyName ->
			KeywordUtil.logInfo("---- Processing company: ${companyName} ----")

			click_company_dd(companyLabel)
			Mobile.delay(1)
			Mobile.takeScreenshot()

			select_company_name_from_dropdown(companyName)
			KeywordUtil.logInfo("Selected company: ${companyName}")
			Mobile.takeScreenshot()
			Mobile.delay(2)

			String expectedChildCompaniesText = expectedChildCompaniesMap.get(companyName) ?: ""
			KeywordUtil.logInfo("Expected child companies for ${companyName}: ${expectedChildCompaniesText}")

			//----		verify_child_companies_list(companyName, expectedChildCompaniesText)

			//			KeywordUtil.logInfo("Verified child companies for ${companyName}")
		}

		KeywordUtil.logInfo("=== Completed company dropdown and child company verification ===")
	}

	def static click_back_button() {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/Android/btn_back')
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/iOS/btn_back')
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		Mobile.tap(testObj, 0)
	}



	static BigDecimal amount_validation_as_per_account(List enterprise_data, String column) {
		DecimalFormat df = new DecimalFormat("#,##0.00")

		println("=== Sub-account amount exact match debug ===")

		if (enterprise_data == null || enterprise_data.isEmpty()) {
			println("No data provided")
			return BigDecimal.ZERO
		}

		Map<String, String> map = enterprise_data[0]

		String rawValue = map[column]?.trim()

		if (!rawValue || rawValue == "-") {
			rawValue = "0.00"
		} else {
			rawValue = rawValue.replace(",", "")
		}

		BigDecimal value = new BigDecimal(rawValue)
		println("Value to verify (formatted): ${df.format(value)}")

		println("=== End exact match debug ===")

		return value
	}
}
