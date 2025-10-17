package com.mb.convergence.cfo.mobile.accountmanagement

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import com.mb.convergence.cfo.mobile.CommonFunction as common_page

import internal.GlobalVariable

public class AccountDetailsPage {

	def static verify_account_name_for_specific_account(Map companyWiseData, String column_name) {
		List<Map<String, String>> filteredAccounts = common_page.fetch_specific_account_from_excel(companyWiseData)

		Map<String, String> firstAccount = filteredAccounts.get(0)

		String column_value = firstAccount.get(column_name)

		println column_value

		common_page.verify_element_as_per_input(column_value)
	}

	def static verify_legder_balance_for_specific_account(Map companyWiseData, String column_name, String notation1) {
		common_page.verify_account_details_for_specific_account_as_per_label_with_currency(companyWiseData, column_name, notation1)
	}

	def static verify_the_available_balance_for_specific_account(Map companyWiseData, String column_name, String notation2) {
		common_page.verify_account_details_for_specific_account_as_per_label_with_currency(companyWiseData, column_name, notation2)
	}

	def static verify_account_number_for_specific_account_with_currency(Map companyWiseData, String column_name) {
		List<Map<String, String>> filteredAccounts = common_page.fetch_specific_account_from_excel(companyWiseData)

		Map<String, String> firstAccount = filteredAccounts.get(0)

		String column_value = firstAccount.get(column_name)

		String currency = firstAccount.get('currency')

		column_value =  column_value+ " | " + currency

		common_page.verify_element_as_per_input(column_value)
	}

	def static verify_view_eod_page_button(String page_header) {
		common_page.verify_element_as_per_input(page_header)
	}

	def static verify_more_details_button(String page_header) {
		common_page.verify_element_as_per_input(page_header)
	}

	def static verify_the_financed_amount_for_specific_account(Map companyWiseData, String notation1, String column_name) {
		common_page.verify_account_details_for_specific_account_as_per_label_with_currency(companyWiseData, notation1, column_name)
	}

	def static verify_the_outstanding_balance_for_specific_account(Map companyWiseData, String notation1, String column_name) {
		common_page.verify_account_details_for_specific_account_as_per_label_with_currency(companyWiseData, notation1, column_name)
	}

	def static click_on_financed_amount_tooltip_icon() {

		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/AccountDetailsPage/lbl_tooltip_financed_amount')
		} else {
		}
		Mobile.waitForElementPresent(testObj, 2)
		Mobile.tap(testObj, 2)
	}
	def static verify_financed_amount_tooltip_message(String tooltip) {

		click_on_financed_amount_tooltip_icon()

		common_page.verify_element_as_per_input(tooltip)

		common_page.click_on_button_as_per_input(tooltip)
	}
	def static click_on_outstanding_balance_tooltip_icon() {

		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/Account_Management/AccountDetailsPage/lbl_outstanding_balance_tooltip')
		} else {
		}
		Mobile.waitForElementPresent(testObj, 2)
		Mobile.tap(testObj, 2)
	}

	def static verify_outstanding_balance_tooltip_message(String tooltip) {

		click_on_outstanding_balance_tooltip_icon()

		common_page.verify_element_as_per_input(tooltip)

		common_page.click_on_button_as_per_input(tooltip)
	}

	def static verify_company_name_on_account_details_page(Map companywiseData, String column_name) {

		List<Map<String, String>> filteredAccounts = common_page.fetch_specific_account_from_excel(companywiseData)

		Map<String, String> firstAccount = filteredAccounts.get(0)

		String column_value = firstAccount.get(column_name)

		println column_value

		common_page.verify_element_as_per_input(column_value)
	}

	def static verify_expand_details(Map companyWisedata, String label, exp_currency) {
		common_page.verify_account_details_for_specific_account(companyWisedata, label, exp_currency)
	}



	////-----------------------------------------------------------------------------------------////
	//Added -  16 October 2025

	def static click_on_sub_blocks_button(int total_count, String sub_block, String sub_blocks) {
		String sub_blocks_xpath = ''
		if(total_count >0 ) {
			sub_blocks_xpath  = total_count + ' ' + sub_blocks
		}
		else {
			sub_blocks_xpath  = total_count + ' ' + sub_block
		}
		TestObject to = new TestObject()
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			to.addProperty("xpath", ConditionType.EQUALS, "//android.widget.TextView[@text='"+sub_blocks_xpath+"']")
		} else {
			to.addProperty("xpath", ConditionType.EQUALS, "(//XCUIElementTypeOther[@name='${sub_blocks_xpath} '])[2]")
		}
		Mobile.tap(to, 2)
		KeywordUtil.logInfo(sub_blocks + " is clicked by user" )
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
}

