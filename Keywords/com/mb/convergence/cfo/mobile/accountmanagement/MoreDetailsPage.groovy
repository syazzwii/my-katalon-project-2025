package com.mb.convergence.cfo.mobile.accountmanagement

import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import com.mb.convergence.cfo.mobile.CommonFunction as common_page

import internal.GlobalVariable

public class MoreDetailsPage {
	/*
	 * verify page header for account management pages
	 */
	def static verify_account_title_name_on_more_details(Map companyWiseData) {
		List<Map<String, String>> filteredAccounts = common_page.fetch_specific_account_from_excel(companyWiseData)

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
		KeywordUtil.logInfo(  "Account Title name is verified")
	}

	def static verify_account_name_on_more_details(Map companyWiseData, String account_details, String column_value) {
		common_page.verify_account_details_for_specific_account_as_per_label(companyWiseData, account_details, column_value)
	}

	def static verify_account_type_on_more_details(Map companyWiseData, String label, String column_value) {
		common_page.verify_account_details_for_specific_account_as_per_label(companyWiseData, label, column_value)
	}

	def static verify_hold_amount_on_more_details(Map companyWiseData, String label, String column_value) {
		common_page.verify_account_details_for_specific_account_as_per_label(companyWiseData, label, column_value)
	}

	def static verify_sub_heading_of_the_popup(String label) {
		common_page.verify_element_as_per_input(label)
	}

	//	def static verify_account_details_on_more_details_popup_for_ca(Map companyWiseData, String subheading, String product_name,  String type, String hold_amount ){
	//		verify_sub_heading_of_the_popup(subheading)
	//		verify_account_title_name_on_more_details(companyWiseData)
	//		verify_account_name_on_more_details(companyWiseData, product_name )
	//		verify_account_type_on_more_details(companyWiseData, type)
	//		verify_hold_amount_on_more_details(companyWiseData, hold_amount)
	//	}

	def static verify_one_day_float_on_more_details(Map companyWiseData, String label, String column_value) {
		common_page.verify_float_on_more_details_with_currency(companyWiseData, label, column_value)
	}

	def static verify_two_day_float_on_more_details(Map companyWiseData, String label, String column_value) {
		common_page.verify_float_on_more_details_with_currency(companyWiseData, label, column_value)
	}

	def static verify_other_float_on_more_details(Map companyWiseData, String label, String column_value) {
		common_page.verify_float_on_more_details_with_currency(companyWiseData, label, column_value)
	}

	def static verify_total_float_of_the_popup(Map companyWiseData, String label, String column_value) {
		common_page.verify_float_on_more_details_with_currency(companyWiseData, label, column_value)
	}


	def static verify_monthly_instalment_on_more_details(Map companyWiseData, String label, String column_value) {
		common_page.verify_float_on_more_details_with_currency(companyWiseData, label, column_value)
	}

	def static verify_amount_due_on_more_details(Map companyWiseData, String label, String column_value) {
		common_page.verify_float_on_more_details_with_currency(companyWiseData, label, column_value)
	}

	def static verify_overdue_interest_on_more_details(Map companyWiseData, String label, String column_value) {
		common_page.verify_float_on_more_details_with_currency(companyWiseData, label, column_value)
	}

	def static verify_other_charges_on_more_details(Map companyWiseData, String label, String column_value) {
		common_page.verify_float_on_more_details_with_currency(companyWiseData, label, column_value)
	}

	def static verify_setllement_amount_as_of_today_on_more_details(Map companyWiseData, String label, String column_value) {
		common_page.verify_float_on_more_details_with_currency(companyWiseData, label, column_value)
	}

	def static verify_setllement_amount_on_more_details(Map companyWiseData, String label, String column_value) {
		common_page.verify_float_on_more_details_with_currency(companyWiseData, label, column_value)
	}

	def static verify_financing_period_on_more_details(Map companyWiseData, String label, String column_value) {
		common_page.verify_account_details_for_specific_account_as_per_label(companyWiseData, label, column_value)
	}

	def static verify_interest_rate_on_more_details(Map companyWiseData, String label, String column_value) {
		common_page.verify_account_details_for_specific_account_as_per_label(companyWiseData, label, column_value)
	}

	def static verify_product_type_on_more_details(Map companyWiseData, String label, String column_value) {
		common_page.verify_account_details_for_specific_account_as_per_label(companyWiseData, label, column_value)
	}

	def static verify_vehicle_reg_no_on_more_details(Map companyWiseData, String label, String column_value) {
		common_page.verify_account_details_for_specific_account_as_per_label(companyWiseData, label, column_value)
	}

	def static verify_next_instalment_due_date_on_more_details(Map companyWiseData, String label, String column_value) {
		common_page.verify_account_details_for_specific_account_as_per_label(companyWiseData, label, column_value)
	}

	def static verify_instalment_due_on_more_details(Map companyWiseData, String label, String column_value) {
		common_page.verify_account_details_for_specific_account_as_per_label(companyWiseData, label, column_value)
	}

	def static verify__due_date_on_more_details(Map companyWiseData, String label, String column_value) {
		common_page.verify_account_details_for_specific_account_as_per_label(companyWiseData, label, column_value)
	}
}
