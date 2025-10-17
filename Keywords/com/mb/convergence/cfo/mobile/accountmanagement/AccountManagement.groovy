package com.mb.convergence.cfo.mobile.accountmanagement

import java.util.Map.Entry

import org.openqa.selenium.By
import org.openqa.selenium.WebElement

import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import com.mb.convergence.cfo.mobile.SwipeUtil
import com.mb.convergence.cfo.mobile.CommonFunction
import com.mb.convergence.util.DataUtils

import internal.GlobalVariable
import io.appium.java_client.AppiumDriver
import com.kms.katalon.core.model.FailureHandling

import com.kms.katalon.core.mobile.helper.MobileElementCommonHelper

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import java.text.SimpleDateFormat
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import org.openqa.selenium.StaleElementReferenceException
import org.testng.Assert

import com.mb.convergence.cfo.mobile.CommonFunction as common_page

public class AccountManagement {

	static Map languageMap = DataUtils.loadLanguageData()

	def static verify_company_account_details(Map companyWiseData, String ledger_balance, String available_balance, String notation1, String notation2) {
		for(Entry entry : companyWiseData) {

			expand_company(entry.getKey())
			for(Map<String,String> accounts_map : ((List)entry.getValue())) {

				verify_the_accountname(accounts_map.get("account_name"))
				verify_the_account_currency(accounts_map.get("currency"))
				verify_the_first_detail_as_per_product(accounts_map.get(ledger_balance), notation1)
				verify_the_second_detail_as_per_product(accounts_map.get(available_balance), notation2)
			}
			click_close_account_details()
		}
	}

	def static verify_company_account_details_import(Map companyWiseData, String ledger_balance, String available_balance, String notation1, String notation2) {
		for(Entry entry : companyWiseData) {

			for(Map<String,String> accounts_map : ((List)entry.getValue())) {

				verify_the_accountname(accounts_map.get("account_name"))
				verify_the_account_currency(accounts_map.get("currency"))
				verify_the_first_detail_as_per_product(accounts_map.get(ledger_balance), notation1)
				verify_the_second_detail_as_per_product(accounts_map.get(available_balance), notation2)
			}
		}
	}

	/*
	 * click company to expand it and verify the accounts details
	 */	
	def static expand_company(String companyName) {
		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			TestObject actual_no_of_account_per_company_list = new TestObject()
			actual_no_of_account_per_company_list.addProperty("xpath", ConditionType.EQUALS,"//android.widget.TextView[@text='"+companyName+"']/following-sibling::android.widget.TextView[1]")
			Mobile.waitForElementPresent(actual_no_of_account_per_company_list, 5)
			Mobile.tap(actual_no_of_account_per_company_list, 2)
		} else {
			Mobile.delay(2)
			AppiumDriver driver = MobileDriverFactory.getDriver()
			List<WebElement> elements = driver.findElements(By.xpath("//XCUIElementTypeOther[@accessible='true' and contains(@name,'" + companyName + "')]"))

			boolean clicked = false
			for (WebElement el : elements) {
				String text = el.getAttribute("name")
				if (text != null && text.contains(companyName)) {
					el.click()
					KeywordUtil.logInfo("Tapped company row: " + text)
					clicked = true
					break
				}
			}

			if (!clicked) {
				KeywordUtil.markFailed("Company '" + companyName + "' not found or clickable on iOS")
			}
		}
	}


	def static verify_the_accountname(String accountname) {
		TestObject account_names = new TestObject()

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			account_names.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='" + accountname + "']")
			Mobile.waitForElementPresent(account_names, 10)
			Mobile.verifyElementExist(account_names, 10)
		} else {
			AppiumDriver driver = MobileDriverFactory.getDriver()
			List<WebElement> elements = driver.findElements(By.xpath("//XCUIElementTypeOther[contains(@name, 'Account')]"))

			boolean found = false
			for (WebElement el : elements) {
				String text = getElementTextSafe(el)
				if (text?.contains(accountname)) {
					found = true
					break
				}
			}

			if (found) {
				KeywordUtil.logInfo("Verified account '${accountname}' exists in iOS")
			} else {
				KeywordUtil.markFailed("Account '${accountname}' not found in iOS account list")
			}
		}
	}

	def static verify_the_account_currency(String accountcurrency) {
		TestObject account_currency = new TestObject()
		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			account_currency.addProperty("xpath", ConditionType.EQUALS,"//android.widget.TextView[contains(@text,'" + accountcurrency + "')]")
		} else {
			account_currency.addProperty("xpath", ConditionType.EQUALS,"//XCUIElementTypeOther[contains(@name,'" + accountcurrency + "')]")
		}
		Mobile.waitForElementPresent(account_currency, 5)
		Mobile.verifyElementExist(account_currency, 5)
	}



	def static verify_the_first_detail_as_per_product(String account_ledgerbalance, String notation1) {
		TestObject account_ledger_balance = new TestObject()
		String account_ledger_balance_with_plus = account_ledgerbalance

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			account_ledger_balance.addProperty("xpath", ConditionType.EQUALS,"(//android.widget.TextView[@text='" + notation1 + "']/following::android.widget.TextView[contains(@text,'" + account_ledger_balance_with_plus + "')])[1]")
		} else {
			account_ledger_balance.addProperty("xpath", ConditionType.EQUALS,"//XCUIElementTypeOther[contains(@name,'" + notation1 + "') and contains(@name,'" + account_ledger_balance_with_plus + "')]")
		}

		Mobile.waitForElementPresent(account_ledger_balance, 5)
		Mobile.verifyElementExist(account_ledger_balance, 5, FailureHandling.OPTIONAL)
		KeywordUtil.logInfo(notation1 + " amount is verified as " + account_ledger_balance_with_plus)
	}

	def static verify_the_second_detail_as_per_product(String account_availablebalance_amt, String notation2) {
		TestObject account_available_balance = new TestObject()

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			account_available_balance.addProperty("xpath", ConditionType.EQUALS,"(//android.widget.TextView[@text='" + notation2 + "']/following-sibling::android.widget.TextView[@text='" + account_availablebalance_amt + "'])[1]")
		} else {
			account_available_balance.addProperty("xpath", ConditionType.EQUALS,"//XCUIElementTypeOther[contains(@name,'" + notation2 + "') and contains(@name,'" + account_availablebalance_amt + "')]")
		}

		Mobile.takeScreenshot()
		Mobile.waitForElementPresent(account_available_balance, 5)
		Mobile.verifyElementExist(account_available_balance, 2, FailureHandling.OPTIONAL)
		KeywordUtil.logInfo(notation2 + " amount is verified as " + account_availablebalance_amt)
	}


	def static click_close_account_details() {

		TestObject closeButton = new TestObject()
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			closeButton.addProperty("xpath",ConditionType.EQUALS,"//android.widget.TextView[@text='']")
		} else {
			closeButton.addProperty("xpath",ConditionType.EQUALS,"//XCUIElementTypeOther[@name='']")
		}
		//		Mobile.verifyElementExist(closeButton, 2)
		Mobile.tap(closeButton, 0)
	}

	def static select_all_companies(String selectionValue) {
		TestObject selectionItem = new TestObject()

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			selectionItem.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='${selectionValue}']")
		} else {
			selectionItem.addProperty("xpath", ConditionType.EQUALS, "//XCUIElementTypeOther[@name='${selectionValue}']")
		}

		Mobile.tap(selectionItem, GlobalVariable.DEFAULT_TIMEOUT)
	}

	/*
	 * Verify display companies list in accounts table in Deposit CA page
	 */
	def static verify_companies_display(Map companyWiseData, String companyLabel) {

		click_company_dd(companyLabel)
		select_all_companies('All Companies')

		KeywordUtil.logInfo("companyWiseData = " + companyWiseData.toString())

		for(Entry entry : companyWiseData) {

			SwipeUtil.swipeUpInViewGroup()

			verify_the_company_name(entry.getKey())

			verify_no_of_accounts_per_company(entry.getKey(), ((List)entry.getValue()).size())
		}
	}

	def static verify_companies_display_import(Map companyWiseData, String companyLabel) {
		for(Entry entry : companyWiseData) {

			SwipeUtil.swipeUpInViewGroup()

			verify_the_company_name(entry.getKey())

			verify_no_of_accounts_per_company(entry.getKey(), ((List)entry.getValue()).size())
		}
	}

	def static verify_the_company_name(String companyname) {
		TestObject company_name = new TestObject()
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			company_name.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='"+companyname+"']")
			Mobile.waitForElementPresent(company_name, 5)
			Mobile.verifyElementExist(company_name, 5)
		} else {
			AppiumDriver driver = MobileDriverFactory.getDriver()
			List<WebElement> elements = driver.findElements(By.xpath("//XCUIElementTypeOther[contains(@name, 'Account')]"))

			boolean found = false
			for (WebElement el : elements) {
				String text = getElementTextSafe(el)
				if (text?.contains(companyname)) {
					found = true
					break
				}
			}

			if (found) {
				KeywordUtil.logInfo("Verified company '${companyname}' exists in iOS")
			} else {
				KeywordUtil.markFailed("Company '${companyname}' not found in iOS account list")
			}
		}
	}

	/*
	 * Verify no of accounts for each company in Deposit CA page
	 */
	def static verify_no_of_accounts_per_company(String companyName, int no_of_accounts) {
		TestObject actual_no_of_account_per_company_list = new TestObject()

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			actual_no_of_account_per_company_list.addProperty("xpath", ConditionType.EQUALS,"//android.widget.TextView[@text='"+companyName+"']/following-sibling::android.widget.TextView[1]")

			String actual_no_of_account_per_company = Mobile.getText(actual_no_of_account_per_company_list, 1)

			String expected_no_of_account_per_company = (no_of_accounts == 1) ? no_of_accounts + " Account" : no_of_accounts + " Accounts"

			Mobile.verifyMatch(actual_no_of_account_per_company, expected_no_of_account_per_company, false)
			KeywordUtil.logInfo(expected_no_of_account_per_company +" for " + companyName + " is verified")
		} else {
			AppiumDriver driver = MobileDriverFactory.getDriver()

			// Find the element that contains both company name and its account count
			String xpath = "//XCUIElementTypeOther[contains(@name,'${companyName}') and contains(@name,'Account')]"
			WebElement el = driver.findElement(By.xpath(xpath))
			String text = el.getAttribute("name")

			def pattern = /${companyName}\s+(\d+)\s+Account[s]?/
			def matcher = text =~ pattern

			if (!matcher.find()) {
				KeywordUtil.markFailed("No account number found for ${companyName} in text: ${text}")
				return
			}

			int actualCount = matcher.group(1).toInteger()
			if (actualCount == no_of_accounts) {
				KeywordUtil.logInfo("Verified ${no_of_accounts} Account(s) for ${companyName}")
			} else {
				KeywordUtil.markFailed("Expected ${no_of_accounts} but found ${actualCount} for ${companyName}")
			}
		}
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



	/*
	 * select the each and every company in loop and verify the account details for T and T-1
	 */
	def static verify_company_account_details_open_tagging_company_selection(Map companyWiseData, String company_click, String ledger_balance_excel, String available_balance_excel, String notation1, String notation2) {
		for(Entry entry : companyWiseData) {

			click_company_dd(company_click)

			select_company_name_from_dropdown(entry.getKey())

			for(Map<String,String> accounts_map : ((List)entry.getValue())) {
				verify_the_accountname(accounts_map.get("account_name"))
				verify_the_account_currency(accounts_map.get("currency"))
				verify_the_first_detail_as_per_product(accounts_map.get(ledger_balance_excel), notation1)
				verify_the_second_detail_as_per_product(accounts_map.get(available_balance_excel), notation2)
			}
		}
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
			selectionItem.addProperty("xpath", ConditionType.EQUALS,"//XCUIElementTypeOther[@name=\"" + selectionValue + "\"]")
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

		TestObject container = new TestObject()

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			container.addProperty('xpath', ConditionType.EQUALS, "//android.widget.TextView[@text='"+company+"']/following-sibling::android.view.ViewGroup[1]")
		} else if (GlobalVariable.PLATFORM_NAME == 'iOS') {
			container.addProperty('xpath', ConditionType.EQUALS, "//XCUIElementTypeStaticText[@name='"+company+"']/following-sibling::XCUIElementTypeOther[1]")
		}

		Mobile.tap(container, 0)
		KeywordUtil.logInfo("Clicked company dropdown toggle")
		Mobile.takeScreenshot()
	}

	def static search(String search_value) {

		Map languageMap = DataUtils.loadLanguageData()
		TestObject search_txt = new TestObject()

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			search_txt.addProperty('xpath', ConditionType.EQUALS, "//android.widget.EditText[@text='"+languageMap.SEARCH+"']")
		} else if (GlobalVariable.PLATFORM_NAME == 'iOS') {
			search_txt.addProperty('xpath', ConditionType.EQUALS, "//XCUIElementTypeTextField[@value='"+languageMap.SEARCH+"']")
		}
		Mobile.waitForElementPresent(search_txt, 10)
		Mobile.tap(search_txt, 5)
		Mobile.sendKeys(search_txt, search_value)
		CommonFunction.dismissKeyboard()
		Mobile.delay(2)
	}


	def static verify_no_of_search_results_for_companyname(Map companyWiseData, int no_of_char) {

		for (Entry entry : companyWiseData.entrySet()) {

			String search_value = entry.getKey()
			List<Map<String, String>> accounts = entry.getValue()

			// shorten value to requested characters
			search_value = search_value.replaceAll("\\s", "").substring(0, Math.min(no_of_char, search_value.length()))

			search(search_value)

			int actual_records = get_no_of_search_results(search_value)
			int expected_records = get_no_of_matches_in_excel_for_company(companyWiseData, search_value)

			Mobile.verifyEqual(actual_records, expected_records, FailureHandling.CONTINUE_ON_FAILURE)

			verify_no_of_search_result(expected_records, search_value)

			clear_search_txt()
		}
	}

	def static int get_no_of_matches_in_excel(List enterprise_data, String column, String search_value) {
		int sum = 0
		search_value = search_value?.toLowerCase()?.replaceAll("\\s", "")?.trim()

		for (Map<String, String> map : enterprise_data) {
			String valueStr = map[column]?.toLowerCase()?.replaceAll("[^a-z0-9]", "")?.trim()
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


	def static boolean verify_no_of_search_result(int matched_count, String search_value) {
		TestObject to = new TestObject("searchResult")
		boolean isPresent = false
		String expected_msg = ""

		if (matched_count == 0 || matched_count == 1) {
			expected_msg = matched_count + " search result for \"" + search_value + "\""
		} else {
			expected_msg = matched_count + " search results for \"" + search_value + "\""
		}

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			KeywordUtil.logInfo("Expected message (Android): " + expected_msg)

			to.addProperty("xpath", ConditionType.EQUALS,
					"//android.widget.TextView[@text='" + expected_msg + "']")

			isPresent = Mobile.verifyElementExist(to, 5, FailureHandling.OPTIONAL)

			if (isPresent) {
				KeywordUtil.logInfo("Found Android search result message: " + expected_msg)
			} else {
				KeywordUtil.markWarning("Search result message not found. Expected: " + expected_msg)
			}
		} else if (GlobalVariable.PLATFORM_NAME == 'iOS') {
			KeywordUtil.logInfo("Expected message (iOS): " + expected_msg)

			String iosXpath = "//XCUIElementTypeStaticText[" +
					"(@name='" + expected_msg + "' " +
					"or @label='" + expected_msg + "' " +
					"or @value='" + expected_msg + "')]"

			to.addProperty("xpath", ConditionType.EQUALS, iosXpath)

			isPresent = Mobile.waitForElementPresent(to, 5, FailureHandling.OPTIONAL)

			if (isPresent) {
				KeywordUtil.logInfo("Found iOS search result message: " + expected_msg)
			} else {
				KeywordUtil.markWarning("Search result message not found. Expected: " + expected_msg)
			}
		}

		return isPresent
	}

	def static get_no_of_search_results1(String search_value) {
		AppiumDriver driver = MobileDriverFactory.getDriver()
		List<WebElement> company_name
		int length = 0

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			company_name = driver.findElements(By.xpath("//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[position() >= 5]/android.widget.TextView[contains(@text,'"+ search_value +"')]"))
			length = company_name.size()
		} else if (GlobalVariable.PLATFORM_NAME == 'iOS') {
			WebElement resultsLabel = driver.findElement(By.xpath("//XCUIElementTypeStaticText[contains(@name,'search result')]"))

			if (resultsLabel != null) {
				String labelText = resultsLabel.getAttribute("name")
				KeywordUtil.logInfo("Search results label text: " + labelText)

				def matcher = (labelText =~ /(\d+)\s+search result(s)?/)
				if (matcher.find()) {
					length = Integer.parseInt(matcher.group(1))
				} else if (labelText.toLowerCase().startsWith("no search result")) {
					length = 0
				}
			}
		}

		KeywordUtil.logInfo("Found " + length + " results for search value: '" + search_value + "' on " + GlobalVariable.PLATFORM_NAME)
		Mobile.takeScreenshot()
		return length
	}

	def static get_no_of_search_results(String search_value) {
		AppiumDriver driver = MobileDriverFactory.getDriver()
		List<WebElement> company_name
		int length = 0

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			company_name = driver.findElements(By.xpath("//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[position() >= 5]/android.widget.TextView[contains(@text,'" + search_value + "')]"))
			length = company_name.size()
		} else if (GlobalVariable.PLATFORM_NAME == 'iOS') {
			TestObject resultsObj = new TestObject("resultsLabel")
			resultsObj.addProperty("xpath", ConditionType.EQUALS, "//XCUIElementTypeStaticText[contains(@name,'search result')]")

			if (Mobile.waitForElementPresent(resultsObj, GlobalVariable.DEFAULT_TIMEOUT)) {
				WebElement resultsLabel = driver.findElement(By.xpath("//XCUIElementTypeStaticText[contains(@name,'search result')]"))
				String labelText = resultsLabel.getAttribute("name")
				KeywordUtil.logInfo("Search results label text: " + labelText)

				def matcher = (labelText =~ /(\d+)\s+search result(s)?/)
				if (matcher.find()) {
					length = Integer.parseInt(matcher.group(1))
				} else if (labelText.toLowerCase().startsWith("no search result")) {
					length = 0
				}
			} else {
				KeywordUtil.logInfo("No search result label found within timeout")
				length = 0
			}
		}

		KeywordUtil.logInfo("Found " + length + " results for search value: '" + search_value + "' on " + GlobalVariable.PLATFORM_NAME)
		Mobile.takeScreenshot()
		return length
	}

	def static clear_search_txt() {
		TestObject search_txt = new TestObject()
		Map languageMap = DataUtils.loadLanguageData()

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			search_txt.addProperty('xpath', ConditionType.EQUALS, "//android.widget.EditText")
		} else if (GlobalVariable.PLATFORM_NAME == 'iOS') {
			search_txt.addProperty('xpath', ConditionType.EQUALS, "//XCUIElementTypeTextField")
		}
		Mobile.clearText(search_txt, 2)
		CommonFunction.dismissKeyboard()
	}

	def static select_specific_company_from_dropdown(Map companyWiseData, String company_click, String company_name) {
		click_company_dd(company_click)
		select_company_name_from_dropdown(company_name)
	}

	def static get_search_string1(Map companyWiseData, String column_name_from_excel, int no_of_char) {
		for(Entry entry : companyWiseData) {
			List lis = (List)entry.getValue()
			String lis_size = lis.size()
			String ac
			for(Map<String,String> accounts_map : lis) {
				String mp = accounts_map.get("verify_view_details")
				if (mp == "Yes") {
					ac = accounts_map.get(column_name_from_excel)
					return ac.replaceAll("\\s", "").substring(0, no_of_char)
				}
			}
		}
	}

	/* Get search string (first n characters) */
	def static get_search_string(Map companyWiseData, String column_name_from_excel, int no_of_char) {
		for (Entry entry : companyWiseData) {
			List lis = (List) entry.getValue()
			for (Map<String, String> accounts_map : lis) {
				if (accounts_map.get("verify_view_details") == "Yes") {
					String ac = accounts_map.get(column_name_from_excel) // Get column value (account_name)
					// Remove spaces and return first N characters safely
					return ac?.replaceAll("\\s", "")?.substring(0, Math.min(no_of_char, ac.length()))
				}
			}
		}
	}



	def static select_specific_company_for_search1(Map companyWiseData, String company_click) {
		for(Entry entry : companyWiseData) {

			List lis = (List)entry.getValue()
			String lis_size = lis.size()

			String ac
			for(Map<String,String> accounts_map : lis) {

				String mp = accounts_map.get("verify_view_details")

				if (mp == "Yes") {
					ac = accounts_map.get('company_name')

					select_specific_company_from_dropdown(companyWiseData, company_click, ac)
				}
			}

			return ac
		}
	}
	/* Select a company for search */
	def static select_specific_company_for_search(Map companyWiseData, String company_click) {
		for (Entry entry : companyWiseData) {
			List lis = (List) entry.getValue() // Get list of accounts for this company
			for (Map<String, String> accounts_map : lis) {
				if (accounts_map.get("verify_view_details") == "Yes") {
					// Pick only rows marked "Yes"
					String ac = accounts_map.get('company_name')
					select_specific_company_from_dropdown(companyWiseData, company_click, ac) // Select from dropdown
					return ac // Return selected company name and exit early
				}
			}
		}
	}

	def static verify_no_of_search_result_for_opentagging1(int actual_records, int expected_records, String search_value, String search_results_for) {

		Mobile.verifyMatch(actual_records.toString(), expected_records.toString(), false)

		String expected_msg = actual_records +" "+ search_results_for + "\"" + search_value + "\""

		TestObject to = new TestObject()

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			to.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='"+expected_msg+"']")
		} else if (GlobalVariable.PLATFORM_NAME == 'iOS') {
			to.addProperty("xpath", ConditionType.EQUALS, "//XCUIElementTypeStaticText[@name='"+expected_msg+"']")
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

	/* Verify search results and label */
	def static verify_no_of_search_result_for_opentagging2(int actual_records, int expected_records, String search_value, String search_results_for) {
		// Log before verifying
		KeywordUtil.logInfo("Verifying search results: Expected = ${expected_records}, Actual = ${actual_records}")

		// First, verify that actual and expected record counts match
		Mobile.verifyMatch(actual_records.toString(), expected_records.toString(), false)

		// Build expected result message (e.g., "2 search results for "ABC"")
		String expected_msg = "${actual_records} ${search_results_for}\"${search_value}\""

		TestObject to = new TestObject()
		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			// Locate Android label with exact text
			to.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='${expected_msg}']")
		} else {
			// Locate iOS label with exact name
			to.addProperty("xpath", ConditionType.EQUALS, "//XCUIElementTypeStaticText[@name='${expected_msg}']")
		}

		// Verify that the element exists on screen
		boolean isPresent = Mobile.verifyElementExist(to, 10)
		// Fail test with descriptive message if not found
		assert isPresent : "Expected search result message not found: ${expected_msg}"
	}

	/* Verify search results and label*/
	def static verify_no_of_search_result_for_opentagging(int actual_records, int expected_records, String search_value) {
		// Log before verifying
		KeywordUtil.logInfo("Verifying search results: Expected = ${expected_records}, Actual = ${actual_records}")

		// First, verify that actual and expected record counts match
		Mobile.verifyMatch(actual_records.toString(), expected_records.toString(), false, FailureHandling.CONTINUE_ON_FAILURE)

		// Build expected result message
		String expected_msg = ""
		if (actual_records == 0 || actual_records == 1) {
			expected_msg = actual_records + " search result for \"" + search_value + "\""
		} else {
			expected_msg = actual_records + " search results for \"" + search_value + "\""
		}

		TestObject to = new TestObject("searchResultMessage")

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			KeywordUtil.logInfo("Expected message (Android): " + expected_msg)
			to.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='${expected_msg}']")
		} else {
			KeywordUtil.logInfo("Expected message (iOS): " + expected_msg)
			String iosXpath = "//XCUIElementTypeStaticText[" + "(@name='${expected_msg}' or @label='${expected_msg}' or @value='${expected_msg}')]"
			to.addProperty("xpath", ConditionType.EQUALS, iosXpath)
		}

		// Verify that the element exists on screen
		boolean isPresent = Mobile.verifyElementExist(to, 10)

		// Fail test with descriptive message if not found
		assert isPresent : "Expected search result message not found: ${expected_msg}"

		KeywordUtil.logInfo("Found search result message: " + expected_msg)
	}

	def static get_matched_results_for_selected_company_from_excel1(List company_data_list, String companyName, String column_name_from_excel, String search_value) {

		int sum = 0
		def filteredMaps = company_data_list.findAll {['company_name']?.toString()?.toLowerCase()?.contains(companyName?.toLowerCase()?.trim())}

		List<String> accountDetails = filteredMaps.collect { it[column_name_from_excel]}

		for(String valueStr: accountDetails) {

			search_value = search_value?.toLowerCase()?.replaceAll("\\s", "")?.trim()

			valueStr = valueStr?.toString().toLowerCase()?.replaceAll("[^a-z0-9]", "")?.trim()

			if(valueStr && valueStr.contains(search_value)) {
				sum++
			}
		}
		return sum
	}

	/* Get matched results from Excel */
	def static get_matched_results_for_selected_company_from_excel(List company_data_list, String companyName, String column_name_from_excel, String search_value) {
		int sum = 0
		// Filter rows matching company name (case sensitive)
		def filteredMaps = company_data_list.findAll {
			it['company_name']?.toString()?.toLowerCase()?.contains(companyName?.toLowerCase()?.trim())
		}

		// Extract all account values from the specified column
		List<String> accountDetails = filteredMaps.collect { it[column_name_from_excel] }

		for (String valueStr : accountDetails) {
			// Normalize both search value and actual value (remove spaces, lowercase)
			String normalizedSearch = search_value?.toLowerCase()?.replaceAll("\\s", "")?.trim()
			String normalizedValue = valueStr?.toString()?.toLowerCase()?.replaceAll("\\s", "")?.trim()
			if (normalizedValue && normalizedValue.contains(normalizedSearch)) {
				sum++ // Count matches
			}
		}
		return sum
	}

	def static select_specific_company_for_validation(Map companyWiseData) {
		for(Entry entry : companyWiseData) {

			List lis = (List)entry.getValue()
			int lis_size = lis.size()

			Mobile.delay(10)

			String ac
			for(Map<String,String> accounts_map : lis) {

				String mp = accounts_map.get("verify_view_details")

				if (mp == "Yes") {
					ac = accounts_map.get('company_name')

					Mobile.delay(5)
					expand_company(ac)
					return ac
					break
				}
			}
		}
	}

	def static verify_overdraft_account_details(Map companyWiseData) {
		String facility_limit = languageMap.FACILITY_LIMIT
		String utilised_od = languageMap.UTILISED_OD
		String unutilised_amount = languageMap.UNUTILISED_AMOUNT

		for(Entry entry : companyWiseData) {

			for(Map<String,String> accounts_map : ((List)entry.getValue())) {
				verify_the_accountname(accounts_map.get("account_name"))
				verify_the_account_currency(accounts_map.get("currency"))
				verify_expand_details(facility_limit,accounts_map.get("facility_limit"))
				verify_expand_details(utilised_od,accounts_map.get("utilised_od"))
				verify_expand_details(unutilised_amount,accounts_map.get("unutilised_amount"))
			}
		}
	}

	def static verify_termloan_account_details(Map companyWiseData) {
		String drawdown_amount = languageMap.DRAWDOWN_AMOUNT
		String outstanding_balance = languageMap.OUTSTANDING_BALANCE

		for(Entry entry : companyWiseData) {
			for(Map<String,String> accounts_map : ((List)entry.getValue())) {
				verify_the_account_currency(accounts_map.get("currency"))
				verify_expand_details(drawdown_amount,accounts_map.get("drawdown_amount_t"))
				verify_expand_details(outstanding_balance,accounts_map.get("outstanding_balance_t"))
			}
		}
	}

	def static verify_rc_account_details(Map companyWiseData) {
		String drawdown_amount = languageMap.DRAWDOWN_AMOUNT
		String outstanding_balance = languageMap.OUTSTANDING_BALANCE

		for(Entry entry : companyWiseData) {
			for(Map<String,String> accounts_map : ((List)entry.getValue())) {
				verify_the_account_currency(accounts_map.get("currency"))
				verify_expand_details(drawdown_amount,accounts_map.get("drawdown_amount"))
				verify_expand_details(outstanding_balance,accounts_map.get("outstanding_balance"))
			}
		}
	}

	def static verify_block_discounting_account_details(Map companyWiseData) {
		String financed_amount = languageMap.FINANCED_AMOUNT
		String outstanding_balance = languageMap.OUTSTANDING_BALANCE

		for(Entry entry : companyWiseData) {
			for(Map<String,String> accounts_map : ((List)entry.getValue())) {
				verify_the_account_currency(accounts_map.get("currency"))
				verify_expand_details(financed_amount,accounts_map.get("financed_amount_t"))
				verify_expand_details(outstanding_balance,accounts_map.get("outstanding_balance_t"))
			}
		}
	}

	def static verify_hire_purchase_account_details(Map companyWiseData) {
		String vehicle_reg_no = languageMap.VEHICLE_REG_NO
		String financed_amount = languageMap.FINANCED_AMOUNT
		String outstanding_balance = languageMap.OUTSTANDING_BALANCE

		for(Entry entry : companyWiseData) {
			for(Map<String,String> accounts_map : ((List)entry.getValue())) {
				verify_the_account_currency(accounts_map.get("currency"))
				verify_expand_details(vehicle_reg_no,accounts_map.get("vehicle_reg_no"))
				verify_expand_details(financed_amount,accounts_map.get("financed_amount_t"))
				verify_expand_details(outstanding_balance,accounts_map.get("outstanding_balance_t"))
			}
		}
	}

	def static verify_floor_stocking_account_details(Map companyWiseData) {
		String master_account_no = languageMap.MASTER_ACCOUNT_NO
		String financed_amount = languageMap.FINANCED_AMOUNT
		String outstanding_balance = languageMap.OUTSTANDING_BALANCE

		for(Entry entry : companyWiseData) {
			for(Map<String,String> accounts_map : ((List)entry.getValue())) {
				verify_the_account_currency(accounts_map.get("currency"))
				verify_expand_details(master_account_no,accounts_map.get("master_account_no"))
				verify_expand_details(financed_amount,accounts_map.get("financed_amount_t"))
				verify_expand_details(outstanding_balance,accounts_map.get("outstanding_balance_t"))
			}
		}
	}

	def static verify_payment_before_registration_account_details(Map companyWiseData) {
		String master_account_no = languageMap.MASTER_ACCOUNT_NO
		String financed_amount = languageMap.FINANCED_AMOUNT
		String settlement_amount = languageMap.SETTLEMENT_AMOUNT

		for(Entry entry : companyWiseData) {
			for(Map<String,String> accounts_map : ((List)entry.getValue())) {
				verify_the_account_currency(accounts_map.get("currency"))
				verify_expand_details(master_account_no,accounts_map.get("master_account_no"))
				verify_expand_details(financed_amount,accounts_map.get("financed_amount_t"))
				verify_expand_details(settlement_amount,accounts_map.get("settlement_amount_t"))
			}
		}
	}

	def static select_specific_account_for_validation(Map companyWiseData) {
		for(Entry entry : companyWiseData) {

			List lis = (List)entry.getValue()
			int lis_size = lis.size()
			String ac
			Mobile.delay(5)

			for(Map<String,String> accounts_map : lis) {

				String mp = accounts_map.get("verify_view_details")

				if (mp == "Yes") {
					ac = accounts_map.get('account_no')
					expand_account_details(ac)
					return ac
					break
				}
			}
		}
	}

	/*
	 * click account details to expand it and verify the accounts details
	 */
	def static expand_account_details(String account_no) {
		TestObject account_details = new TestObject()
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			account_details.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[contains(@text,'"+account_no+"')]/preceding-sibling::*[1]")
			Mobile.waitForElementPresent(account_details, 5)
			Mobile.tap(account_details, 5)
		} else {
			Mobile.delay(2)
			AppiumDriver driver = MobileDriverFactory.getDriver()
			List<WebElement> account_name = driver.findElements(By.xpath("//XCUIElementTypeOther[@accessible='true' and contains(@name,'" + account_no + "')]"))

			boolean clicked = false
			for (WebElement el : account_name) {
				String text = el.getAttribute("name")
				if (text != null && text.contains(account_no)) {
					el.click()
					KeywordUtil.logInfo("Tapped acc no: " + text)
					clicked = true
					break
				}
			}

			if (!clicked) {
				KeywordUtil.markFailed("Acc number: '" + account_no + "' not found or clickable on iOS")
			}
		}
	}

	/*
	 * verify page header for account management pages
	 */
	def static verify_page_header(String page_header) {
		TestObject account_details = new TestObject()
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			account_details.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='"+page_header+"']")
		} else {
			account_details.addProperty("xpath", ConditionType.EQUALS, "//XCUIElementTypeStaticText[@name='"+page_header+"']")
		}
		Mobile.waitForElementPresent(account_details, 10)
		Mobile.verifyElementExist(account_details, 10)
	}

	def static verify_the_accountname_for_selected_account(String accountname) {
		TestObject account_names = new TestObject()

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			account_names.addProperty("xpath",ConditionType.EQUALS, "//android.widget.TextView[@text='"+accountname+"']")
		} else {
			account_names.addProperty("xpath",ConditionType.EQUALS, "//XCUIElementTypeStaticText[@name='"+accountname+"']")
		}
		Mobile.waitForElementPresent(account_names, 10)
		Mobile.verifyElementExist(account_names, 10)
	}

	def static verify_the_account_currency1(String accountcurrency) {
		TestObject account_currency = new TestObject()
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			account_currency.addProperty("xpath",ConditionType.EQUALS,"//android.widget.TextView[contains(@text,'"+accountcurrency+"')]")
		} else {
			account_currency.addProperty("xpath",ConditionType.EQUALS,"//XCUIElementTypeStaticText[contains(@name,'"+accountcurrency+"')]")
		}
		Mobile.waitForElementPresent(account_currency, 5)
		Mobile.verifyElementExist(account_currency, 5)
	}

	def static fetch_specific_account_from_excel(Map companyWiseData) {
		List<Map<String, String>> filteredAccounts = []
		for (entry in companyWiseData.entrySet()) {
			List<Map<String, String>> accountsList = entry.value

			for (Map<String, String> row : accountsList) {
				String verifyView = row.get('verify_view_details')

				if (verifyView != null && verifyView.trim().equalsIgnoreCase('Yes')) {
					filteredAccounts.add(row)
				}
			}
		}
		return filteredAccounts
	}

	def static verify_account_name_for_specific_account(Map companyWiseData) {
		List<Map<String, String>> filteredAccounts = fetch_specific_account_from_excel(companyWiseData)

		Map<String, String> firstAccount = filteredAccounts.get(0)

		String column_value = firstAccount.get('account_name')

		TestObject account_names = new TestObject()

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			account_names.addProperty("xpath",ConditionType.EQUALS, "//android.widget.TextView[@text='"+column_value+"']")
		} else {
			account_names.addProperty("xpath",ConditionType.EQUALS, "//XCUIElementTypeStaticText[@name='"+column_value+"']")
		}
		Mobile.waitForElementPresent(account_names, 10)
		Mobile.verifyElementExist(account_names, 10)
	}

	def static verify_account_first_details_for_specific_account(Map companyWiseData, String column_name, String notation1) {
		List<Map<String, String>> filteredAccounts = fetch_specific_account_from_excel(companyWiseData)

		Map<String, String> firstAccount = filteredAccounts.get(0)

		String column_value = firstAccount.get(column_name)

		TestObject account_ledger_balance = new TestObject()

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			account_ledger_balance.addProperty("xpath",ConditionType.EQUALS,"(//android.widget.TextView[@text='"+notation1+"']/following::android.widget.TextView[contains(@text, '"+column_value+"')])[1]")
		} else {
			account_ledger_balance.addProperty("xpath",ConditionType.EQUALS,"(//XCUIElementTypeStaticText[@name='"+notation1+"']/following::XCUIElementTypeStaticText[contains(@name, '"+column_value+"')])[1]")
		}
		Mobile.waitForElementPresent(account_ledger_balance, 5)
		Mobile.verifyElementExist(account_ledger_balance, 5)
		KeywordUtil.logInfo( notation1 + " amount is verified as " + column_value )
	}

	def static verify_account_second_details_for_specific_account(Map companyWiseData, String column_name, String notation2) {
		List<Map<String, String>> filteredAccounts = fetch_specific_account_from_excel(companyWiseData)

		Map<String, String> firstAccount = filteredAccounts.get(0)

		String column_value = firstAccount.get(column_name)

		TestObject account_ledger_balance = new TestObject()

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			account_ledger_balance.addProperty("xpath",ConditionType.EQUALS,"(//android.widget.TextView[@text='"+notation2+"']/following::android.widget.TextView[contains(@text, '"+column_value+"')])[1]")
		} else {
			account_ledger_balance.addProperty("xpath",ConditionType.EQUALS,"(//XCUIElementTypeStaticText[@name='"+notation2+"']/following::XCUIElementTypeStaticText[contains(@name, '"+column_value+"')])[1]")
		}
		Mobile.waitForElementPresent(account_ledger_balance, 5)
		Mobile.verifyElementExist(account_ledger_balance, 5)
		KeywordUtil.logInfo( notation2+ " amount is verified as " + column_value )
	}

	def static verify_account_third_details_for_specific_account(Map companyWiseData, String column_name, String notation3) {
		List<Map<String, String>> filteredAccounts = fetch_specific_account_from_excel(companyWiseData)

		Map<String, String> firstAccount = filteredAccounts.get(0)

		String column_value = firstAccount.get(column_name)

		TestObject account_ledger_balance = new TestObject()

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			account_ledger_balance.addProperty("xpath",ConditionType.EQUALS,"(//android.widget.TextView[@text='"+notation3+"']/following::android.widget.TextView[contains(@text, '"+column_value+"')])[1]")
		} else {
			account_ledger_balance.addProperty("xpath",ConditionType.EQUALS,"(//XCUIElementTypeStaticText[@name='"+notation3+"']/following::XCUIElementTypeStaticText[contains(@name, '"+column_value+"')])[1]")
		}
		Mobile.waitForElementPresent(account_ledger_balance, 5)
		Mobile.verifyElementExist(account_ledger_balance, 5)
		KeywordUtil.logInfo( notation3+ " amount is verified as " + column_value )
	}

	def static verify_account_number_for_specific_account(Map companyWiseData) {
		List<Map<String, String>> filteredAccounts = fetch_specific_account_from_excel(companyWiseData)

		Map<String, String> firstAccount = filteredAccounts.get(0)

		String column_value = firstAccount.get('account_no')

		TestObject account_number = new TestObject()

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			account_number.addProperty("xpath",ConditionType.EQUALS,"//android.widget.TextView[contains(@text,'"+column_value+"')]")
		} else {
			account_number.addProperty("xpath",ConditionType.EQUALS,"//XCUIElementTypeStaticText[contains(@name,'"+column_value+"')]")
		}
		Mobile.waitForElementPresent(account_number, 5)
		Mobile.verifyElementExist(account_number, 5)
	}

	def static verify_account_number_for_specific_pbr_account(Map companyWiseData) {
		List<Map<String, String>> filteredAccounts = fetch_specific_account_from_excel(companyWiseData)

		Map<String, String> firstAccount = filteredAccounts.get(0)

		String column_value = firstAccount.get('master_account_no')

		TestObject account_number = new TestObject()

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			account_number.addProperty("xpath",ConditionType.EQUALS,"//android.widget.TextView[contains(@text,'"+column_value+"')]")
		} else {
			account_number.addProperty("xpath",ConditionType.EQUALS,"//XCUIElementTypeStaticText[contains(@name,'"+column_value+"')]")
		}
		Mobile.waitForElementPresent(account_number, 5)
		Mobile.verifyElementExist(account_number, 5)
	}

	/*
	 * click more details for account management pages
	 */
	def static click_on_more_details(String page_header) {
		TestObject account_details = new TestObject()
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			account_details.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='"+page_header+"']")
		} else {
			account_details.addProperty("xpath", ConditionType.EQUALS, "//XCUIElementTypeOther[@name='"+page_header+"']")
		}
		Mobile.tap(account_details, 2)
	}

	/*
	 * verify acc title name on more details for account management pages
	 */
	def static verify_account_title_name_on_more_details(Map companyWiseData, String page_header) {
		List<Map<String, String>> filteredAccounts = fetch_specific_account_from_excel(companyWiseData)

		Map<String, String> firstAccount = filteredAccounts.get(0)

		String column_value = firstAccount.get('account_name')
		TestObject account_details = new TestObject()
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			account_details.addProperty("xpath", ConditionType.EQUALS, "(//android.widget.TextView[@text='"+column_value+"'])[1]")
		} else {
			account_details.addProperty("xpath", ConditionType.EQUALS, "(//XCUIElementTypeStaticText[@name='"+column_value+"'])[1]")
		}
		Mobile.waitForElementPresent(account_details, 5)
		Mobile.verifyElementExist(account_details, 5)
		KeywordUtil.logInfo( page_header+ " is verified")
	}

	def static verify_account_name_on_more_details(Map companyWiseData, String account_details) {
		List<Map<String, String>> filteredAccounts = fetch_specific_account_from_excel(companyWiseData)

		Map<String, String> firstAccount = filteredAccounts.get(0)

		String column_value = firstAccount.get('account_name')
		TestObject account_details_list = new TestObject()
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			account_details_list.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='"+account_details+"']/following-sibling::android.widget.TextView[@text='"+column_value+"']")
		} else {
			account_details_list.addProperty("xpath", ConditionType.EQUALS, "//XCUIElementTypeStaticText[@name='"+account_details+"']/following-sibling::XCUIElementTypeStaticText[@name='"+column_value+"']")
		}
		Mobile.waitForElementPresent(account_details_list, 5)
		Mobile.verifyElementExist(account_details_list, 5)
		KeywordUtil.logInfo( account_details+ " amount is verified as " + column_value )
	}

	def static verify_account_type_on_more_details(Map companyWiseData, String label) {
		List<Map<String, String>> filteredAccounts = fetch_specific_account_from_excel(companyWiseData)

		Map<String, String> firstAccount = filteredAccounts.get(0)

		String column_value = firstAccount.get('account_type')
		TestObject account_details_list = new TestObject()
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			account_details_list.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='"+label+"']/following-sibling::android.widget.TextView[@text='"+column_value+"']")
		} else {
			account_details_list.addProperty("xpath", ConditionType.EQUALS, "//XCUIElementTypeStaticText[@name='"+label+"']/following-sibling::XCUIElementTypeStaticText[@name='"+column_value+"']")
		}
		Mobile.waitForElementPresent(account_details_list, 5)
		Mobile.verifyElementExist(account_details_list, 5)
		KeywordUtil.logInfo( label+ " amount is verified as " + column_value )
	}

	def static verify_hold_amount_on_more_details(Map companyWiseData, String label) {
		List<Map<String, String>> filteredAccounts = fetch_specific_account_from_excel(companyWiseData)

		Map<String, String> firstAccount = filteredAccounts.get(0)

		String currency = firstAccount.get('currency')

		String column_value = firstAccount.get('hold_amount')

		column_value = currency + " " + column_value

		TestObject account_details_list = new TestObject()
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			account_details_list.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='"+label+"']/following-sibling::android.widget.TextView[@text='"+column_value+"']")
		} else {
			//			account_details_list.addProperty("xpath", ConditionType.EQUALS, "//XCUIElementTypeStaticText[@name='"+label+"']/following-sibling::XCUIElementTypeStaticText[@name='"+column_value+"']")
			account_details_list.addProperty("xpath", ConditionType.EQUALS, "//XCUIElementTypeStaticText[@name='"+label+"']/following::XCUIElementTypeStaticText[@name='"+column_value+"'][1]")
		}
		Mobile.waitForElementPresent(account_details_list, 5)
		Mobile.verifyElementExist(account_details_list, 5)
		KeywordUtil.logInfo( label+ " amount is verified as " + column_value )
	}

	def static verify_sub_heading_of_the_popup(String label) {

		TestObject account_details_list = new TestObject()
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			account_details_list.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='"+label+"']")
		} else {
			account_details_list.addProperty("xpath", ConditionType.EQUALS, "(//XCUIElementTypeStaticText[@name='"+label+"'])[2]")
		}
		Mobile.waitForElementPresent(account_details_list, 5)
		Mobile.verifyElementExist(account_details_list, 5)
		KeywordUtil.logInfo( label+ " is verified")
	}

	def static verify_sub_heading_of_the_popup_float(String label) {

		TestObject account_details_list = new TestObject()
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			account_details_list.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='"+label+"']")
		} else {
			account_details_list.addProperty("xpath", ConditionType.EQUALS, "//XCUIElementTypeStaticText[@name='"+label+"']")
		}
		Mobile.waitForElementPresent(account_details_list, 5)
		Mobile.verifyElementExist(account_details_list, 5)
		KeywordUtil.logInfo( label+ " is verified")
	}

	def static verify_account_details_on_more_details_popup_for_ca(Map companyWiseData, String subheading, String product_name,  String type, String hold_amount ){
		verify_sub_heading_of_the_popup(subheading)
		verify_account_title_name_on_more_details(companyWiseData, product_name )
		verify_account_name_on_more_details(companyWiseData, product_name )
		verify_account_type_on_more_details(companyWiseData, type)
		verify_hold_amount_on_more_details(companyWiseData, hold_amount)
	}

	def static verify_one_day_float_on_more_details(Map companyWiseData, String account_details) {
		List<Map<String, String>> filteredAccounts = fetch_specific_account_from_excel(companyWiseData)

		Map<String, String> firstAccount = filteredAccounts.get(0)

		String currency = firstAccount.get('currency')
		String column_value = firstAccount.get('one_day_float')

		column_value = currency + " " + column_value

		TestObject account_details_list = new TestObject()
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			account_details_list.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='"+account_details+"']/following-sibling::android.widget.TextView[@text='"+column_value+"']")
		} else {
			//			account_details_list.addProperty("xpath", ConditionType.EQUALS, "//XCUIElementTypeStaticText[@name='"+account_details+"']/following-sibling::XCUIElementTypeStaticText[@name='"+column_value+"']")
			account_details_list.addProperty("xpath", ConditionType.EQUALS, "//XCUIElementTypeStaticText[@name='"+account_details+"']/following::XCUIElementTypeStaticText[@name='"+column_value+"'][1]")
		}
		Mobile.waitForElementPresent(account_details_list, 5)
		Mobile.verifyElementExist(account_details_list, 5)
		KeywordUtil.logInfo( account_details+ " amount is verified as " + column_value )
	}

	def static verify_two_day_float_on_more_details(Map companyWiseData, String label) {
		List<Map<String, String>> filteredAccounts = fetch_specific_account_from_excel(companyWiseData)

		Map<String, String> firstAccount = filteredAccounts.get(0)

		String currency = firstAccount.get('currency')
		String column_value = firstAccount.get('two_day_float')
		column_value = currency + " " + column_value
		TestObject account_details_list = new TestObject()
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			account_details_list.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='"+label+"']/following-sibling::android.widget.TextView[@text='"+column_value+"']")
		} else {
			account_details_list.addProperty("xpath", ConditionType.EQUALS, "//XCUIElementTypeStaticText[@name='"+label+"']/following-sibling::XCUIElementTypeStaticText[@name='"+column_value+"']")
		}
		Mobile.waitForElementPresent(account_details_list, 5)
		Mobile.verifyElementExist(account_details_list, 5)
		KeywordUtil.logInfo( label+ " amount is verified as " + column_value )
	}

	def static verify_other_float_on_more_details(Map companyWiseData, String label) {
		List<Map<String, String>> filteredAccounts = fetch_specific_account_from_excel(companyWiseData)

		Map<String, String> firstAccount = filteredAccounts.get(0)

		String currency = firstAccount.get('currency')
		String column_value = firstAccount.get('other_float')

		column_value = currency + " " + column_value

		TestObject account_details_list = new TestObject()
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			account_details_list.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='"+label+"']/following-sibling::android.widget.TextView[@text='"+column_value+"']")
		} else {
			account_details_list.addProperty("xpath", ConditionType.EQUALS, "//XCUIElementTypeStaticText[@name='"+label+"']/following-sibling::XCUIElementTypeStaticText[@name='"+column_value+"']")
		}
		Mobile.waitForElementPresent(account_details_list, 5)
		Mobile.verifyElementExist(account_details_list, 5)
		KeywordUtil.logInfo( label+ " amount is verified as " + column_value )
	}

	def static verify_total_float_of_the_popup(Map companyWiseData, String label) {
		List<Map<String, String>> filteredAccounts = fetch_specific_account_from_excel(companyWiseData)

		Map<String, String> firstAccount = filteredAccounts.get(0)

		String currency = firstAccount.get('currency')

		//		String column_value = firstAccount.get('hold_amount')
		String column_value = firstAccount.get('total_float')

		column_value = currency + " " + column_value

		TestObject account_details_list = new TestObject()
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			account_details_list.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='"+label+"']/following-sibling::android.widget.TextView[@text='"+column_value+"']")
		} else {
			account_details_list.addProperty("xpath", ConditionType.EQUALS, "//XCUIElementTypeStaticText[@name='"+label+"']/following-sibling::XCUIElementTypeStaticText[@name='"+column_value+"']")
		}
		Mobile.waitForElementPresent(account_details_list, 5)
		Mobile.verifyElementExist(account_details_list, 5)
		KeywordUtil.logInfo( label+ " amount is verified as " + column_value )
	}

	def static verify_float_details_on_more_details_popup_for_ca(Map companyWiseData, String subheading, String onefloat,  String twofloat, String otherfloat, String totalfloat ){
		verify_sub_heading_of_the_popup_float(subheading)
		verify_one_day_float_on_more_details(companyWiseData, onefloat )
		verify_two_day_float_on_more_details(companyWiseData, twofloat )
		verify_other_float_on_more_details(companyWiseData, otherfloat)
		verify_total_float_of_the_popup(companyWiseData, totalfloat)
	}



	def static verify_closing_ledger_balance(Map companyWiseData,  String closing_ledger_balance) {
		List<Map<String, String>> filteredAccounts = fetch_specific_account_from_excel(companyWiseData)

		Map<String, String> firstAccount = filteredAccounts.get(0)

		List<String> closingValues = firstAccount.findAll { key, value ->
			key.toLowerCase().contains('closing_ledger')
		}.values().toList()

		int li = closingValues.size()

		for (int i =0; i<=li-1; i++) {
			TestObject account_details_list = new TestObject()
			if(GlobalVariable.PLATFORM_NAME == 'Android') {
				account_details_list.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='"+closing_ledger_balance+"']/following-sibling::android.widget.TextView[@text='"+closingValues[i]+"']")
			} else {
				//add
			}
			Mobile.waitForElementPresent(account_details_list, 5)
			Mobile.verifyElementExist(account_details_list, 5)
			KeywordUtil.logInfo( closing_ledger_balance+ " amount is verified as " + closingValues[i] )
		}
	}

	def static verify_closing_available_balance(Map companyWiseData,  String closing_ledger_balance) {
		List<Map<String, String>> filteredAccounts = fetch_specific_account_from_excel(companyWiseData)

		Map<String, String> firstAccount = filteredAccounts.get(0)


		List<String> closingValues = firstAccount.findAll { key, value ->
			key.toLowerCase().contains('closing_available')
		}.values().toList()

		int li = closingValues.size()

		for (int i =0; i<=li-1; i++) {
			TestObject account_details_list = new TestObject()
			if(GlobalVariable.PLATFORM_NAME == 'Android') {
				account_details_list.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='"+closing_ledger_balance+"']/following-sibling::android.widget.TextView[@text='"+closingValues[i]+"']")
			} else {
				//add
			}
			Mobile.waitForElementPresent(account_details_list, 5)
			Mobile.verifyElementExist(account_details_list, 5)
			KeywordUtil.logInfo( closing_ledger_balance+ " amount is verified as " + closingValues[i] )
		}
	}

	def static verify_details_count_in_eod_page(String closing_ledger_balance) {
		AppiumDriver driver = MobileDriverFactory.getDriver()
		List<WebElement> closing_ledger_balance_values

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			closing_ledger_balance_values = driver.findElements(By.xpath("//android.widget.TextView[@text='"+closing_ledger_balance+"']"))
		}
		else {
			//add
		}

		return closing_ledger_balance_values.size()
	}
	def static verify_individual_entry_in_eod_page(String closing_ledger_balance, String currency) {

		int len = verify_details_count_in_eod_page(closing_ledger_balance)

		if (len > 0) {

			for (int i=0; i<=len-1; i++) {
				TestObject account_details_list = new TestObject()
				if(GlobalVariable.PLATFORM_NAME == 'Android') {
					account_details_list.addProperty("xpath", ConditionType.EQUALS, "(//android.widget.TextView[@text='"+closing_ledger_balance+"']/following-sibling::android.widget.TextView[contains(@text, '"+currency+"')])[1]")
				} else {
					//add
				}
				Mobile.waitForElementPresent(account_details_list, 5)
				Mobile.verifyElementExist(account_details_list, 5)
				KeywordUtil.logInfo( closing_ledger_balance+ " amount is verified as " + currency )
			}
		}

		else {
			TestObject account_details_list = new TestObject()
			String value= languageMap.NO_RECORS_FOUND
			if(GlobalVariable.PLATFORM_NAME == 'Android') {
				account_details_list.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='"+value+"']")
				KeywordUtil.logInfo( languageMap.NO_RECORS_FOUND + " text is visible" )
			} else {
				//add
			}
		}
	}

	def static click_on_calender_in_eod_balances(){
		String value= languageMap.PLEASE_SELECT

		TestObject account_details_list = new TestObject()
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			account_details_list.addProperty("xpath", ConditionType.EQUALS, "//android.widget.EditText[@text='"+value+"']/following::android.widget.TextView[1]")
		} else {
			//add
		}
		Mobile.waitForElementPresent(account_details_list, 5)
		Mobile.tap(account_details_list, 5)
		KeywordUtil.logInfo( "The user clicked on select Month field" )
	}

	def static verify_list_of_months_in_dd_eod_balances(){
		LocalDate today = LocalDate.now()
		LocalDate previousMonth = today.withDayOfMonth(1)
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM yyyy")

		List<String> expectedMonths =[]
		List<String> actualMonths = []
		List<WebElement> subList=[]
		for (int i = 0; i < 3; i++) {
			expectedMonths.add(previousMonth.minusMonths(i).format(formatter))
		}

		expectedMonths = expectedMonths.reverse()

		AppiumDriver driver = MobileDriverFactory.getDriver()
		List<WebElement> closing_ledger_balance_values
		String value = languageMap.MONTH

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			closing_ledger_balance_values = driver.findElements(By.xpath("//android.widget.TextView[@text='"+value+"']/ following::android.widget.TextView"))
			subList = closing_ledger_balance_values.subList(1, closing_ledger_balance_values.size())
			actualMonths = subList.collect {
				it.getText().trim()
			}
		}
		else {
			//add
		}

		Assert.assertEquals(actualMonths,expectedMonths)

		return subList
	}

	def static verify_eod_details_for_each_month(Map companyWiseData, String closing_ledger_balance, List<WebElement> months) {
		List<Map<String, String>> filteredAccounts = fetch_specific_account_from_excel(companyWiseData)
		Map<String, String> firstAccount = filteredAccounts.get(0)
		String currency = firstAccount.get('currency')

		for(WebElement mon:months){
			String month_text = mon.getText()
			mon.click()
			click_confirm_button()
			verify_page_header(languageMap.END_OF_DAY_BALANCES)
			verify_month_label_in_eod_page(month_text)
			verify_date_label_in_eod_page(month_text)
			verify_individual_entry_in_eod_page(closing_ledger_balance, currency)
			click_on_back_button_from_eod_pages()
			click_view_eod_page()
		}
	}

	def static verify_month_label_in_eod_page(String fullDate) {
		String[] parts = fullDate.split(" ")
		String shortMonth = parts[0].take(3)
		String year = parts[1]
		String expected_month = "${shortMonth} ${year}"

		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/Android/lbl_eod_month')
		} else {
			//add
		}
		String actual_month = Mobile.getText(testObj, 5)
		Assert.assertEquals(actual_month, expected_month)
		return expected_month
	}

	def static verify_date_label_in_eod_page(String month) {
		AppiumDriver driver = MobileDriverFactory.getDriver()
		List<WebElement> closing_ledger_balance_values =[]
		List<WebElement> sub_list =[]
		List<String> actual_months = []

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			closing_ledger_balance_values = driver.findElements(By.xpath("//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/child::*[1]"))
			sub_list = closing_ledger_balance_values.subList(1, closing_ledger_balance_values.size())
			actual_months = sub_list.collect {
				it.getText().trim()
			}
		}
		else {
			//add
		}
		if(actual_months.size()>0) {
			for(String st: actual_months ) {
				boolean verify_month_text = st.contains(month)
				def sdf = new SimpleDateFormat("dd MMM yyyy")
				sdf.setLenient(false)
				sdf.parse(st)
			}
		}
		else {
			KeywordUtil.logInfo( "No records found text is visible" )
		}
	}

	def static click_on_back_button_from_eod_pages() {

		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/Android/btn_back_eod_balances')
		} else {
			//add
		}
		Mobile.waitForElementPresent(testObj, 2)
		Mobile.tap(testObj, 2)
	}

	def static click_view_eod_page(String value) {
		common_page.click_on_button_as_per_input(value)
	}

	//	def static verify_view_eod_page_button(String page_header) {
	//		common_page.verify_element_as_per_input(page_header)
	//	}

	def static click_confirm_button() {
		TestObject account_details_list = new TestObject()
		String value =languageMap.CONFIRM
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			account_details_list.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='"+value+"']")
		}
		else {
			//add
		}
		Mobile.waitForElementPresent(account_details_list, 2)
		Mobile.tap(account_details_list, 2)
	}

	def static click_individual_details_button() {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			def testObj
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/Android/btn_deposits')
			Mobile.waitForElementPresent(testObj, 2)
			Mobile.tap(testObj, 2)
		} else {
			TestObject to = new TestObject()
			String value =languageMap.DEPOSIT
			to.addProperty("xpath", ConditionType.EQUALS,"(//XCUIElementTypeOther[@name=\"1 ${value} \"])[2]")
			Mobile.waitForElementPresent(to, 2)
			Mobile.tap(to, 2)
		}
	}

	def static click_individual_details_ut(Map companyWiseData) {
		List<Map<String, String>> filteredAccounts = fetch_specific_account_from_excel(companyWiseData)

		Map<String, String> firstAccount = filteredAccounts.get(0)

		String column_value = firstAccount.get('number_of_funds')
		TestObject testObj = new TestObject()
		String value =languageMap.UNIT_TRUST_FUNDS
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj.addProperty("xpath", ConditionType.EQUALS,"")
		} else {
			testObj.addProperty("xpath", ConditionType.EQUALS,"(//XCUIElementTypeOther[@name=\"${column_value} ${value} \"])[2]")
		}
		Mobile.waitForElementPresent(testObj, 2)
		Mobile.tap(testObj, 2)
	}

	def static verify_no_of_deposits() {

		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/Android/btn_deposits')
		} else {
			//add
		}
		Mobile.waitForElementPresent(testObj, 2)
		Mobile.tap(testObj, 2)
	}


	def static verify_deposit_details_page() {

		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/DepositPage/Android/btn_deposits')
		} else {
			//add
		}
		Mobile.waitForElementPresent(testObj, 2)
		Mobile.tap(testObj, 2)
	}

	def static verify_the_deposit_id_for_selected_account1(Map companyWiseData,String column_name) {
		List<Map<String, String>> filteredAccounts = fetch_specific_account_from_excel(companyWiseData)

		Map<String, String> firstAccount = filteredAccounts.get(0)

		String column_value = firstAccount.get(column_name)
		TestObject to = new TestObject()

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			to.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='" + column_value + "']")
			Mobile.waitForElementPresent(to, 10)
			Mobile.verifyElementExist(to, 10)
		} else {
			// iOS Implementation
			AppiumDriver driver = MobileDriverFactory.getDriver()
			// Find all XCUIElementTypeOther with deposit info
			List<WebElement> elements = driver.findElements(By.xpath("//XCUIElementTypeOther[contains(@name, '" + column_value + "')]"))

			boolean found = false
			for (WebElement el : elements) {
				String text = getElementTextSafe(el)
				if (text?.contains(column_value)) {
					found = true
					break
				}
			}

			if (found) {
				KeywordUtil.logInfo("Verified deposit ID '${column_value}' exists in iOS")
			} else {
				KeywordUtil.markFailed("Deposit ID '${column_value}' not found in iOS")
			}
		}
	}
	def static verify_the_deposit_id_for_selected_account(String deposit_id) {
		TestObject to = new TestObject()

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			to.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='" + deposit_id + "']")
			Mobile.waitForElementPresent(to, 10)
			Mobile.verifyElementExist(to, 10)
		} else {
			// iOS Implementation
			AppiumDriver driver = MobileDriverFactory.getDriver()
			// Find all XCUIElementTypeOther with deposit info
			List<WebElement> elements = driver.findElements(By.xpath("//XCUIElementTypeOther[contains(@name, '" + deposit_id + "')]"))

			boolean found = false
			for (WebElement el : elements) {
				String text = getElementTextSafe(el)
				if (text?.contains(deposit_id)) {
					found = true
					break
				}
			}

			if (found) {
				KeywordUtil.logInfo("Verified deposit ID '${deposit_id}' exists in iOS")
			} else {
				KeywordUtil.markFailed("Deposit ID '${deposit_id}' not found in iOS")
			}
		}
	}

	def static verify_the_deposit_principal_amount(String currency_value, String expected_principal_amount) {
		TestObject to = new TestObject()
		String principal_amount = languageMap.PRINCIPAL_AMOUNT

		expected_principal_amount = currency_value + " " + expected_principal_amount

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			to.addProperty("xpath", ConditionType.EQUALS,"//android.widget.TextView[contains(@text,'" + principal_amount + "')]/following-sibling::android.widget.TextView[contains(@text,'" + expected_principal_amount + "')]")
			Mobile.waitForElementPresent(to, 5)
			Mobile.verifyElementExist(to, 5)
			KeywordUtil.logInfo(expected_principal_amount + " amount is verified as " + principal_amount)
		} else {
			// iOS implementation
			AppiumDriver driver = MobileDriverFactory.getDriver()
			// Find elements that contain both principal keyword and expected amount
			List<WebElement> elements = driver.findElements(By.xpath("//XCUIElementTypeOther[contains(@name,'" + principal_amount + "') and contains(@name,'" + expected_principal_amount + "')]"))

			if (elements.isEmpty()) {
				KeywordUtil.markFailed("Principal amount '${expected_principal_amount}' not found in iOS")
			} else {
				boolean matched = false
				for (WebElement el : elements) {
					String text = getElementTextSafe(el)
					if (text?.contains(principal_amount) && text?.contains(expected_principal_amount)) {
						matched = true
						KeywordUtil.logInfo(expected_principal_amount + " amount is verified as " + principal_amount + " in iOS")
						break
					}
				}
				if (!matched) {
					KeywordUtil.markFailed("Principal amount found, but text does not match expected '${expected_principal_amount}'")
				}
			}
		}
	}

	def static verify_the_deposits_maturity_date(String maturity_date_value) {
		TestObject account_available_balance = new TestObject()
		String maturity_date = languageMap.MATURITY_DATE

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			account_available_balance.addProperty("xpath", ConditionType.EQUALS,"//android.widget.TextView[@text='" + maturity_date + "']/following-sibling::android.widget.TextView[@text='" + maturity_date_value + "']")
		} else {
			account_available_balance.addProperty("xpath", ConditionType.EQUALS,"//XCUIElementTypeOther[contains(@name,'" + maturity_date + "') and contains(@name,'" + maturity_date_value + "')]")
		}

		Mobile.takeScreenshot()
		Mobile.waitForElementPresent(account_available_balance, 5)
		Mobile.verifyElementExist(account_available_balance, 2)
		KeywordUtil.logInfo(maturity_date + " is verified as " + maturity_date_value)
	}

	def static verify_individual_details_for_account(Map companyWiseData, String ledger_balance, String available_balance) {
		for(Entry entry : companyWiseData) {

			for(Map<String,String> accounts_map : ((List)entry.getValue())) {

				verify_the_deposit_id_for_selected_account(accounts_map.get("deposit_id"))
				verify_the_account_currency(accounts_map.get("currency"))
				verify_the_deposit_principal_amount(accounts_map.get("currency"), accounts_map.get(ledger_balance))
				verify_the_deposits_maturity_date(accounts_map.get(available_balance))
			}
		}
	}

	def static verify_expand_details(String from_language, String exp_value) {
		TestObject to = new TestObject()

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			to.addProperty("xpath", ConditionType.EQUALS,"//android.widget.TextView[contains(@text,'" + from_language + "')]/following-sibling::android.widget.TextView[contains(@text,'" + exp_value + "')]")
			Mobile.waitForElementPresent(to, 5)
			Mobile.verifyElementExist(to, 5)
			KeywordUtil.logInfo(exp_value + " amount is verified as " + from_language)
		} else {
			AppiumDriver driver = MobileDriverFactory.getDriver()
			// Find elements that contain both principal keyword and expected amount
			List<WebElement> elements = driver.findElements(By.xpath("//XCUIElementTypeOther[contains(@name,'" + from_language + "') and contains(@name,'" + exp_value + "')]"))

			if (elements.isEmpty()) {
				KeywordUtil.markFailed("Principal amount '${exp_value}' not found in iOS")
			} else {
				boolean matched = false
				for (WebElement el : elements) {
					String text = getElementTextSafe(el)
					if (text?.contains(from_language) && text?.contains(exp_value)) {
						matched = true
						KeywordUtil.logInfo(exp_value + " amount is verified as " + from_language + " in iOS")
						break
					}
				}
				if (!matched) {
					KeywordUtil.markFailed("Principal amount found, but text does not match expected '${exp_value}'")
				}
			}
		}
	}

	def static verify_individual_details_for_unit_trust(Map companyWiseData) {
		String avg_cost = languageMap.AVERAGE_COST
		String units = languageMap.UNITS
		String last_closing_nav = languageMap.LAST_CLOSING_NAV
		String estimated_market_value = languageMap.ESTIMATED_MARKET_VALUE

		for(Entry entry : companyWiseData) {

			for(Map<String,String> accounts_map : ((List)entry.getValue())) {

				verify_the_deposit_id_for_selected_account(accounts_map.get("fund_id"))
				verify_expand_details(avg_cost,accounts_map.get("average_cost"))
				verify_expand_details(units,accounts_map.get("units"))
				verify_expand_details(last_closing_nav,accounts_map.get("last_closing_nav"))
				verify_expand_details(estimated_market_value,accounts_map.get("estimated_market_value"))
			}
		}
	}

	/*
	 * click account details to expand it and verify the accounts details
	 */	
	def static expand_deposit_details(String id_no) {
		TestObject account_details = new TestObject()

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			account_details.addProperty("xpath", ConditionType.EQUALS,"//android.widget.TextView[contains(@text,'" + id_no + "')]/following-sibling::*[1]")
		} else {
			// iOS: find the element that contains and tap it
			account_details.addProperty("xpath", ConditionType.EQUALS,"//XCUIElementTypeOther[contains(@name,'" + id_no + "')]")
		}

		Mobile.waitForElementPresent(account_details, 5)
		Mobile.tap(account_details, 5)
		KeywordUtil.logInfo("Tapped on deposit/account number: " + id_no)
	}

	def static select_specific_deposit_for_validation(Map companyWiseData) {
		for(Entry entry : companyWiseData) {

			List lis = (List)entry.getValue()
			String ac

			for(Map<String,String> accounts_map : lis) {
				Mobile.delay(5)
				String mp = accounts_map.get("verify_view_details")
				if (mp == "Yes") {
					ac = accounts_map.get('deposit_id')

					Mobile.delay(5)
					expand_deposit_details(ac)
					break
				}
			}
		}
	}

	def static select_specific_ut_for_validation(Map companyWiseData) {
		for(Entry entry : companyWiseData) {

			List lis = (List)entry.getValue()
			String ac

			for(Map<String,String> accounts_map : lis) {
				Mobile.delay(5)
				String mp = accounts_map.get("verify_view_details")
				if (mp == "Yes") {
					ac = accounts_map.get('fund_id')

					Mobile.delay(5)
					expand_deposit_details(ac)
					break
				}
			}
		}
	}

	def static verify_next_page_button() {

		AppiumDriver driver = MobileDriverFactory.getDriver()

		WebElement element = driver.findElement(By.id("//android.widget.ScrollView/following-sibling::android.view.ViewGroup[2]"));

		if(element.isDisplayed() && element.isEnabled()) {

			return true
		}

		return false
	}

	def static click_on_next_page_button(String maturity_date_value) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/InvestmentPage/Android/btn_pagination_next')
		} else {
			//add
		}
		Mobile.waitForElementPresent(testObj, 2)
		Mobile.tap(testObj, 2)
	}

	def static verify_individual_ut_details_for_account(Map companyWiseData) {
		for (Entry entry : companyWiseData.entrySet()) {

			List<Map<String, String>> accountsList = (List) entry.getValue()
			int currentPage = 1
			boolean hasNextPage = true
			int count =0

			while (hasNextPage) {
				for (Map<String, String> accounts_map : accountsList) {
					verify_the_deposit_id_for_selected_account(accounts_map.get("deposit_id"))
					verify_the_account_currency(accounts_map.get("currency"))
					verify_the_deposit_principal_amount(accounts_map.get("currency"), accounts_map.get("ledger_balance"))
					verify_the_deposits_maturity_date(accounts_map.get("available_balance"))
					count++
				}

				hasNextPage = verify_next_page_button()
				if (hasNextPage) {
					click_on_next_page_button()
				}

				currentPage++
			}
		}
	}

	def static verify_UT_account_details(Map companyWiseData) {

		AppiumDriver driver = MobileDriverFactory.getDriver()

		List<WebElement> elements = driver.findElements(By.id("//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup"))

		for(int i=0; i<elements.size()-1; i++) {
		}
	}



	def static verify_unit_trust_fund_name(int i, String account_name) {

		TestObject account_available_balance = new TestObject()
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			account_available_balance.addProperty("xpath",ConditionType.EQUALS,"//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup["+(i+1)+"]/android.widget.TextView[text()='"+account_name+"']")
		}
		else {
			//add
		}

		Mobile.waitForElementPresent(account_available_balance, 5)
		Mobile.verifyElementExist(account_available_balance, 2)
		KeywordUtil.logInfo( account_name +" value is verified")
	}

	def static verify_unit_trust_fund_average_cost(int i, String average_cost) {

		TestObject account_available_balance = new TestObject()
		String average_label = languageMap.AVERAGE_COST
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			account_available_balance.addProperty("xpath",ConditionType.EQUALS,"//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup["+(i+1)+"]/android.widget.TextView[text()='"+average_label+"']/android.widget.TextView")
		}
		else {
			//add
		}
		Mobile.waitForElementPresent(account_available_balance, 5)
		String actual  = Mobile.getText(account_available_balance, 2)
		Mobile.verifyMatch(actual, average_cost, false)
		KeywordUtil.logInfo( average_cost +" value is verified")
	}

	def static verify_unit_trust_fund_units(int i, String units) {

		TestObject account_available_balance = new TestObject()
		String units_label = languageMap.UNITS
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			account_available_balance.addProperty("xpath",ConditionType.EQUALS,"//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup["+(i+1)+"]/android.widget.TextView[text()='"+units_label+"']/android.widget.TextView")
		}
		else {
			//add
		}
		Mobile.waitForElementPresent(account_available_balance, 5)
		String actual  = Mobile.getText(account_available_balance, 2)
		Mobile.verifyMatch(actual, units, false)
		KeywordUtil.logInfo( units_label +" value is verified as " + units )
	}

	def static verify_unit_trust_fund_last_closing_dav(int i, String last_closing_nav) {

		TestObject account_available_balance = new TestObject()
		String units_label = languageMap.LAST_CLOSING_NAV
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			account_available_balance.addProperty("xpath",ConditionType.EQUALS,"//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup["+(i+1)+"]/android.widget.TextView[text()='"+units_label+"']/android.widget.TextView")
		}
		else {
			//add
		}
		Mobile.waitForElementPresent(account_available_balance, 5)
		String actual  = Mobile.getText(account_available_balance, 2)
		Mobile.verifyMatch(actual, last_closing_nav, false)
		KeywordUtil.logInfo( units_label +" value is verified as " + last_closing_nav )
	}

	def static verify_unit_trust_fund_estimated_market_value(int i, String estimated_value) {

		TestObject account_available_balance = new TestObject()
		String units_label = languageMap.ESTIMATED_MARKET_VALUE
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			account_available_balance.addProperty("xpath",ConditionType.EQUALS,"//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup["+(i+1)+"]/android.widget.TextView[text()='"+units_label+"']/android.widget.TextView")
		}
		else {
			//add
		}
		Mobile.waitForElementPresent(account_available_balance, 5)
		String actual  = Mobile.getText(account_available_balance, 2)
		Mobile.verifyMatch(actual, estimated_value, false)
		KeywordUtil.logInfo( units_label +" value is verified as " + estimated_value )
	}

	def static verify_unit_trust_fund_details(int i, String label, String estimated_value) {

		TestObject account_available_balance = new TestObject()
		//		String units_label = languageMap.ESTIMATED_MARKET_VALUE
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			account_available_balance.addProperty("xpath",ConditionType.EQUALS,"//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup["+(i+1)+"]/android.widget.TextView[text()='"+label+"']/android.widget.TextView")
		}
		else {
			//add
		}
		Mobile.waitForElementPresent(account_available_balance, 5)
		String actual  = Mobile.getText(account_available_balance, 2)
		Mobile.verifyMatch(actual, estimated_value, false)
		KeywordUtil.logInfo( label +" value is verified as " + estimated_value )
	}

	def static get_no_of_search_results_for_open_tagging(Map companyWiseData, String search_value) {
		Boolean hasNextPage = true
		int count = 0
		List<String> ac_numbers = get_account_numbers_for_search_string(companyWiseData, search_value)

		while (hasNextPage && count < ac_numbers.size()) {
			String account_number = ac_numbers[count]
			boolean found = false
			int maxSwipes = 5
			int swipesDone = 0

			while (!found && swipesDone < maxSwipes) {
				TestObject account_available_balance = new TestObject()
				if (GlobalVariable.PLATFORM_NAME == 'Android') {
					account_available_balance.addProperty("xpath", ConditionType.EQUALS,
							"//android.widget.TextView[contains(@text,'" + search_value + "')]/following-sibling::android.widget.TextView[contains(@text,'" + account_number + "')]")
				} else {
					// Add iOS equivalent if needed
				}

				try {
					if (Mobile.waitForElementPresent(account_available_balance, 3)) {
						found = true
						println "Found account number: ${account_number}"
					} else {
						SwipeUtil.swipeUpInViewGroup(null)
						Mobile.delay(1)
						swipesDone++
					}
				} catch (StaleElementReferenceException e) {
					println "Stale element reference exception occurred. Retrying swipe..."
					SwipeUtil.swipeUpInViewGroup()
					Mobile.delay(1)
					swipesDone++
				}
			}

			if (!found) {
				hasNextPage = verify_next_page_button()
				if (hasNextPage) {
					click_on_next_page_button()
					Mobile.delay(2)
				} else {
					println "Account number not found: ${account_number}"
				}
			}

			count++
		}

		return count
	}

	def static get_account_numbers_for_search_string(Map companyWiseData, String ac) {

		List<String> account_numbers = []
		for(Entry entry : companyWiseData) {

			List lis = (List)entry.getValue()

			for(Map<String,String> accounts_map : lis) {

				String account_name=accounts_map.get('account_name')

				if(account_name.contains(ac)) {

					String ac_no = accounts_map.get('account_no')

					account_numbers.add(ac_no)
				}
			}
		}
		return account_numbers
	}

	//verify currency dd present
	def static verify_currency_dd_present(String sub_module) {
		String currency = languageMap.CURRENCY
		TestObject to = new TestObject()
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			to.addProperty("xpath",ConditionType.EQUALS,"//android.widget.TextView[@text='${sub_module}']/following::android.widget.TextView[contains(@text,'${currency}:')][2]")
		} else {
			to.addProperty("xpath",ConditionType.EQUALS,"//XCUIElementTypeOther[@name='${sub_module}']/following::XCUIElementTypeOther[contains(@name,'${currency}:')][2]")
		}
		Mobile.waitForElementPresent(to, 5)
		Mobile.verifyElementExist(to, 2, FailureHandling.OPTIONAL)
	}
	//verify currency
	def static verify_currency(String expectedCurrency) {
		String currency = languageMap.CURRENCY
		TestObject to = new TestObject()
		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			to.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[contains(@text,'${currency}:') and contains(@text,'${expectedCurrency}')]")
		} else {
			to.addProperty("xpath", ConditionType.EQUALS, "//XCUIElementTypeOther[contains(@name,'${currency}:') and contains(@name,'${expectedCurrency}')]")
		}

		Mobile.waitForElementPresent(to, 5)
		Mobile.verifyElementExist(to, 2, FailureHandling.OPTIONAL)
		KeywordUtil.logInfo("Verified that currency is set to: " + expectedCurrency)
	}
	//click currency dd
	def static click_currency_dropdown(String sub_module) {
		String currency = languageMap.CURRENCY
		TestObject to = new TestObject()
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			to.addProperty("xpath",ConditionType.EQUALS,"//android.widget.TextView[@text='${sub_module}']/following::android.widget.TextView[contains(@text,'${currency}:')][2]")
		} else {
			to.addProperty("xpath",ConditionType.EQUALS,"//XCUIElementTypeOther[@name='${sub_module}']/following::XCUIElementTypeOther[contains(@name,'${currency}:')][2]")
		}
		Mobile.tap(to, 0)
	}
	//select currency
	def static select_currency(String currency, String country) {
		TestObject to = new TestObject()
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			to.addProperty("xpath",ConditionType.EQUALS,"//android.widget.TextView[@text='${currency} - ${country} 󰐽']")
		} else {
			to.addProperty("xpath",ConditionType.EQUALS,"//XCUIElementTypeOther[@name='${currency} - ${country} 󰐽']")
		}
		Mobile.tap(to, 0)
	}
	//click apply
	def static click_apply() {
		String apply = languageMap.APPLY
		TestObject to = new TestObject()
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			to.addProperty("xpath",ConditionType.EQUALS,"(//android.widget.TextView[@text='${apply}'])[1]")
		} else {
			to.addProperty("xpath",ConditionType.EQUALS,"(//XCUIElementTypeOther[@name='${apply}'])[1]")
		}
		Mobile.tap(to, 0)
	}
	//verify outstanding balance with new currency
	def static verify_acc_details_with_currency(Map companyWiseData, String column_name, String notation1, String currency) {
		List<Map<String, String>> filteredAccounts = fetch_specific_account_from_excel(companyWiseData)
		Map<String, String> firstAccount = filteredAccounts.get(0)
		String column_value = firstAccount.get(column_name)
		TestObject to = new TestObject()

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			to.addProperty("xpath",ConditionType.EQUALS,"(//android.widget.TextView[@text='${notation1}']/following::android.widget.TextView[contains(@text, '${currency} ${column_value}')])[1]")
		} else {
			to.addProperty("xpath",ConditionType.EQUALS,"(//XCUIElementTypeStaticText[@name='${notation1}']/following::XCUIElementTypeStaticText[contains(@name, '${currency} ${column_value}')])[1]")
		}
		Mobile.waitForElementPresent(to, 5)
		Mobile.verifyElementExist(to, 5)
		KeywordUtil.logInfo( notation1 + " amount is verified as " + currency + column_value )
	}






	////-----------------------------------------------------------------------------------------////
	//Added -  08 October 2025

	def static get_company_names(Map companyWiseData) {
		List<String> company_names = []

		for (Entry entry : companyWiseData.entrySet()) {
			String company_name = entry.getKey()
			company_names.add(company_name)
		}
		return company_names.size()
	}

	def static verify_pagination_field_present(int count) {
		Mobile.delay(10)

		TestObject pagination_field = new TestObject()
		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			pagination_field.addProperty("xpath", ConditionType.EQUALS,"//android.widget.TextView[@text='/']/following-sibling::android.widget.TextView")
		} else {
			pagination_field.addProperty("xpath", ConditionType.EQUALS,"//XCUIElementTypeStaticText[@name='/']/following-sibling::XCUIElementTypeStaticText")
		}

		String actualText = Mobile.getText(pagination_field, 2)

		if (count <= 10) {
			Mobile.verifyMatch(actualText, '1', false)
			Mobile.takeScreenshot()
		} else {
			Mobile.verifyNotMatch(actualText, '1', false)
			Mobile.takeScreenshot()
		}
	}

	def static verify_pagination_content(int count) {
		AppiumDriver driver = MobileDriverFactory.getDriver()

		List<WebElement> first_list
		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			first_list = driver.findElements(By.xpath("//android.widget.ScrollView//android.widget.TextView"))
		} else {
			first_list = driver.findElements(By.xpath("//XCUIElementTypeScrollView/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[@name and @accessible='true']"))
		}

		int first_list_size = first_list.size()

		if (first_list_size == 10 && count > 10) {
			KeywordUtil.logInfo("Pagination is verified")
			Mobile.takeScreenshot()
		} else if (first_list_size < 10 && count > 10) {
			int max_swipes = (10 / first_list_size)
			int swipeCount = 0

			while (swipeCount < max_swipes) {
				SwipeUtil.swipeUpInViewGroup()
				swipeCount++
				Mobile.delay(2)

				List<WebElement> second_list
				if (GlobalVariable.PLATFORM_NAME == 'Android') {
					second_list = driver.findElements(By.xpath("//android.widget.ScrollView//android.widget.TextView"))
				} else {
					second_list = driver.findElements(By.xpath("//XCUIElementTypeScrollView/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[@name and @accessible='true']"))
				}

				// Extract their visible text
				List<String> list_string_1 = first_list.collect { it.getText().trim() }
				List<String> list_string_2 = second_list.collect { it.getText().trim() }

				Assert.assertNotEquals(list_string_1, list_string_2, "Pagination is verified")
				Mobile.takeScreenshot()
			}
		} else {
			KeywordUtil.logInfo("The company list does not have pagination")
			Mobile.takeScreenshot()
		}
	}

	def static verify_last_page_of_pagination_for_company_list(Map companyWiseData, int count) {
		int no_of_pages = count.intdiv(10)

		if (no_of_pages > 0) {
			TestObject pagination_field = new TestObject()
			if (GlobalVariable.PLATFORM_NAME == 'Android') {
				pagination_field.addProperty("xpath", ConditionType.EQUALS,"//android.widget.TextView[@text='/']/following-sibling::android.widget.TextView")
			} else {
				pagination_field.addProperty("xpath", ConditionType.EQUALS,"//XCUIElementTypeStaticText[@name='/']/following-sibling::XCUIElementTypeStaticText[1]")
			}

			int last_page_count = Mobile.getText(pagination_field, 2).toInteger()
			int right_arrow_count = 0

			while (right_arrow_count < last_page_count) {
				TestObject right_arrow_field = new TestObject()
				if (GlobalVariable.PLATFORM_NAME == 'Android') {
					right_arrow_field.addProperty("xpath", ConditionType.EQUALS,"//android.widget.TextView[@text='/']/following-sibling::android.view.ViewGroup/android.widget.TextView")
				} else {
					right_arrow_field.addProperty("xpath", ConditionType.EQUALS,"//XCUIElementTypeStaticText[@name='/']/ancestor::XCUIElementTypeOther[1]/following-sibling::XCUIElementTypeOther[contains(@name,'')]")
				}
				Mobile.tap(right_arrow_field, 0)
				right_arrow_count++
			}

			verify_last_page_company_name(companyWiseData)
			KeywordUtil.logInfo("The company list pagination is verified")
			Mobile.takeScreenshot()
		} else {
			KeywordUtil.logInfo("The company list does not have pagination")
			Mobile.takeScreenshot()
		}
	}

	def static verify_first_page_of_pagination_for_company_list(Map companyWiseData) {
		int left_pagination = get_left_pagination_value()
		int right_pagination = get_right_pagination_value()

		if (left_pagination == right_pagination && left_pagination != 1) {
			int left_arrow_count = 1

			while (left_arrow_count < right_pagination) {
				TestObject left_arrow_field = new TestObject()
				if (GlobalVariable.PLATFORM_NAME == 'Android') {
					left_arrow_field.addProperty("xpath", ConditionType.EQUALS,"(//android.widget.TextView[@text='/']/preceding::android.widget.TextView[@text=''])[2]")
				} else {
					left_arrow_field.addProperty("xpath", ConditionType.EQUALS,"//XCUIElementTypeStaticText[@name='/']/ancestor::XCUIElementTypeOther[1]/preceding-sibling::XCUIElementTypeOther[contains(@name,'')]")
				}
				Mobile.tap(left_arrow_field, 0)
				left_arrow_count++
			}

			verify_first_page_company_name(companyWiseData)
			KeywordUtil.logInfo("The company list pagination is verified")
			Mobile.takeScreenshot()
		} else {
			KeywordUtil.logInfo("The company list does not have pagination")
			Mobile.takeScreenshot()
		}
	}

	def static get_left_pagination_value() {
		int left_pagination_value = 0
		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			String left_pagination = Mobile.getText(findTestObject('Object Repository/cfo_mobile/Account_Management/SelectCompanyPage/Android/lbl_left_pagination'), 5)
			left_pagination_value = left_pagination.toInteger()
		} else {
			String left_pagination = Mobile.getText(findTestObject('Object Repository/cfo_mobile/Account_Management/SelectCompanyPage/iOS/lbl_left_pagination'), 5)
			left_pagination_value = left_pagination.toInteger()
		}
		return left_pagination_value
	}

	def static get_right_pagination_value() {
		int right_pagination_value = 0
		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/Account_Management/SelectCompanyPage/Android/lbl_right_pagination'),GlobalVariable.DEFAULT_TIMEOUT)
			String right_pagination = Mobile.getText(findTestObject('Object Repository/cfo_mobile/Account_Management/SelectCompanyPage/Android/lbl_right_pagination'), 0)
			right_pagination_value = right_pagination.toInteger()
		} else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/Account_Management/SelectCompanyPage/iOS/lbl_right_pagination'),GlobalVariable.DEFAULT_TIMEOUT)
			String right_pagination = Mobile.getText(findTestObject('Object Repository/cfo_mobile/Account_Management/SelectCompanyPage/iOS/lbl_right_pagination'), 0)
			right_pagination_value = right_pagination.toInteger()
		}
		return right_pagination_value
	}

	//check try catch
	def static verify_first_page_company_name(Map companyWiseData) {
		TestObject pagination_field = new TestObject()
		String expected_company_name = companyWiseData.keySet().first()
		String actual_company_name = ''

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			pagination_field.addProperty("xpath", ConditionType.EQUALS,"(//android.widget.ScrollView//android.widget.TextView)[2]")
		} else {
			pagination_field.addProperty("xpath", ConditionType.EQUALS,"(//XCUIElementTypeScrollView/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[@name and @accessible='true'])[2]")
		}

		try {
			actual_company_name = Mobile.getText(pagination_field, 2)
			Mobile.verifyMatch(actual_company_name, expected_company_name, false)
			KeywordUtil.logInfo(actual_company_name)
			KeywordUtil.logInfo(expected_company_name)
			Mobile.takeScreenshot()
		} catch (StaleElementReferenceException e) {
			actual_company_name = Mobile.getText(pagination_field, 2)
			Mobile.verifyMatch(actual_company_name, expected_company_name, false)
			KeywordUtil.logInfo(actual_company_name)
			KeywordUtil.logInfo(expected_company_name)
			KeywordUtil.logInfo("The value from the last page has been verified")
			Mobile.takeScreenshot()
		}
	}

	//check try catch
	def static verify_last_page_company_name(Map companyWiseData) {
		AppiumDriver driver = MobileDriverFactory.getDriver()
		List<WebElement> elements

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			elements = driver.findElements(By.xpath("//android.widget.ScrollView//android.widget.TextView"))
		} else {
			elements = driver.findElements(By.xpath("//XCUIElementTypeScrollView/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[@name and @accessible='true']"))
		}

		String actual_company_name = lastpage_test_object()
		String expected_company_name = companyWiseData.keySet().last()

		try {
			Mobile.verifyMatch(actual_company_name, expected_company_name, false)
			KeywordUtil.logInfo(actual_company_name)
			KeywordUtil.logInfo(expected_company_name)
			KeywordUtil.logInfo("The value from the last page has been verified")
			Mobile.takeScreenshot()
		} catch (StaleElementReferenceException e) {
			actual_company_name = lastpage_test_object()
			Mobile.verifyMatch(actual_company_name, expected_company_name, false)
			KeywordUtil.logInfo(actual_company_name)
			KeywordUtil.logInfo(expected_company_name)
			KeywordUtil.logInfo("The value from the last page has been verified")
			Mobile.takeScreenshot()
		}
	}

	def static String lastpage_test_object() {
		AppiumDriver driver = MobileDriverFactory.getDriver()
		List<WebElement> elements

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			elements = driver.findElements(By.xpath("//android.widget.ScrollView//android.widget.TextView"))
		} else {
			elements = driver.findElements(By.xpath("//XCUIElementTypeScrollView/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[@name and @accessible='true']"))
		}

		String actual_company_name = elements.get(elements.size() - 1).getText()
		return actual_company_name
	}


	////-----------------------------------------------------------------------------------------////
	//Added -  09 October 2025

	def static verify_pagination_content_for_child_companies(Map companyWiseData, int total_count_from_excel, String column_name) {
		common_page.verify_pagination_content(companyWiseData, total_count_from_excel, column_name)
	}

	def static verify_pagination_field_for_child_companies(int total_count_from_excel) {
		common_page.verify_pagination_field(total_count_from_excel)
	}

	def static verify_left_and_right_arrows_of_pagination_of_company_list(Map companyWiseData, int count, String column_name) {
		if(count > 10) {
			common_page.verify_right_arrow_in_pagination_field(companyWiseData, count, column_name)
			common_page.verify_left_arrow_in_pagination_field(count)
		}
		else {

			KeywordUtil.logInfo("The child company list does not have pagination")
			Mobile.takeScreenshot()
		}
	}



	////-----------------------------------------------------------------------------------------////
	//Added -  13 October 2025

	def static select_account_type(String account_field, String account_type) {

		SwipeUtil.swipeDownInViewGroup()

		SwipeUtil.swipeDown()

		SwipeUtil.swipeDownInViewGroup()

		click_on_account_type_field(account_field)

		common_page.click_on_button_as_per_input(account_type)

		KeywordUtil.logInfo("The account type options has been clicked")
		Mobile.takeScreenshot()
	}


	def static click_on_account_type_field(String account_type) {
		TestObject account_type_options = new TestObject()

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			account_type_options.addProperty("xpath", ConditionType.EQUALS,"//android.widget.TextView[contains(@text,'"+account_type+"')]")
		} else {
			account_type_options.addProperty("xpath", ConditionType.EQUALS,"//XCUIElementTypeTextField/preceding::XCUIElementTypeOther[contains(@name,'${account_type}')]")
		}

		println account_type
		Mobile.tap(account_type_options, 5)

		KeywordUtil.logInfo("The account type options has been clicked")
		Mobile.takeScreenshot()
	}

	def static verify_company_master_account_details(Map companyWiseData, String ledger_balance, String available_balance, String notation1, String notation2) {
		for(Entry entry : companyWiseData) {

			expand_company(entry.getKey())
			for(Map<String,String> accounts_map : ((List)entry.getValue())) {

				verify_the_accountname(accounts_map.get("master_account_name"))
				verify_the_account_currency(accounts_map.get("currency"))
				verify_the_first_detail_as_per_product(accounts_map.get(ledger_balance), notation1)
				verify_the_second_detail_as_per_product(accounts_map.get(available_balance), notation2)
			}
			click_close_account_details()
		}
	}

	def static verify_company_master_account_details_open_tagging_company_selection(Map companyWiseData, String company_click, String ledger_balance_excel, String available_balance_excel, String notation1, String notation2) {
		for(Entry entry : companyWiseData) {

			click_company_dd(company_click)

			select_company_name_from_dropdown(entry.getKey())

			for(Map<String,String> accounts_map : ((List)entry.getValue())) {
				verify_the_accountname(accounts_map.get("master_account_name"))
				verify_the_account_currency(accounts_map.get("currency"))
				verify_the_first_detail_as_per_product(accounts_map.get(ledger_balance_excel), notation1)
				verify_the_second_detail_as_per_product(accounts_map.get(available_balance_excel), notation2)
			}
		}
	}

	//			def static verify_expand_detail(Map companyWisedata, String label, exp_currency) {
	//				common_page.verify_account_details_for_specific_account(companyWisedata, label, exp_currency)
	//			}
}

