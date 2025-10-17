import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase

import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.mb.convergence.cfo.mobile.HomePage
import com.mb.convergence.cfo.mobile.accountmanagement.DepositPage
import com.mb.convergence.util.mobile.DataUtils as DataUtils1
import com.mb.convergence.util.DataUtils as DataUtils

Map languageMap = DataUtils.loadLanguageData()

Map enterprise_details = DataUtils.getUserData1('INVESTMENTS_UT_MOBILE')

Map enterprise_userdata = ((enterprise_details.get('COMPANY_DETAILS')) as List).get(0)

List enterprise_account_userdata = enterprise_details.get('INVESTMENT_UT')

//'Register'
//Mobile.callTestCase(findTestCase('Test Cases/CFO/m2e_cfo_mobile_app/May_Release/TC0002_registration_flow_ios'), [:], FailureHandling.OPTIONAL)

'Login with PIN flow'
Mobile.callTestCase(findTestCase('Test Cases/CFO/m2e_cfo_mobile_app/May_Release/TC0003_login_flow'), [:], FailureHandling.STOP_ON_FAILURE)

HomePage.verify_investment(languageMap.get('INVESTMENTS'))

HomePage.click_investment(languageMap.get('INVESTMENTS'))

HomePage.verify_current_account_text(languageMap.get('UNIT_TRUST'))

HomePage.verify_current_account_no_of_account(enterprise_account_userdata, languageMap.get('UNIT_TRUST'))

HomePage.verify_current_account_ledger_balance(languageMap.get('UNIT_TRUST'), languageMap.get('MARKET_VALUE'))

HomePage.verify_amount_sub_accounts_in_overview_list(languageMap.get('UNIT_TRUST'),enterprise_account_userdata, 'account_market_value', enterprise_userdata.get('sub_account_selection'))

HomePage.verify_unit_trust_date(languageMap.get('UNIT_TRUST'))

HomePage.click_overview_sub_account_selection(enterprise_userdata.get('account_selection'), enterprise_userdata.get('sub_account_selection'))

DepositPage.verify_header_of_investment_ut(languageMap.get('INVESTMENTS'))

//---DepositPage.verify_list_of_company_button_default(languageMap.get('COMPANY'), languageMap.get('ALL_COMPANIES'))

DepositPage.verify_toggle_reminder_message(languageMap.get('THE_DATA_PRESENTED_IS_ACCURATE_AS_OF'))

//---DepositPage.verify_total_estimated_market_value_in_unit_trust_page(enterprise_account_userdata,"account_market_value", languageMap.get("CONSOLIDATED_ESTIMATED_MARKET_VALUE"))

DepositPage.verify_consolidated_ledger_balance_in_deposit_ca_page(enterprise_account_userdata, 'total_number_of_funds_t_1',languageMap.get('TOTAL_NO_OF_FUNDS'))

DepositPage.verify_consolidated_available_balance_in_deposit_ca_page(enterprise_account_userdata, 'consolidated_estimated_market_value_t_1',languageMap.get('CONSOLIDATED_ESTIMATED_MARKET_VALUE'))

DepositPage.verify_company_dd_present(languageMap.get('COMPANY'))

//---DepositPage.verify_list_of_company_button_default(languageMap.COMPANY, languageMap.ALL_COMPANIES)

Map<String, String> expectedChildCompaniesMap = [:]

enterprise_account_userdata.each({ def row ->
		String parent = row['company_name']

		String children = row['child_company']

		if (parent && children) {
			(expectedChildCompaniesMap[parent]) = children
		}
	})

String companyColumn = 'company_name'

String allCompaniesText = languageMap.get('ALL_COMPANIES')

DepositPage.verify_company_dropdown_and_children(enterprise_account_userdata, companyColumn, allCompaniesText, expectedChildCompaniesMap,
	languageMap.get('COMPANY'))

