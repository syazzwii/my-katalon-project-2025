import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.mb.convergence.util.DataUtils as DataUtils
import com.mb.convergence.cfo.mobile.HomePage as HomePage
import com.mb.convergence.cfo.mobile.accountmanagement.DepositPage as DepositPage

Map enterprise_details = DataUtils.getUserData1('LOANS_FINANCING_TL_MOBILE')

Map languageMap = DataUtils.loadLanguageData()

Map enterprise_userdata = ((enterprise_details.get('COMPANY_DETAILS')) as List).get(0)

List enterprise_account_userdata = enterprise_details.get('LOANS_FINANCE_TL')

//'Register'
//Mobile.callTestCase(findTestCase('Test Cases/CFO/m2e_cfo_mobile_app/May_Release/TC0002_registration_flow_ios'), [:], FailureHandling.OPTIONAL)

'Login with PIN flow'
Mobile.callTestCase(findTestCase('Test Cases/CFO/m2e_cfo_mobile_app/May_Release/TC0003_login_flow'), [:], FailureHandling.STOP_ON_FAILURE)

HomePage.verify_loans_financing(languageMap.get('LOANS_FINANCING'))

HomePage.click_loans_financing(languageMap.get('LOANS_FINANCING'))

HomePage.verify_term_loans_financing(languageMap.get('TERM_LOANS_FINANCING'))

HomePage.verify_current_account_no_of_account(enterprise_account_userdata, languageMap.get('TERM_LOANS_FINANCING'))

HomePage.verify_current_account_ledger_balance(languageMap.get('TERM_LOANS_FINANCING'), languageMap.get('OUTSTANDING_BALANCE'))

HomePage.verify_amount_sub_accounts_in_overview_list(languageMap.get('TERM_LOANS_FINANCING'), enterprise_account_userdata, 'outstanding_balance_t', enterprise_userdata.get('sub_account_selection'))

HomePage.verify_overdraft_date(languageMap.get('TERM_LOANS_FINANCING'))

HomePage.click_overview_sub_account_selection(enterprise_userdata.get('account_selection'), enterprise_userdata.get('sub_account_selection'))

DepositPage.verify_header_of_deposit_ca(languageMap.get('LOANS_FINANCING'))

//---DepositPage.verify_list_of_company_button_default(languageMap.get('COMPANY'), languageMap.get('ALL_COMPANIES'))

DepositPage.verify_consolidated_ledger_balance_in_deposit_ca_page(enterprise_account_userdata, 'consolidated_drawdown_amount_t', languageMap.get('CONSOLIDATED_DRAWDOWN_AMOUNT'))

DepositPage.verify_consolidated_available_balance_in_deposit_ca_page(enterprise_account_userdata, 'consolidated_outstanding_balance_t', languageMap.get('CONSOLIDATED_OUTSTANDING_BALANCE'))

DepositPage.click_toggle_btn(languageMap.get('SHOW_YESTERDAYS_DETAILS'))

DepositPage.verify_toggle_reminder_message(languageMap.get('THE_DATA_PRESENTED_IS_ACCURATE_AS_OF'))

DepositPage.verify_consolidated_ledger_balance_in_deposit_ca_page(enterprise_account_userdata, 'consolidated_drawdown_amount_t_1', languageMap.get('CONSOLIDATED_DRAWDOWN_AMOUNT'))

DepositPage.verify_consolidated_available_balance_in_deposit_ca_page(enterprise_account_userdata, 'consolidated_outstanding_balance_t_1', languageMap.get('CONSOLIDATED_OUTSTANDING_BALANCE'))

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

DepositPage.verify_company_dropdown_and_children(enterprise_account_userdata, companyColumn, allCompaniesText, expectedChildCompaniesMap, languageMap.get('COMPANY'))

