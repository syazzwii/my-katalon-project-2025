package com.mb.convergence.cfo.mobile.accountmanagement

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import com.mb.convergence.cfo.mobile.CommonFunction as common_page

import internal.GlobalVariable

////-----------------------------------------------------------------------------------------////
//Added -  16 October 2025

public class AgreementDetailsPage {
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

	def static verify_expand_detail(Map companyWisedata, String label, exp_currency) {
		common_page.verify_account_details_for_specific_account(companyWisedata, label, exp_currency)
	}

	def static verify_page_header(String page_header) {
		common_page.verify_page_header(page_header)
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
}



