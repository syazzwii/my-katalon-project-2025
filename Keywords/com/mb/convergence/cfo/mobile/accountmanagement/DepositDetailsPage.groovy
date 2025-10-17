package com.mb.convergence.cfo.mobile.accountmanagement

import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import com.mb.convergence.cfo.mobile.CommonFunction as common_page

import internal.GlobalVariable

public class DepositDetails {

	def static verify_the_deposit_currency(Map companyWisedata, String label, exp_currency) {
		//		common_page.verify_account_details_for_specific_account_as_per_label_with_currency(companyWisedata, label, expected_placement_date)
		common_page.verify_account_details_for_specific_account(companyWisedata, label, exp_currency)
	}
	def static verify_the_deposit_placement_date(Map companyWisedata, String label, exp_placement_date) {
		//		common_page.verify_account_details_for_specific_account_as_per_label_with_currency(companyWisedata, label, expected_placement_date)
		common_page.verify_account_details_for_specific_account(companyWisedata, label, exp_placement_date)
	}
	def static verify_the_deposit_tenure(Map companyWisedata, String label, expected_tenure) {
		//		common_page.verify_account_details_for_specific_account_as_per_label_with_currency(companyWisedata, label, expected_tenure)
		common_page.verify_account_details_for_specific_account(companyWisedata, label, expected_tenure)
	}

	def static verify_the_deposit_interest_rate(Map companyWisedata, String label, String exp_interest_rate) {
		//		common_page.verify_account_details_for_specific_account_as_per_label_with_currency(companyWisedata, label, maturity_date_value)
		common_page.verify_account_details_for_specific_account(companyWisedata, label, exp_interest_rate)
	}

	def static verify_the_deposit_maturity_interest(Map companyWisedata, String label, String exp_maturity_interest) {
		//		common_page.verify_account_details_for_specific_account_as_per_label_with_currency(companyWisedata, label, expected_tenure)
		common_page.verify_account_details_for_specific_account(companyWisedata, label, exp_maturity_interest)
	}


	def static verify_the_deposit_maturity_date(Map companyWisedata, String label, String exp_maturity_date) {
		common_page.verify_account_details_for_specific_account(companyWisedata, label, exp_maturity_date)
	}

	def static verify_the_deposit_instruction_on_maturity(Map companyWisedata, String label, String exp_ins_on_maturity) {
		//			common_page.verify_account_details_for_specific_account_as_per_label_with_currency(companyWisedata, label, maturity_date_value)
		common_page.verify_account_details_for_specific_account(companyWisedata, label, exp_ins_on_maturity)
	}

	def static verify_the_deposit_interest_payment_mode(Map companyWisedata, String label, String exp_int_payment_mode) {
		//				common_page.verify_account_details_for_specific_account_as_per_label_with_currency(companyWisedata, label, expected_interest_payment_mode)
		common_page.verify_account_details_for_specific_account(companyWisedata, label, exp_int_payment_mode)
	}







	//	def static verify_individual_details_for_account(Map companyWiseData, String ledger_balance, String available_balance) {
	//		for(Entry entry : companyWiseData) {
	//
	//			for(Map<String,String> accounts_map : ((List)entry.getValue())) {
	//
	//				verify_the_deposit_id_for_selected_account(accounts_map.get("deposit_id"))
	//				verify_the_account_currency(accounts_map.get("currency"))
	//				verify_the_deposit_principal_amount(accounts_map.get("currency"), accounts_map.get(ledger_balance))
	//				verify_the_deposits_maturity_date(accounts_map.get(available_balance))
	//			}
	//		}
	//	}
}
