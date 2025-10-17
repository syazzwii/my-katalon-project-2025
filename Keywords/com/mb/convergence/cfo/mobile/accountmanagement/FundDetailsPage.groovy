package com.mb.convergence.cfo.mobile.accountmanagement

import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import com.mb.convergence.cfo.mobile.CommonFunction as common_page

import internal.GlobalVariable

public class FundDetailsPage {

	def static verify_the_ut_last_closing_nav(Map companyWisedata, String label, exp_value) {
		common_page.verify_account_details_for_specific_account(companyWisedata, label, exp_value)
	}

	def static verify_the_ut_currency(Map companyWisedata, String label, exp_value) {
		common_page.verify_account_details_for_specific_account(companyWisedata, label, exp_value)
	}

	def static verify_the_ut_account_number(Map companyWisedata, String label, exp_value) {
		common_page.verify_account_details_for_specific_account(companyWisedata, label, exp_value)
	}

	def static verify_the_ut_account_name(Map companyWisedata, String label, exp_value) {
		common_page.verify_account_details_for_specific_account(companyWisedata, label, exp_value)
	}

	def static verify_the_ut_reinvest_dividend(Map companyWisedata, String label, exp_value) {
		common_page.verify_account_details_for_specific_account(companyWisedata, label, exp_value)
	}

	def static verify_the_ut_pending_subscription_amount(Map companyWisedata, String label, exp_value) {
		common_page.verify_account_details_for_specific_account(companyWisedata, label, exp_value)
	}

	def static verify_the_ut_pending_redemption_units(Map companyWisedata, String label, exp_value) {
		common_page.verify_account_details_for_specific_account(companyWisedata, label, exp_value)
	}

	def static verify_the_ut_units_pledged(Map companyWisedata, String label, exp_value) {
		common_page.verify_account_details_for_specific_account(companyWisedata, label, exp_value)
	}

	def static verify_the_ut_unit(Map companyWisedata, String label, exp_value) {
		common_page.verify_account_details_for_specific_account(companyWisedata, label, exp_value)
	}

	def static verify_the_ut_cost(Map companyWisedata, String label, exp_value) {
		common_page.verify_account_details_for_specific_account(companyWisedata, label, exp_value)
	}

	def static verify_the_ut_instruction_on_maturity_date(Map companyWisedata, String label, exp_value) {
		common_page.verify_account_details_for_specific_account(companyWisedata, label, exp_value)
	}
}
