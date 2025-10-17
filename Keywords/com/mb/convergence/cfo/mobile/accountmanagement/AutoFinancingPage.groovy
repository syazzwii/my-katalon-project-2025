package com.mb.convergence.cfo.mobile.accountmanagement

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import java.text.DecimalFormat
import java.time.LocalDate
import java.time.format.DateTimeFormatter

import java.util.Map.Entry

import org.junit.runner.notification.Failure
import org.openqa.selenium.By

import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile

import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory
import com.mb.convergence.util.DataUtils

import io.appium.java_client.AppiumDriver

import com.kms.katalon.core.mobile.keyword.internal.MobileAbstractKeyword
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.mb.convergence.cfo.mobile.SwipeUtil
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords

import internal.GlobalVariable
import java.util.List;
import org.openqa.selenium.WebElement;

public class AutoFinancingPage {


	/*
	 * Verify header of the page
	 */
	def static verify_header_of_auto_loans_financing(String expectedHeader) {
		TestObject testObj
		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Android/Account_Management/AutoFinancePage/Android/txt_header_of_auto_financing_page1', ['auto_loan_financing': expectedHeader])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/iOS/txt_header_of_deposit_page', ['Auto_Loans/Financing': expectedHeader])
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
	 * Verify default toggle button is Off or not
	 */

	def static verify_toggle_btn_is_off(String yesterday_details) {
		String partialText = yesterday_details.substring(0, "Show Yesterday".length())

		TestObject toggleBtn
		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			toggleBtn = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/Android/icon_toggle',['yesterday_details': partialText])
		} else {
			toggleBtn = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/iOS/icon_toggle',['yesterday_details': partialText])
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
	def static verify_list_of_company_button_default(String company, String expTxt) {
		if (company.endsWith(':')) {
			company = company.substring(0, company.length() - 1)
		}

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

	/* Click on Toggle button */
	def static click_toggle_btn(String yesterday_details) {
		String partialText = yesterday_details.substring(0, "Show Yesterday".length())

		TestObject toggleBtn
		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			toggleBtn = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/Android/icon_toggle',['yesterday_details': partialText])
		} else {
			toggleBtn = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/iOS/icon_toggle',['yesterday_details': partialText])
		}

		Mobile.waitForElementPresent(toggleBtn, GlobalVariable.DEFAULT_TIMEOUT)

		Mobile.tap(toggleBtn, 0)
	}

	/* Verify toggle reminder message after toggle button click */
	def static verify_toggle_reminder_message(String expectedReminderMessage) {
		TestObject toggleReminder, reminderTxtObj
		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			toggleReminder = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/Android/toggle_reminder')
			reminderTxtObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/Android/toggle_reminder')
		} else {
			toggleReminder = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/iOS/toggle_reminder')
			reminderTxtObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/iOS/toggle_reminder')
		}

		Mobile.verifyElementExist(toggleReminder, 3)

		String actualReminderMessage = Mobile.getText(reminderTxtObj, 0)
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy")
		String expectedDate = LocalDate.now().minusDays(1).format(formatter)
		//				String expectedReminderMessageWithDate = expectedReminderMessage + " " + expectedDate + "."
		String expectedReminderMessageWithDate = expectedReminderMessage + " " + expectedDate + ""

		Mobile.takeScreenshot()
		Mobile.verifyMatch(actualReminderMessage, expectedReminderMessageWithDate, false, FailureHandling.CONTINUE_ON_FAILURE)
	}

	/* Verify consolidated ledger balance in Auto financing HP page */
	def static verify_consolidated_financial_balance_in_auto_financing_page(List data, String column, String expectedTxtConsolidatedFinanceAmount) {
		TestObject ledgerBalanceTxtObj, ledgerAmountObj

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			ledgerBalanceTxtObj = findTestObject('Object Repository/cfo_mobile/Account_Management/AutoFinancePage/Android/txt_cons_financed_bal', ['cons_financed_amt': expectedTxtConsolidatedFinanceAmount])
			ledgerAmountObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/Android/txt_cons_ledger_bal_amount', ['cons_financed_amt': expectedTxtConsolidatedFinanceAmount])
		} else {
			ledgerBalanceTxtObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/iOS/txt_cons_ledger_bal', ['cons_ledger_bal': expectedTxtConsolidatedFinanceAmount])
			ledgerAmountObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/iOS/txt_cons_ledger_bal_amount', ['cons_ledger_bal': expectedTxtConsolidatedFinanceAmount])
		}

		Mobile.waitForElementPresent(ledgerAmountObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actualTxtLedgerAmount = Mobile.getText(ledgerBalanceTxtObj, GlobalVariable.DEFAULT_TIMEOUT)
		Mobile.verifyMatch(actualTxtLedgerAmount, expectedTxtConsolidatedFinanceAmount, false, FailureHandling.CONTINUE_ON_FAILURE)

		String ledgerAmount = Mobile.getText(ledgerAmountObj, GlobalVariable.DEFAULT_TIMEOUT)
		String actualConsolidatedLedgerAmount = ledgerAmount.replace(",", "")

		BigDecimal expectedAmount = amount_validation_as_per_account(data, column)
		DecimalFormat df = new DecimalFormat("#,##0.00")
		String expectedConsolidatedoutstandingAmount = df.format(expectedAmount)

		String expectedWithCurrency = GlobalVariable.CURRENCY + " " + expectedConsolidatedoutstandingAmount

		Mobile.takeScreenshot()

		Mobile.verifyMatch(ledgerAmount, expectedWithCurrency, false, FailureHandling.OPTIONAL)
	}


	/*
	 * click company to expand it and verify the accounts details
	 */
	def static expand_company(String companyName) {
		TestObject actual_no_of_account_per_company_list = new TestObject()
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			actual_no_of_account_per_company_list.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='"+companyName+"']/following-sibling::android.widget.TextView[1]")
		} else {
		}
		Mobile.tap(actual_no_of_account_per_company_list, 2)
	}

	def static verify_the_accountname(String accountname) {
		TestObject account_names = new TestObject()

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			account_names.addProperty("xpath",ConditionType.EQUALS, "//android.widget.TextView[@text='"+accountname+"']")
		} else {
		}

		Mobile.waitForElementPresent(account_names, 10)
		Mobile.verifyElementExist(account_names, 10)
	}

	def static verify_the_account_currency(String currency) {
		TestObject account_currency = new TestObject()
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			account_currency.addProperty("xpath",ConditionType.EQUALS,"//android.widget.TextView[contains(@text,'"+currency+"')]")
		} else {
		}

		Mobile.waitForElementPresent(account_currency, 5)
		Mobile.verifyElementExist(account_currency, 5)
	}




	def static click_close_account_details() {

		TestObject closeButton = new TestObject()
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			closeButton.addProperty("xpath",ConditionType.EQUALS,"//android.widget.TextView[@text='']")
		} else {
		}
		Mobile.verifyElementExist(closeButton, 2)
		Mobile.tap(closeButton, 0)
	}

	/*
	 * Verify display companies list in accounts table in block discounting page
	 */
	def static verify_companies_display(Map companyWiseData) {

		for(Entry entry : companyWiseData) {

			SwipeUtil.swipeUpInViewGroup()

			verify_the_company_name(entry.getKey())

			println entry.getKey()

			println ((List)entry.getValue())

			verify_no_of_accounts_per_company(entry.getKey(), ((List)entry.getValue()).size())
		}
	}








	def static verify_the_company_name(String companyname) {

		TestObject company_name = new TestObject()
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			company_name.addProperty("xpath",ConditionType.EQUALS,"//android.widget.TextView[@text='"+companyname+"']")
		} else {
		}
		Mobile.waitForElementPresent(company_name, 5)
		Mobile.verifyElementExist(company_name, 5)
	}

	/*
	 * Verify no of accounts for each company in Deposit CA page
	 */
	def static verify_no_of_accounts_per_company(String companyName, int no_of_accounts) {
		TestObject actual_no_of_account_per_company_list = new TestObject()
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			actual_no_of_account_per_company_list.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='"+companyName+"']/following-sibling::android.widget.TextView[1]")
		} else {
		}
		String actual_no_of_account_per_company = Mobile.getText(actual_no_of_account_per_company_list, 1)

		println "XXXXXXXXXXXX"
		println actual_no_of_account_per_company
		String expected_no_of_account_per_company
		if(no_of_accounts == 1) {
			expected_no_of_account_per_company = no_of_accounts + " Account"
		}else {
			expected_no_of_account_per_company = no_of_accounts + " Accounts"
		}
		Mobile.verifyMatch(actual_no_of_account_per_company, expected_no_of_account_per_company, false, FailureHandling.CONTINUE_ON_FAILURE)
		KeywordUtil.logInfo(expected_no_of_account_per_company +" for " + companyName + " is verified"  )
	}



	/* Select company from dropdown using provided value */
	def static select_company_name_from_dropdown(String selectionValue) {
		company_dd_selection(selectionValue)
	}

	def static company_dd_selection(String selectionValue) {
		TestObject selectionItem = new TestObject()
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			selectionItem.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='${selectionValue}']")
		} else {
		}

		Mobile.tap(selectionItem, GlobalVariable.DEFAULT_TIMEOUT)
		Mobile.delay(5)
	}

	/* Click company dropdown */
	def static click_company_dd(String company) {

		Mobile.delay(5)

		SwipeUtil.swipeUp()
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
		//		Mobile.waitForElementPresent(container, GlobalVariable.DEFAULT_TIMEOUT)
		Mobile.delay(2)

		Mobile.tap(container, 0)
		KeywordUtil.logInfo("Clicked company dropdown toggle")
		Mobile.takeScreenshot()
	}

	def static verify_company_account_details_open_tagging_company_selection1(Map companyWiseData, String company, String vehicle_reg_no, String master_account_number, String financed_amount, String outstanding_balance, String notation1, String notation2, String notation3, String notation4){
		for(Entry entry : companyWiseData) {

			click_company_dd(company)

			println entry.getKey()


			select_company_name_from_dropdown(entry.getKey())

			for(Map<String,String> accounts_map : ((List)entry.getValue())) {
				verify_the_accountname(accounts_map.get("account_name"))
				verify_the_account_currency(accounts_map.get("currency"))
				verify_the_vehical_reg_no(accounts_map.get(vehicle_reg_no), notation1)
				verify_the_master_account_number(accounts_map.get(master_account_number), notation4)
				verify_the_financed_amount(accounts_map.get(financed_amount), notation2)
				verify_the_outstanding_balance(accounts_map.get(outstanding_balance), notation3)
			}
		}
	}


	def static verify_the_vehical_reg_no(String vehical_reg_no, String notation1) {
		TestObject vehical_reg_no1 = new TestObject()
		String vehicle_reg_no = vehical_reg_no1
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			vehical_reg_no1.addProperty("xpath",ConditionType.EQUALS,"//android.widget.TextView[@text='"+notation1+"']/following-sibling::android.widget.TextView[@text='"+vehical_reg_no+"'][1]")
		} else {
		}
	}


	def static verify_the_master_account_number(String master_account_number, String notation4) {
		TestObject master_account_number1 = new TestObject()
		String verify_the_master_account_number = master_account_number
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			master_account_number1.addProperty("xpath",ConditionType.EQUALS,"//android.widget.TextView[@text='"+notation4+"']/following-sibling::android.widget.TextView[@text='"+master_account_number+"'][1]")
		} else {
		}
	}


	def static verify_the_financed_amount(String financed_amount, String notation2) {
		TestObject financed_amount1 = new TestObject()
		String financed_amount_with_plus = financed_amount
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			financed_amount1.addProperty("xpath",ConditionType.EQUALS,"//android.widget.TextView[@text='"+notation2+"']/following-sibling::android.widget.TextView[@text='"+financed_amount+"'][1]")
		} else {
		}
	}

	def static verify_the_outstanding_balance(String outstanding_balance_amt, String notation3) {
		TestObject outstanding_balance = new TestObject()
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			outstanding_balance.addProperty("xpath",ConditionType.EQUALS,"//android.widget.TextView[@text='"+notation3+"']/following-sibling::android.widget.TextView[@text='"+outstanding_balance_amt+"'][1]")
		} else {
		}

		int maxSwipes = 5
		int swipeCount = 0

		// Swipe up first until element found or max swipes
		while (swipeCount < maxSwipes && !Mobile.waitForElementPresent(outstanding_balance, GlobalVariable.DEFAULT_TIMEOUT, FailureHandling.OPTIONAL)) {
			SwipeUtil.swipeUp()
			swipeCount++
		}

		// If element still not found, swipe down now
		if (!Mobile.waitForElementPresent(outstanding_balance, GlobalVariable.DEFAULT_TIMEOUT, FailureHandling.OPTIONAL)) {
			swipeCount = 0
			while (swipeCount < maxSwipes && !Mobile.waitForElementPresent(outstanding_balance, GlobalVariable.DEFAULT_TIMEOUT, FailureHandling.OPTIONAL)) {
				SwipeUtil.swipeDown()
				swipeCount++
			}
		}


		println notation3
		Mobile.takeScreenshot()
		Mobile.waitForElementPresent(outstanding_balance, 5)
		Mobile.verifyElementExist(outstanding_balance, 2)
	}


	def static verify_view_by_selection(String account) {
		String[] options = ["Account", "Facility"]
		for(String Account : options) {
			//open the dropdwon
			TestObject viewByDropdown = new TestObject("ViewByDropdown")
			viewByDropdown.addProperty("xpath", ConditionType.EQUALS,"//android.widget.TextView[contains(@text='View By'])")

			Mobile.tap(viewByDropdown, 10)

			//select the option
			TestObject option = new TestObject("viewByOption")
			option.addProperty("xpath", ConditionType.EQUALS,"//android.widget.TextView[@text='${Account}']")

			Mobile.waitForElementPresent(option, 10)
			Mobile.tap(option, 10)

			//verify dropdown show correctselection
			TestObject selected = new TestObject("selectedOption")
			selected.addProperty("xpath", ConditionType.EQUALS,"//android.widget.TextView[contains(@text='View By: ${Account}')]")
			Mobile.waitForElementPresent(Account, 10)
			Mobile.verifyElementExist(Account, 10)
		}
	}






	def static boolean isAnyAccountDetailVisible(Map<String, String> accounts_map, String master_account_number_key, String financed_amount_key, String outstanding_balance_key) {
		def driver = MobileDriverFactory.getDriver()
		String pageSource = driver.getPageSource()

		return pageSource.contains(accounts_map.get("account_name")) ||
				pageSource.contains(accounts_map.get("currency")) ||
				pageSource.contains(accounts_map.get(master_account_number_key)) ||
				pageSource.contains(accounts_map.get(financed_amount_key)) ||
				pageSource.contains(accounts_map.get(outstanding_balance_key))
	}


	def static verify_company_account_details_open_tagging_company_selection1(Map companyWiseData, String company, String master_account_number, String financed_amount, String outstanding_balance, String notation4, String notation2, String notation3){
		for(Entry entry : companyWiseData) {

			click_company_dd(company)

			println entry.getKey()


			select_company_name_from_dropdown(entry.getKey())

			for(Map<String,String> accounts_map : ((List)entry.getValue())) {
				int maxSwipes = 5
				int swipeCount = 0
				boolean found = false

				while (swipeCount < maxSwipes) {
					if(isAnyAccountDetailVisible(accounts_map, master_account_number, financed_amount, outstanding_balance)) {
						verify_the_accountname(accounts_map.get("account_name"))
						verify_the_account_currency(accounts_map.get("currency"))
						verify_the_master_account_number(accounts_map.get(master_account_number), notation4)
						verify_the_financed_amount(accounts_map.get(financed_amount), notation2)
						verify_the_outstanding_balance(accounts_map.get(outstanding_balance), notation3)

						found = true
						break
					} else {
						SwipeUtil.swipeUp()
						swipeCount++
					}
				}

				if (!found) {
					swipeCount = 0
					while (swipeCount < maxSwipes) {
						if(isAnyAccountDetailVisible(accounts_map, master_account_number, financed_amount, outstanding_balance)) {
							verify_the_accountname(accounts_map.get("account_name"))
							verify_the_account_currency(accounts_map.get("currency"))
							verify_the_master_account_number(accounts_map.get(master_account_number), notation4)
							verify_the_financed_amount(accounts_map.get(financed_amount), notation2)
							verify_the_outstanding_balance(accounts_map.get(outstanding_balance), notation3)

							found = true
							break
						} else {
							SwipeUtil.swipeDown()
							swipeCount++
						}
					}
				}

				if (!found) {
					println "Account details for ${accounts_map.get("account_name")} not found after swiping."
				}
			}


			click_close_account_details()
		}
	}










	/* Search option field */
	def static search(String search_value) {

		Map languageMap = DataUtils.loadLanguageData()
		TestObject search_txt = new TestObject()

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			search_txt.addProperty('xpath', ConditionType.EQUALS, "//android.widget.EditText[@text='"+languageMap.SEARCH+"']")
		} else if (GlobalVariable.PLATFORM_NAME == 'iOS') {
		}
		Mobile.waitForElementPresent(search_txt, 10)
		Mobile.tap(search_txt, 5)
		Mobile.sendKeys(search_txt, search_value)
	}

	def static verify_no_of_search_results_for_companyname(Map companyWiseData, int no_of_char, String search_results_for) {
		//		String search_value

		for (Entry entry : companyWiseData.entrySet()) {

			String search_value = entry.getKey()

			List <Map<String, String>> accounts = entry.getValue()

			search_value = search_value.replaceAll("\\s", "").substring(0, Math.min(no_of_char, search_value.length()))

			search(search_value)

			int actual_records = get_no_of_search_results(search_value)
			int expected_records = get_no_of_matches_in_excel_for_company(companyWiseData, search_value)

			Mobile.verifyMatch(actual_records.toString(), expected_records.toString(), false, FailureHandling.CONTINUE_ON_FAILURE)
			verify_no_of_search_result(expected_records, search_value, search_results_for)

			clear_search_txt()
		}
	}

	def static int get_no_of_matches_in_excel(List enterprise_data, String column, String search_value) {
		int sum = 0
		search_value = search_value?.toLowerCase()?.replaceAll("\\s", "")?.trim()

		for (Map<String, String> map : enterprise_data) {
			String valueStr = map[column]?.toLowerCase()?.replaceAll("[^a-z0-9]", "")?.trim()
			println valueStr
			if(valueStr && valueStr.contains(search_value)) {
				sum++
			}
		}
		return sum
	}

	def static int get_no_of_matches_in_excel_for_company(Map enterprise_data, String search_value) {
		int sum = 0
		search_value = search_value?.toLowerCase()?.replaceAll("\\s", "")?.trim()

		List enterprisedata_list = enterprise_data.keySet().toList()

		for (valueStr in enterprisedata_list) {
			valueStr = valueStr?.toString().toLowerCase()?.replaceAll("[^a-z0-9]", "")?.trim()
			if(valueStr && valueStr.contains(search_value)) {
				sum++
			}
		}
		return sum
	}


	def static verify_no_of_search_result(int macthed_count, String search_value, String search_results_for) {


		String expected_msg = macthed_count +" "+ search_results_for + "\"" + search_value + "\""

		TestObject to = new TestObject()

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			to.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='"+expected_msg+"']")
		} else if (GlobalVariable.PLATFORM_NAME == 'iOS') {
		}

		boolean isPresent = Mobile.verifyElementExist(to, 5)

		assert isPresent
	}

	def static get_no_of_search_results(String serach_value) {
		AppiumDriver driver = MobileDriverFactory.getDriver()
		List<WebElement> company_name
		//	List<WebElement> visibleElements = []

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			company_name = driver.findElements(By.xpath("//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[position() >= 5]/android.widget.TextView[contains(@text,'"+serach_value+"')]"))
			//		visibleElements = company_name.findAll { it.isDisplayed() }
		} else if (GlobalVariable.PLATFORM_NAME == 'iOS') {
		}
		Mobile.takeScreenshot()

		int length = company_name.size()

		println "actual string" + length

		return length
	}

	def static clear_search_txt() {
		TestObject search_txt = new TestObject()
		Map languageMap = DataUtils.loadLanguageData()

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			search_txt.addProperty('xpath', ConditionType.EQUALS, "//android.widget.EditText")
		} else if (GlobalVariable.PLATFORM_NAME == 'iOS') {
		}
		Mobile.clearText(search_txt, 2)
	}

	def static select_specific_company_from_dropdown(Map companyWiseData, String company_click, String company_name) {

		click_company_dd(company_click)

		select_company_name_from_dropdown(company_name)
	}

	def static get_search_string(Map companyWiseData, String column_name_from_excel, int no_of_char) {
		for(Entry entry : companyWiseData) {

			List lis = (List)entry.getValue()
			String lis_size = lis.size()

			String ac
			for(Map<String,String> accounts_map : lis) {

				String mp = accounts_map.get("verify_view_details")

				if (mp == "Yes") {
					ac = accounts_map.get(column_name_from_excel)
					// Clean and extract first 3 digits
					return ac.replaceAll("\\s", "").substring(0, no_of_char)
				}
			}
		}
	}

	def static select_specific_company_for_search(Map companyWiseData, String company_click) {
		for(Entry entry : companyWiseData) {

			List lis = (List)entry.getValue()
			String lis_size = lis.size()

			String ac
			for(Map<String,String> accounts_map : lis) {

				String mp = accounts_map.get("verify_view_details")

				if (mp == "Yes") {
					ac = accounts_map.get('company_name')
					println ac

					select_specific_company_from_dropdown(companyWiseData, company_click, ac)
				}
			}

			return ac
		}
	}

	def static verify_no_of_search_result_for_opentagging(int actual_records, int expected_records, String search_value, String search_results_for) {

		Mobile.verifyMatch(actual_records.toString(), expected_records.toString(), false, FailureHandling.CONTINUE_ON_FAILURE)

		String expected_msg = actual_records +" "+ search_results_for + "\"" + search_value + "\""

		TestObject to = new TestObject()

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			to.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='"+expected_msg+"']")
		} else if (GlobalVariable.PLATFORM_NAME == 'iOS') {
		}

		boolean isPresent = Mobile.verifyElementExist(to, 10)

		assert isPresent
	}

	def static fetch_details_from_excel_for_selected_company(Map companyWiseData, companyName) {

		for(Entry entry : companyWiseData) {

			String company_key = entry.getKey()

			if (company_key == companyName) {

				return companyName
				break
			}
		}
	}

	def static get_matched_results_for_selected_company_from_excel(List company_data_list, String companyName, String column_name_from_excel, String search_value) {

		int sum = 0

		def filteredMaps = company_data_list.findAll {
			it['company_name']?.toString()?.toLowerCase()?.contains(companyName?.toLowerCase()?.trim())
		}

		println filteredMaps

		List<String> accountDetails = filteredMaps.collect { it[column_name_from_excel]}

		println accountDetails

		for(String valueStr: accountDetails) {

			search_value = search_value?.toLowerCase()?.replaceAll("\\s", "")?.trim()

			valueStr = valueStr?.toString().toLowerCase()?.replaceAll("[^a-z0-9]", "")?.trim()

			println valueStr

			if(valueStr && valueStr.contains(search_value)) {
				sum++
			}
		}

		return sum
	}
}





