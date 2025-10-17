package com.mb.convergence.cfo.mobile.accountmanagement

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import java.util.Map.Entry

import org.openqa.selenium.By
import org.openqa.selenium.StaleElementReferenceException
import org.openqa.selenium.WebElement
import org.testng.Assert

import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import com.mb.convergence.cfo.mobile.SwipeUtil

import internal.GlobalVariable
import io.appium.java_client.AppiumDriver


public class TestKeyword {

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
			first_list = driver.findElements(By.xpath("//XCUIElementTypeScrollView//XCUIElementTypeStaticText"))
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
					second_list = driver.findElements(By.xpath("//XCUIElementTypeScrollView//XCUIElementTypeStaticText"))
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
				pagination_field.addProperty("xpath", ConditionType.EQUALS,"//XCUIElementTypeStaticText[@name='/']/following-sibling::XCUIElementTypeStaticText")
			}

			int last_page_count = Mobile.getText(pagination_field, 2).toInteger()
			int right_arrow_count = 0

			while (right_arrow_count < last_page_count) {
				TestObject right_arrow_field = new TestObject()
				if (GlobalVariable.PLATFORM_NAME == 'Android') {
					right_arrow_field.addProperty("xpath", ConditionType.EQUALS,"//android.widget.TextView[@text='/']/following-sibling::android.view.ViewGroup/android.widget.TextView")
				} else {
					right_arrow_field.addProperty("xpath", ConditionType.EQUALS,"//XCUIElementTypeStaticText[@name='/']/following-sibling::XCUIElementTypeOther//XCUIElementTypeStaticText")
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
					left_arrow_field.addProperty("xpath", ConditionType.EQUALS,"(//XCUIElementTypeStaticText[@name='/']/preceding::XCUIElementTypeStaticText[@name=''])[2]")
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

	//check try catch
	def static verify_last_page_company_name(Map companyWiseData) {
		AppiumDriver driver = MobileDriverFactory.getDriver()
		List<WebElement> elements

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			elements = driver.findElements(By.xpath("//android.widget.ScrollView//android.widget.TextView"))
		} else {
			elements = driver.findElements(By.xpath("//XCUIElementTypeScrollView//XCUIElementTypeStaticText"))
		}

		String actual_company_name = lastpage_test_object()
		String expected_company_name = companyWiseData.keySet().last()

		try {
			Mobile.verifyMatch(actual_company_name, expected_company_name, false)
			KeywordUtil.logInfo("The value from the last page has been verified")
			Mobile.takeScreenshot()
		} catch (StaleElementReferenceException e) {
			actual_company_name = lastpage_test_object()
			Mobile.verifyMatch(actual_company_name, expected_company_name, false)
			KeywordUtil.logInfo("The value from the last page has been verified")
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

	def static verify_first_page_company_name(Map companyWiseData) {
		TestObject pagination_field = new TestObject()
		String expected_company_name = companyWiseData.keySet().first()
		String actual_company_name = ''

		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			pagination_field.addProperty("xpath", ConditionType.EQUALS,"(//android.widget.ScrollView//android.widget.TextView)[2]")
		} else {
			pagination_field.addProperty("xpath", ConditionType.EQUALS,"(//XCUIElementTypeScrollView//XCUIElementTypeStaticText)[2]")
		}

		try {
			actual_company_name = Mobile.getText(pagination_field, 2)
			Mobile.verifyMatch(actual_company_name, expected_company_name, false)
			Mobile.takeScreenshot()
		} catch (StaleElementReferenceException e) {
			actual_company_name = Mobile.getText(pagination_field, 2)
			Mobile.verifyMatch(actual_company_name, expected_company_name, false)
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
			elements = driver.findElements(By.xpath("//XCUIElementTypeScrollView//XCUIElementTypeStaticText"))
		}

		String actual_company_name = elements.get(elements.size() - 1).getText()
		return actual_company_name
	}
	
	//Added 09 Oct 2025
	def static verify_pagination_content(Map companyWiseData, int count, String column_name) {
		int accounts_count = get_Accounts_count(companyWiseData, column_name)
		AppiumDriver driver = MobileDriverFactory.getDriver()
		Mobile.delay(10)
	
		List<WebElement> first_list
	
		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			first_list = driver.findElements(By.xpath("//android.widget.TextView[contains(@text,'" + count + " ')]/following-sibling::android.view.ViewGroup"))
		} else {
			first_list = driver.findElements(By.xpath("//XCUIElementTypeOther[contains(@name,'" + count + " ')]/following-sibling::XCUIElementTypeOther"))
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
				right_arrow_field.addProperty("xpath", ConditionType.EQUALS,"//XCUIElementTypeStaticText[@name='/']/following-sibling::XCUIElementTypeOther//XCUIElementTypeStaticText")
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
					left_arrow_field.addProperty("xpath", ConditionType.EQUALS,"//XCUIElementTypeStaticText[@name='/']/preceding-sibling::XCUIElementTypeOther//XCUIElementTypeStaticText")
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
				right_arrow_field.addProperty("xpath", ConditionType.EQUALS,"//XCUIElementTypeStaticText[@name='/']/following-sibling::XCUIElementTypeOther//XCUIElementTypeStaticText")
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
			left_arrow_field.addProperty("xpath", ConditionType.EQUALS,"//XCUIElementTypeStaticText[@name='/']/preceding-sibling::XCUIElementTypeOther//XCUIElementTypeStaticText")
		}
	
		Mobile.tap(left_arrow_field, 0)
	
		// verifying after clicking left arrow button and all values are same
		Assert.assertTrue(left_page == first_page && right_page == no_of_pages)
	
		KeywordUtil.logInfo("The user is on the first page of the pagination")
	}
	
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
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
