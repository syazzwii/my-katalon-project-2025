package com.mb.convergence.cfo.mobile.accountmanagement

import java.util.Map.Entry

import org.openqa.selenium.By
import org.openqa.selenium.WebElement

import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import com.mb.convergence.cfo.mobile.CommonFunction as common_page
import com.mb.convergence.util.DataUtils

import internal.GlobalVariable
import io.appium.java_client.AppiumDriver

public class MasterAccountDetailsPage {

	static Map languageMap = DataUtils.loadLanguageData()

	def static click_on_accounts_button(int total_count, String account, String accounts) {
		String accounts_xpath = ''
		if(total_count >0 ) {
			accounts_xpath  = total_count + ' ' + accounts
		}
		else {
			accounts_xpath  = total_count + ' ' + account
		}
		TestObject to = new TestObject()
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			to.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='"+accounts_xpath+"']")
		} else {
			to.addProperty("xpath", ConditionType.EQUALS, "(//XCUIElementTypeOther[@name='${accounts_xpath} '])[2]")
		}
		Mobile.tap(to, 2)
		KeywordUtil.logInfo(accounts + " is clicked by user" )
	}

	def static verify_page_header(String page_header) {
		common_page.verify_page_header(page_header)
	}

	def static verify_accounts_button(int total_count, String account, String accounts) {
		String accounts_xpath = ''

		if(total_count >0 ) {
			accounts_xpath  = total_count + ' ' + accounts
		}
		else {
			accounts_xpath  = total_count + ' ' + account
		}
		TestObject to = new TestObject()
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			to.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='"+accounts_xpath+"']")
		} else {
			to.addProperty("xpath", ConditionType.EQUALS, "(//XCUIElementTypeOther[@name='${accounts_xpath} '])[2]")
		}
		Mobile.verifyElementExist(to, 2)
		KeywordUtil.logInfo(accounts + " button is verified by user" )
	}



	////-----------------------------------------------------------------------------------------////
	//Added -  14 October 2025

	def static verify_master_account_details(Map companyWiseData) {
		String no_of_accounts = languageMap.NO_OF_ACCOUNTS
		String total_facility_limit = languageMap.TOTAL_FACILITY_LIMIT
		String total_outstanding_balance = languageMap.TOTAL_OUTSTANDING_BALANCE

		for(Entry entry : companyWiseData) {
			for(Map<String,String> accounts_map : ((List)entry.getValue())) {
				verify_the_account_currency(accounts_map.get("currency"))
				verify_expand_details(no_of_accounts,accounts_map.get("no_of_accounts"))
				verify_expand_details(total_facility_limit,accounts_map.get("total_facility_limit_t_1"))
				verify_expand_details(total_outstanding_balance,accounts_map.get("total_outstanding_balance_t_1"))
			}
		}
	}

	def static select_specific_master_account_for_validation(Map companyWiseData) {
		for(Entry entry : companyWiseData) {

			List lis = (List)entry.getValue()
			int lis_size = lis.size()
			String ac
			Mobile.delay(5)

			for(Map<String,String> accounts_map : lis) {

				String mp = accounts_map.get("verify_view_details")

				if (mp == "Yes") {
					ac = accounts_map.get('master_account_no')
					expand_account_details(ac)
					return ac
					break
				}
			}
		}
	}

	def static verify_master_account_name_for_specific_account(Map companyWiseData) {
		List<Map<String, String>> filteredAccounts = fetch_specific_account_from_excel(companyWiseData)

		Map<String, String> firstAccount = filteredAccounts.get(0)

		String column_value = firstAccount.get('master_account_name')

		TestObject account_names = new TestObject()

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			account_names.addProperty("xpath",ConditionType.EQUALS, "//android.widget.TextView[@text='"+column_value+"']")
		} else {
			account_names.addProperty("xpath",ConditionType.EQUALS, "//XCUIElementTypeStaticText[@name='"+column_value+"']")
		}
		Mobile.waitForElementPresent(account_names, 10)
		Mobile.verifyElementExist(account_names, 10)
	}

	def static verify_master_account_number_for_specific_account(Map companyWiseData) {
		List<Map<String, String>> filteredAccounts = fetch_specific_account_from_excel(companyWiseData)

		Map<String, String> firstAccount = filteredAccounts.get(0)

		String column_value = firstAccount.get('master_account_no')

		TestObject account_number = new TestObject()

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			account_number.addProperty("xpath",ConditionType.EQUALS,"//android.widget.TextView[contains(@text,'"+column_value+"')]")
		} else {
			account_number.addProperty("xpath",ConditionType.EQUALS,"//XCUIElementTypeStaticText[contains(@name,'"+column_value+"')]")
		}
		Mobile.waitForElementPresent(account_number, GlobalVariable.DEFAULT_TIMEOUT)
		Mobile.verifyElementExist(account_number, GlobalVariable.DEFAULT_TIMEOUT)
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

	def static verify_expand_detail(Map companyWisedata, String label, exp_currency) {
		common_page.verify_account_details_for_specific_account(companyWisedata, label, exp_currency)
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
}
