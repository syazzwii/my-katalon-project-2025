package com.mb.convergence.cfo.mobile

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import java.text.DecimalFormat
import java.util.Map.Entry

import org.openqa.selenium.By
import org.openqa.selenium.WebElement
import org.testng.Assert

import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil

import internal.GlobalVariable
import io.appium.java_client.AppiumDriver
import com.mb.convergence.util.DataUtils

/*
 * Author Name: Syazzwii
 * Created Date: 09/06/2025
 * Modified Date: 20/06/2025
 *
 */

public class CommonFunction {
	static Map languageMap = DataUtils.loadLanguageData()

	def static verify_and_log(String actual, String expected, FailureHandling failureHandling) {
		KeywordUtil.logInfo("Actual Text: " + actual)
		KeywordUtil.logInfo("Expected Text: " + expected)
		Mobile.verifyMatch(actual, expected, false, failureHandling)
	}

	def static verifyAmountWithCurrency(List data, String column, String actualAmount) {
		BigDecimal expectedAmount = amount_validation_as_per_account(data, column)

		DecimalFormat df = new DecimalFormat("#,##0.00")
		String expectedFormatted = df.format(expectedAmount)

		String expectedWithCurrency = GlobalVariable.CURRENCY + " " + expectedFormatted

		Mobile.takeScreenshot()

		Mobile.verifyMatch(actualAmount, expectedWithCurrency, false, FailureHandling.OPTIONAL)
	}

	private static BigDecimal amount_validation_as_per_account(List data, String column) {
		BigDecimal total = 0.0
		data.each { row ->
			if (row[column]) {
				total += new BigDecimal(row[column].toString())
			}
		}
		return total
	}

	def static dismissKeyboard() {
		if (GlobalVariable.PLATFORM_NAME == 'iOS') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/iOS/btn_keyboard_Next'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/iOS/btn_keyboard_Next'), 0)
		} else {
			Mobile.hideKeyboard()
		}
	}

	/*
	 * Verify details value as per the label prior to the value
	 * param: String label (from language excel), String value (from test data excel)
	 */
	def static verify_the_account_detail_as_per_label(String value, String label) {
		TestObject account_ledger_balance = new TestObject()
		String account_ledger_balance_with_plus = value
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			account_ledger_balance.addProperty("xpath",ConditionType.EQUALS,"(//android.widget.TextView[@text='"+label+"']/following::android.widget.TextView[contains(@text, '"+account_ledger_balance_with_plus+"')])[1]")
		} else {
			//add
		}
		Mobile.waitForElementPresent(account_ledger_balance, 5)
		Mobile.verifyElementExist(account_ledger_balance, 5)
		KeywordUtil.logInfo( label +" amount is verified as " + value )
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
	 * Verify details value as per the label prior to the value
	 * param: String label (from language excel), String value (from test data excel)
	 */
	def static verify_account_details_for_specific_account_as_per_label(Map companyWiseData, String notation1, String column_name) {
		List<Map<String, String>> filteredAccounts = fetch_specific_account_from_excel(companyWiseData)

		Map<String, String> firstAccount = filteredAccounts.get(0)

		String column_value = firstAccount.get(column_name)

		TestObject account_ledger_balance = new TestObject()

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			account_ledger_balance.addProperty("xpath", ConditionType.EQUALS, "(//android.widget.TextView[@text='" + notation1 + "']/following::android.widget.TextView[contains(@text, '" + column_value + "')])[1]")
		} else {
			//add
			account_ledger_balance.addProperty("xpath", ConditionType.EQUALS,"(//XCUIElementTypeStaticText[@name=\"" + notation1 + "\"]/following::XCUIElementTypeStaticText[contains(@name,'" + column_value + "')])[1]")
		}

		Mobile.waitForElementPresent(account_ledger_balance, 5)
		Mobile.verifyElementExist(account_ledger_balance, 5)
		KeywordUtil.logInfo( notation1 + " amount is verified as " + column_value )
	}

	/*
	 * Verify details value as per the label prior to the value
	 * param: String label (from language excel), String value (from test data excel)
	 */
	def static verify_account_details_for_specific_account_as_per_label_with_currency(Map companyWiseData, String notation1, String column_name) {
		List<Map<String, String>> filteredAccounts = fetch_specific_account_from_excel(companyWiseData)

		Map<String, String> firstAccount = filteredAccounts.get(0)

		String column_value = firstAccount.get(column_name)

		String currency = firstAccount.get('currency')

		column_value = currency + " " + column_value

		TestObject account_ledger_balance = new TestObject()

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			account_ledger_balance.addProperty("xpath", ConditionType.EQUALS, "(//android.widget.TextView[@text='" + notation1 + "']/following::android.widget.TextView[contains(@text, '" + column_value + "')])[1]")
		} else {
			//add
			//				account_ledger_balance.addProperty("xpath", ConditionType.EQUALS,"(//XCUIElementTypeOther[contains(@name,'" + notation1 + "')]/following::XCUIElementTypeOther[contains(@name,'" + column_value + "')])[1]")
			account_ledger_balance.addProperty("xpath", ConditionType.EQUALS,"(//XCUIElementTypeStaticText[@name='" + notation1 + "']/following::XCUIElementTypeStaticText[contains(@name,'" + column_value + "')])[1]")
		}

		println account_ledger_balance
		Mobile.waitForElementPresent(account_ledger_balance, 5)
		Mobile.verifyElementExist(account_ledger_balance, 5)
		KeywordUtil.logInfo( notation1 + " amount is verified as " + column_value )
	}

	def static verify_account_details_for_specific_account(Map companyWiseData, String notation1, String column_name) {
		List<Map<String, String>> filteredAccounts = fetch_specific_account_from_excel(companyWiseData)

		Map<String, String> firstAccount = filteredAccounts.get(0)

		String column_value = firstAccount.get(column_name)

		TestObject to = new TestObject()

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			to.addProperty("xpath", ConditionType.EQUALS, "(//android.widget.TextView[@text='" + notation1 + "']/following::android.widget.TextView[contains(@text, '" + column_value + "')])[1]")
		} else {
			//add
			to.addProperty("xpath", ConditionType.EQUALS,"(//XCUIElementTypeStaticText[@name=\"" + notation1 + "\"]/following::XCUIElementTypeStaticText[contains(@name,'" + column_value + "')])[1]")
		}

		println to
		Mobile.waitForElementPresent(to, 5)
		Mobile.verifyElementExist(to, 5)
		KeywordUtil.logInfo( notation1 + " is verified as " + column_value )
	}

	def static click_on_button_as_per_input(String page_header) {
		TestObject account_details = new TestObject()
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			account_details.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='"+page_header+"']")
		} else {
			//add
			//				account_details.addProperty("xpath", ConditionType.EQUALS,"//XCUIElementTypeStaticText[@name='${page_header}']")
			account_details.addProperty("xpath", ConditionType.EQUALS, "//XCUIElementTypeOther[@name='"+page_header+"']")
		}
		Mobile.tap(account_details, 2)
	}

	def static verify_element_as_per_input(String page_header) {
		TestObject account_details = new TestObject()
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			account_details.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='"+page_header+"']")
		} else {
			account_details.addProperty("xpath", ConditionType.EQUALS, "//XCUIElementTypeOther[@name='"+page_header+"']")
		}
		Mobile.verifyElementExist(account_details, 10)
		KeywordUtil.logInfo(page_header + " element is verified")
	}

	def static verify_account_details_on_more_details_page(Map companyWiseData, String account_details) {
		List<Map<String, String>> filteredAccounts = fetch_specific_account_from_excel(companyWiseData)

		Map<String, String> firstAccount = filteredAccounts.get(0)

		String column_value = firstAccount.get('account_name')
		TestObject account_details_list = new TestObject()
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			account_details_list.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='"+account_details+"']/following-sibling::android.widget.TextView[@text='"+column_value+"']")
		} else {
			//add
			account_details_list.addProperty("xpath", ConditionType.EQUALS,"(//XCUIElementTypeStaticText[@name=\"" + account_details + "\"]/following::XCUIElementTypeStaticText[contains(@name,'" + column_value + "')])[1]")
		}
		Mobile.waitForElementPresent(account_details_list, 5)
		Mobile.verifyElementExist(account_details_list, 5)
		KeywordUtil.logInfo( account_details+ " amount is verified as " + column_value )
	}

	def static verify_float_on_more_details_with_currency(Map companyWiseData, String account_details, String column_name) {
		List<Map<String, String>> filteredAccounts = fetch_specific_account_from_excel(companyWiseData)

		Map<String, String> firstAccount = filteredAccounts.get(0)

		String column_value = firstAccount.get(column_name)

		String currency = firstAccount.get('currency')

		column_value = currency + " " + column_value

		TestObject account_details_list = new TestObject()
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			account_details_list.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='"+account_details+"']/following-sibling::android.widget.TextView[@text='"+column_value+"']")
		} else {
			//add
			account_details_list.addProperty("xpath", ConditionType.EQUALS,"(//XCUIElementTypeStaticText[@name=\"" + account_details + "\"]/following::XCUIElementTypeStaticText[contains(@name,'" + column_value + "')])[1]")
		}
		Mobile.waitForElementPresent(account_details_list, 5)
		Mobile.verifyElementExist(account_details_list, 5)
		KeywordUtil.logInfo( account_details+ " amount is verified as " + column_value )
	}


	
	
	
	
	////-----------------------------------------------------------------------------------------////
	//Added -  09 October 2025

	/*
	 * Verify details value as per the label prior to the value
	 * param: String label (from language excel), String value (from test data excel)
	 */
	def static verify_account_details_for_specific_account_without_label(Map companyWiseData, String column_name) {
		List<Map<String, String>> filteredAccounts = fetch_specific_account_from_excel(companyWiseData)

		Map<String, String> firstAccount = filteredAccounts.get(0)

		String column_value = firstAccount.get(column_name)


		TestObject account_ledger_balance = new TestObject()

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			account_ledger_balance.addProperty("xpath", ConditionType.EQUALS, "(//android.widget.TextView[@text='" + column_value + "'])[1]")
		} else {
		}

		Mobile.waitForElementPresent(account_ledger_balance, 5)
		Mobile.verifyElementExist(account_ledger_balance, 5)
		KeywordUtil.logInfo( column_value + "is displayed" )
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
		Mobile.waitForElementPresent(account_details, 5)
		Mobile.verifyElementExist(account_details, 5)
	}

	def static select_specific_details_for_validation(Map companyWiseData, String column_name) {
		for(Entry entry : companyWiseData) {

			List lis = (List)entry.getValue()
			String ac
			for(Map<String,String> accounts_map : lis) {
				Mobile.delay(5)
				String mp = accounts_map.get("verify_view_details")
				if (mp == "Yes") {
					ac = accounts_map.get(column_name)
					Mobile.delay(5)
					expand_details(ac)
					break
				}
			}
		}
	}

	/*
	 * click account details to expand it and verify the accounts details
	 */
	def static expand_details(String account_no) {
		TestObject account_details = new TestObject()
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			account_details.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[contains(@text,'"+account_no+"')]/following-sibling::*[1]")
		} else {
		}
		Mobile.waitForElementPresent(account_details, 5)
		Mobile.tap(account_details, 5)
	}

	// Helper method to create fresh TestObject each time
	def static TestObject createTestObject(String notation, String colValue) {
		TestObject to = new TestObject()
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			to.addProperty("xpath", ConditionType.EQUALS, "(//android.widget.TextView[@text='" + notation + "']/following::android.widget.TextView[contains(@text, '" + colValue + "')])[1]")
		} else {
			to.addProperty("xpath", ConditionType.EQUALS, "(//XCUIElementTypeStaticText[@name='" + notation + "']/following::XCUIElementTypeStaticText[contains(@name,'" + colValue + "')])[1]")
		}
		return to
	}


	//pagination related methods
	def static verify_pagination_content(Map companyWiseData, int count, String column_name) {
		int accounts_count = get_Accounts_count(companyWiseData, column_name)
		AppiumDriver driver = MobileDriverFactory.getDriver()
		Mobile.delay(10)

		List<WebElement> first_list

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			first_list = driver.findElements(By.xpath("//android.widget.TextView[contains(@text,'" + count + " ')]/following-sibling::android.view.ViewGroup"))
		} else {
			//			first_list = driver.findElements(By.xpath("//XCUIElementTypeOther[contains(@name,'" + count + " ')]/following-sibling::XCUIElementTypeOther"))
			String search = languageMap.SEARCH
			first_list = driver.findElements(By.xpath("//XCUIElementTypeTextField[@value='${search}']/following::XCUIElementTypeOther[1]/XCUIElementTypeOther"))
		}

		int first_list_size = first_list.size()

		if (first_list_size == 10 && count > 10) {
			KeywordUtil.logInfo("The company list has pagination and is verified")
			Mobile.takeScreenshot()
		}

		else if (first_list_size < 10 && count > 10) {
			int max_swipes = (10 / first_list_size)
			int swipeCount = 0

			while (swipeCount < max_swipes) {
				SwipeUtil.swipeUpInViewGroup()
				swipeCount++

				Mobile.delay(10)

				List<WebElement> second_list

				if (GlobalVariable.PLATFORM_NAME == 'Android') {
					second_list = driver.findElements(By.xpath("//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup/descendant-or-self::android.widget.TextView[1]"))
				} else {
					second_list = driver.findElements(By.xpath("//XCUIElementTypeScrollView//XCUIElementTypeOther[@visible='true']"))
				}

				// Ensure new list is not empty before comparison
				if (second_list.size() == 0) {
					KeywordUtil.logInfo("No new elements found after swipe #" + swipeCount + ", waiting longer...")
					Mobile.delay(3)
					continue
				}

				List<String> list_string_1 = first_list.collect { it.getText().trim() }
				List<String> list_string_2 = second_list.collect { it.getText().trim() }

				Assert.assertNotEquals(list_string_1, list_string_2, "Pagination verified — content changed after swipe #" + swipeCount)
				Mobile.takeScreenshot()
			}
			KeywordUtil.logInfo("The child companies have pagination and are verified")
			Mobile.takeScreenshot()
		}
		else {
			KeywordUtil.logInfo("️The company list does not have pagination")
			Mobile.takeScreenshot()
		}
	}

	def static get_Accounts_count(Map companyWiseData, String column_name) {
		List<String> company_names= []
		for(Entry entry : companyWiseData) {
			for(Map<String,String> accounts_map : ((List)entry.getValue())) {
				String account_name = accounts_map.get("column_name")
				company_names.add(account_name)
			}
		}
		return company_names.size()
	}

	def static swipe_to_top_of_home_page(String company) {
		Mobile.delay(10)

		if (company.endsWith(':')) {
			company = company.substring(0, company.length() - 1)
		}

		TestObject target_position = new TestObject()
		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			target_position.addProperty('xpath', ConditionType.EQUALS, "//android.widget.TextView[@text='"+company+"']/following-sibling::android.view.ViewGroup[1]")
		} else if (GlobalVariable.PLATFORM_NAME == 'iOS') {
			target_position.addProperty('xpath', ConditionType.EQUALS, "//XCUIElementTypeStaticText[@name='"+company+"']/following-sibling::XCUIElementTypeOther[1]")
		}

		TestObject current_position = new TestObject()
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			current_position.addProperty("xpath", ConditionType.EQUALS, "(//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup/descendant-or-self::android.widget.TextView[1])[1]")
		} else {
			//add
		}

		Mobile.dragAndDrop(current_position, target_position, 5)
	}

	/*
	 * verify pagination field whether it exists or not
	 * param:  int count - for if else condition
	 */
	def static verify_pagination_field(int total_count_from_excel) {
		Mobile.delay(10)

		SwipeUtil.swipeUpInViewGroup()

		TestObject pagination_field = new TestObject()
		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			pagination_field.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='/']/following-sibling::android.widget.TextView")
		} else {
			pagination_field.addProperty("xpath", ConditionType.EQUALS, "//XCUIElementTypeStaticText[@name='/']/following-sibling::XCUIElementTypeStaticText")
		}

		if (total_count_from_excel > 10) {

			int no_of_pages = (total_count_from_excel - 1).intdiv(10) + 1

			Mobile.verifyElementExist(pagination_field, 5)

			verify_pagination_text(no_of_pages)

			KeywordUtil.logInfo("The child companies have pagination and are verified (" + no_of_pages + " pages)")
			Mobile.takeScreenshot()
		}

		else {
			Mobile.verifyElementNotExist(pagination_field, 5)
			Mobile.takeScreenshot()
			KeywordUtil.logInfo("The child companies do not have pagination (only " + total_count_from_excel + " records)")
		}
	}

	/*
	 * verify right  arrow by clicking and verifying data
	 * param:  int count - for the iteration, map from test data excel, column name from excel data
	 */
	def static verify_right_arrow_in_pagination_field(Map companyWiseData, int total_count_from_excel, String column_name) {
		int no_of_pages = (total_count_from_excel - 1).intdiv(10) + 1
		verify_first_page_of_pagination(total_count_from_excel)

		int right_arrow_count = 1
		while (right_arrow_count < no_of_pages) {
			Mobile.delay(5)
			SwipeUtil.swipeUp()
			SwipeUtil.swipeUpInViewGroup()

			TestObject right_arrow_field = new TestObject()
			if (GlobalVariable.PLATFORM_NAME == 'Android') {
				right_arrow_field.addProperty("xpath", ConditionType.EQUALS,"//android.widget.TextView[@text='/']/following-sibling::android.view.ViewGroup/android.widget.TextView")
			} else {
//				right_arrow_field.addProperty("xpath", ConditionType.EQUALS,"//XCUIElementTypeStaticText[@name='/']/following-sibling::XCUIElementTypeOther//XCUIElementTypeStaticText")
				right_arrow_field.addProperty("xpath", ConditionType.EQUALS,"//XCUIElementTypeStaticText[@name='/']/following::XCUIElementTypeOther[@name='']")
			}

			SwipeUtil.swipeUp()
			SwipeUtil.swipeUpInViewGroup()
			SwipeUtil.swipeUpInViewGroup()
			Mobile.delay(5)

			Mobile.tap(right_arrow_field, 5)

			right_arrow_count++
			println right_arrow_count
		}
		//		AppiumDriver driver = MobileDriverFactory.getDriver()
		//		String actual_company_name = ''
		//		try {
		//		List<WebElement> elements = driver.findElements(By.xpath("(//android.widget.TextView[@text=''])[2]/preceding::android.view.ViewGroup/android.widget.TextView[1]"))
		//		actual_company_name = elements.get(elements.size()-1).getText()
		//		} catch (StaleElementReferenceException e) {
		//		List<WebElement> elements = driver.findElements(By.xpath("(//android.widget.TextView[@text=''])[2]/preceding::android.view.ViewGroup/android.widget.TextView[1]"))
		//		actual_company_name = elements.get(elements.size()-1).getText()
		//		}
		//
		//		//			String expected_company_name = companyWiseData.keySet().last()
		//
		//		String expected_company_name = get_expected_last_value(companyWiseData, column_name)
		//		Mobile.verifyMatch(actual_company_name, expected_company_name, false)
		//
		SwipeUtil.swipeUp()
		SwipeUtil.swipeUpInViewGroup()

		verify_last_page_of_pagination(total_count_from_excel)
		KeywordUtil.logInfo("The company list pagination is verified")
		Mobile.takeScreenshot()
	}

	/*
	 * verify_left_arrow by clicking and verifying data
	 * param:  int count - for the iteration
	 */
	def static verify_left_arrow_in_pagination_field(int total_count_from_excel) {
		int left_pagination = get_current_pagination_value()
		int right_pagination = get_next_pagination_value()

		println left_pagination
		println right_pagination

		if (left_pagination == right_pagination && left_pagination != 1) {

			int left_arrow_count = 1 // from last (3) page we need to click twice
			while (left_arrow_count < right_pagination) {

				//				swipe_to_top_of_home_page(languageMap.get('COMPANY'))
				SwipeUtil.swipeUpInViewGroup()
				SwipeUtil.swipeUp()
				Mobile.delay(3)

				TestObject left_arrow_field = new TestObject()
				if (GlobalVariable.PLATFORM_NAME == 'Android') {
					//					left_arrow_field.addProperty("xpath", ConditionType.EQUALS,"(//android.widget.TextView[@text='/']/preceding::android.widget.TextView[@text=''])[2]")
					left_arrow_field.addProperty("xpath", ConditionType.EQUALS,"(//android.widget.TextView[@text=''])[2]")
				} else {
//					left_arrow_field.addProperty("xpath", ConditionType.EQUALS,"//XCUIElementTypeStaticText[@name='/']/preceding-sibling::XCUIElementTypeOther//XCUIElementTypeStaticText")
					left_arrow_field.addProperty("xpath", ConditionType.EQUALS,"//XCUIElementTypeStaticText[@name='/']/preceding::XCUIElementTypeOther[1]")
				}

				Mobile.delay(2)
				Mobile.tap(left_arrow_field, 0)

				// below swipe methods to swipe up and click pagination field
				SwipeUtil.swipeUpInViewGroup()
				SwipeUtil.swipeUp()

				left_arrow_count++

				Mobile.takeScreenshot()
			}

			// below swipe methods to swipe up and click pagination field

			SwipeUtil.swipeUpInViewGroup()
			SwipeUtil.swipeUp()

			int value1 = get_current_pagination_value()

			Assert.assertEquals(value1, 1, 'The left arrow is clicked and verified')

			KeywordUtil.logInfo("The company list pagination is verified")
			Mobile.takeScreenshot()

			verify_first_page_of_pagination(total_count_from_excel)
		}
	}


	/*
	 * fetch last value from excel data for specific column name
	 * param: String column name (from test data excel), Map (from test data excel)
	 */
	def static get_expected_last_value(Map companyWisedata, String column_name) {

		String lastAccountName = ''

		for (Entry entry : companyWisedata.entrySet()) {
			List<Map<String, String>> accountsList = entry.getValue()

			for (Map<String, String> accounts_map : accountsList) {
				String account_name = accounts_map.get(column_name)
				lastAccountName = account_name  // keep updating to last seen
			}
		}

		return lastAccountName  // will be null if no entries
	}


	/*
	 * fetch previous_pagination value
	 * param: String label (from language excel), String value (from test data excel)
	 */
	def static get_current_pagination_value() {

		int left_pagination_value = 0
		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			String left_pagination = Mobile.getText(findTestObject('Object Repository/cfo_mobile/Account_Management/SelectCompanyPage/Android/lbl_left_pagination'),5)
			left_pagination_value = left_pagination.toInteger()
		}
		else {
			TestObject ios_left_pagination = new TestObject()
			ios_left_pagination.addProperty("xpath", ConditionType.EQUALS,"//XCUIElementTypeStaticText[@name='/']/preceding-sibling::XCUIElementTypeStaticText[1]")

			String left_pagination = Mobile.getText(ios_left_pagination, 5)
			left_pagination_value = left_pagination.toInteger()
		}
		return left_pagination_value
	}


	/*
	 * fetch next_pagination value
	 */
	def static get_next_pagination_value() {

		int right_pagination_value = 0
		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/Account_Management/SelectCompanyPage/Android/lbl_right_pagination'),GlobalVariable.DEFAULT_TIMEOUT)
			String right_pagination = Mobile.getText(findTestObject('Object Repository/cfo_mobile/Account_Management/SelectCompanyPage/Android/lbl_right_pagination'),0)
			right_pagination_value = right_pagination.toInteger()
		} else {
			TestObject ios_right_pagination = new TestObject()
			ios_right_pagination.addProperty("xpath", ConditionType.EQUALS,"//XCUIElementTypeStaticText[@name='/']/following-sibling::XCUIElementTypeStaticText[1]")

			String right_pagination = Mobile.getText(ios_right_pagination, 5)
			right_pagination_value = right_pagination.toInteger()
		}
		return right_pagination_value
	}

	def static verify_pagination_text(int total_count_from_excel) {
		Mobile.delay(10)
		SwipeUtil.swipeUpInViewGroup()

		TestObject right_pagination_field = new TestObject()
		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			right_pagination_field.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='/']/following-sibling::android.widget.TextView")
		} else {
			right_pagination_field.addProperty("xpath", ConditionType.EQUALS, "//XCUIElementTypeStaticText[@name='/']/following-sibling::XCUIElementTypeStaticText")
		}

		TestObject left_pagination_field = new TestObject()
		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			left_pagination_field.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='/']/preceding-sibling::android.widget.TextView")
		} else {
			left_pagination_field.addProperty("xpath", ConditionType.EQUALS, "//XCUIElementTypeStaticText[@name='/']/preceding-sibling::XCUIElementTypeStaticText")
		}

		String left_pagination_value = Mobile.getText(left_pagination_field, 1)
		String right_pagination_value = Mobile.getText(right_pagination_field, 1)

		String actual_pagination_text = left_pagination_value + '/' + right_pagination_value
		String expected_pagination_text = '1/' + total_count_from_excel

		Mobile.verifyMatch(actual_pagination_text, expected_pagination_text, false)
	}

	def static verify_last_page_of_pagination(int total_count_from_excel) {

		int no_of_pages = (total_count_from_excel - 1).intdiv(10) + 1
		int left_page = get_left_pagination_value()
		int right_page = get_right_pagination_value()

		println left_page
		println right_page
		println no_of_pages

		Assert.assertTrue(left_page == right_page && right_page == no_of_pages)

		TestObject right_arrow_field = new TestObject()
		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			right_arrow_field.addProperty("xpath", ConditionType.EQUALS,"//android.widget.TextView[@text='/']/following-sibling::android.view.ViewGroup/android.widget.TextView")
		} else {
//			right_arrow_field.addProperty("xpath", ConditionType.EQUALS,"//XCUIElementTypeStaticText[@name='/']/following-sibling::XCUIElementTypeOther//XCUIElementTypeStaticText")
			right_arrow_field.addProperty("xpath", ConditionType.EQUALS,"//XCUIElementTypeStaticText[@name='/']/following::XCUIElementTypeOther[@name='']")
		}
		Mobile.tap(right_arrow_field, 5)

		// verifying after clicking right arrow button and all values are same
		Assert.assertTrue(left_page == right_page && right_page == no_of_pages)

		KeywordUtil.logInfo("The user is on the last page of the pagination")
	}

	def static verify_first_page_of_pagination(int total_count_from_excel) {
		int no_of_pages = (total_count_from_excel - 1).intdiv(10) + 1
		int first_page = 1
		int left_page = get_left_pagination_value()
		int right_page = get_right_pagination_value()

		Assert.assertTrue(left_page == first_page && right_page == no_of_pages)

		TestObject left_arrow_field = new TestObject()

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			//					left_arrow_field.addProperty("xpath", ConditionType.EQUALS,"(//android.widget.TextView[@text='/']/preceding::android.widget.TextView[@text=''])[2]")
			left_arrow_field.addProperty("xpath", ConditionType.EQUALS,"(//android.widget.TextView[@text=''])[2]")
		} else {
//			left_arrow_field.addProperty("xpath", ConditionType.EQUALS,"//XCUIElementTypeStaticText[@name='/']/preceding-sibling::XCUIElementTypeOther//XCUIElementTypeStaticText")
			left_arrow_field.addProperty("xpath", ConditionType.EQUALS,"//XCUIElementTypeStaticText[@name='/']/preceding::XCUIElementTypeOther[1]")
		}

		Mobile.tap(left_arrow_field, 0)

		// verifying after clicking left arrow button and all values are same
		Assert.assertTrue(left_page == first_page && right_page == no_of_pages)

		KeywordUtil.logInfo("The user is on the first page of the pagination")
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
	
	
	

	def static get_individual_count_for_accounts(Map companyWisedata, String column_name) {

		List<String> company_names= []
		for(Entry entry : companyWisedata) {
			for(Map<String,String> accounts_map : ((List)entry.getValue())) {
				String account_name = accounts_map.get(column_name)
				company_names.add(account_name)
			}
		}
		return company_names.size()
	}

	/*
	 * Verify pagination content for the individual account related details
	 * param: String label (from language excel), String value (from test data excel)
	 */
	def static verify_pagination_content_for_individual_details(Map companyWiseData, int count, String column_name) {
		int accounts_count = get_Accounts_count(companyWiseData, column_name)
		AppiumDriver driver = MobileDriverFactory.getDriver()
		Mobile.delay(20)

		//		swipe_to_top_of_home_page(languageMap.COMPANY)

		//		List<WebElement> first_list = driver.findElements(By.xpath("//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup/descendant-or-self::android.widget.TextView[1]"))

		List<WebElement> first_list = driver.findElements(By.xpath("//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup"))
		int first_list_size = first_list.size()

		List<String> list_string_1 = first_list.collect {
			it.getText().trim()
		}

		if(first_list_size == 10 && count > 10) {
			KeywordUtil.logInfo("The company list have pagination and verified")
			Mobile.takeScreenshot()
		}

		else if (first_list_size < 10 && count > 10){
			int max_swipes = (10/first_list_size)
			int swipeCount = 0

			while (swipeCount < max_swipes) {
				SwipeUtil.swipeUpInViewGroup()
				swipeCount++
				Mobile.delay(10)

				List<WebElement> second_list = driver.findElements(By.xpath("//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup/descendant-or-self::android.widget.TextView[1]"))

				// Extract their visible text
				List<String> list_string_2 = second_list.collect {
					it.getText().trim()
				}
				Assert.assertNotEquals(list_string_1, list_string_2,  "pagination is verfied")
				Mobile.takeScreenshot()
			}
			KeywordUtil.logInfo("The child companies have pagination and verified")
			Mobile.takeScreenshot()
		}
		else {
			KeywordUtil.logInfo("The company list does not have pagination")
			Mobile.takeScreenshot()
		}
	}
}
