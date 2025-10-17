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

import internal.GlobalVariable
import io.appium.java_client.AppiumDriver
import com.mb.convergence.util.DataUtils
import com.mb.convergence.cfo.mobile.SwipeUtil


////-----------------------------------------------------------------------------------------////
//Added -  16 October 2025


public class Sub_BlocksPage {

	static Map languageMap = DataUtils.loadLanguageData()

	def static verify_pagination_content_for_sub_blocks(Map companyWiseData, int total_count_from_excel, String column_name) {
		common_page.verify_pagination_content_for_individual_details(companyWiseData, total_count_from_excel, column_name)
	}

	def static verify_pagination_field_for_sub_blocks(int total_count_from_excel) {
		common_page.verify_pagination_field(total_count_from_excel)
	}

	def static verify_left_and_right_arrows_of_pagination_of_sub_blocks(Map companyWiseData, int total_count_from_excel, String column_name) {
		if(total_count_from_excel > 10) {
			common_page.verify_right_arrow_in_pagination_field(companyWiseData, total_count_from_excel, column_name)
			common_page.verify_left_arrow_in_pagination_field(total_count_from_excel)
		}
		else {
			KeywordUtil.logInfo("The child company list does not have pagination")
			Mobile.takeScreenshot()
		}
	}

	def static get_total_sub_blocks_for_account(Map companyWisedata, String column_name) {
		common_page.get_individual_count_for_accounts(companyWisedata, column_name)
	}

	def static select_specific_sub_blocks_for_validation(Map companyWiseData) {
		for(Entry entry : companyWiseData) {

			List lis = (List)entry.getValue()
			int lis_size = lis.size()
			String ac
			Mobile.delay(5)

			for(Map<String,String> accounts_map : lis) {

				String mp = accounts_map.get("verify_view_details")

				if (mp == "Yes") {
					ac = accounts_map.get('sub_block_name')
					expand_account_details(ac)
					return ac
					break
				}
			}
		}
	}

	def static verify_page_header(String page_header) {
		common_page.verify_page_header(page_header)
	}

	def static expand_account_details(String id_no) {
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

	//	def static expand_account_details(String account_no) {
	//		TestObject account_details = new TestObject()
	//		if(GlobalVariable.PLATFORM_NAME == 'Android') {
	//			account_details.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[contains(@text,'"+account_no+"')]/preceding-sibling::*[1]")
	//			Mobile.waitForElementPresent(account_details, 5)
	//			Mobile.tap(account_details, 5)
	//		} else {
	//			Mobile.delay(2)
	//			AppiumDriver driver = MobileDriverFactory.getDriver()
	//			List<WebElement> account_name = driver.findElements(By.xpath("//XCUIElementTypeOther[@accessible='true' and contains(@name,'" + account_no + "')]"))
	//
	//			boolean clicked = false
	//			for (WebElement el : account_name) {
	//				String text = el.getAttribute("name")
	//				if (text != null && text.contains(account_no)) {
	//					el.click()
	//					KeywordUtil.logInfo("Tapped acc no: " + text)
	//					clicked = true
	//					break
	//				}
	//			}
	//
	//			if (!clicked) {
	//				KeywordUtil.markFailed("Acc number: '" + account_no + "' not found or clickable on iOS")
	//			}
	//		}
	//	}

	def static verify_the_account_currency(String accountcurrency) {
		TestObject account_currency = new TestObject()
		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			account_currency.addProperty("xpath", ConditionType.EQUALS,"//android.widget.TextView[contains(@text,'" + accountcurrency + "')]")
		} else {
			account_currency.addProperty("xpath", ConditionType.EQUALS,"//XCUIElementTypeOther[contains(@name,'" + accountcurrency + "')]")
		}
		Mobile.waitForElementPresent(account_currency, 5)
		Mobile.verifyElementExist(account_currency, 5)
		KeywordUtil.logInfo("Currency is verified as " + accountcurrency)
	}

	def static verify_expand_detail(Map companyWisedata, String label, exp_currency) {
		common_page.verify_account_details_for_specific_account(companyWisedata, label, exp_currency)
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

	def static verify_account_number(String accountNumber) {
		TestObject account_currency = new TestObject()
		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			account_currency.addProperty("xpath", ConditionType.EQUALS,"//android.widget.TextView[contains(@text,'" + accountNumber + "')]")
		} else {
			account_currency.addProperty("xpath", ConditionType.EQUALS,"//XCUIElementTypeOther[contains(@name,'" + accountNumber + "')]")
		}
		Mobile.waitForElementPresent(account_currency, 5)
		Mobile.verifyElementExist(account_currency, 5)

		KeywordUtil.logInfo("Account number is verified as " + accountNumber)
	}


	def static verify_account_details(Map companyWiseData) {
		String financed_amount = languageMap.FINANCED_AMOUNT
		String outstanding_balance = languageMap.OUTSTANDING_BALANCE

		int accountIndex = 1

		for(Entry entry : companyWiseData) {
			for(Map<String,String> accounts_map : ((List)entry.getValue())) {

				KeywordUtil.logInfo("Verifying Account " + accountIndex + " - " + accounts_map.get("account_number"))
				SwipeUtil.swipeUpInViewGroup()
				verify_account_number(accounts_map.get("account_number"))
				verify_the_account_currency(accounts_map.get("currency"))
				verify_expand_details(financed_amount,accounts_map.get("financed_amount"))
				verify_expand_details(outstanding_balance,accounts_map.get("outstanding_balance"))

				accountIndex++
			}
		}
	}
}

