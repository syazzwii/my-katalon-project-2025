import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.mb.convergence.util.DataUtils as DataUtils
import com.mb.convergence.cfo.mobile.HomePage as HomePage
import com.mb.convergence.cfo.mobile.accountmanagement.DepositPage as DepositPage
import com.mb.convergence.cfo.mobile.accountmanagement.AccountManagement as accountManagementPage

Map enterprise_details = DataUtils.getUserData1('TRADE_GUARANTEE_MOBILE')

Map languageMap = DataUtils.loadLanguageData()

Map enterprise_userdata = ((enterprise_details.get('COMPANY_DETAILS')) as List).get(0)

List enterprise_account_userdata = enterprise_details.get('TRADE_GUARANTEE')

Map company_data = DataUtils.company_data_list(enterprise_account_userdata)

List company_data_list = company_data.values().flatten()

//'Register'
//Mobile.callTestCase(findTestCase('Test Cases/CFO/m2e_cfo_mobile_app/May_Release/TC0002_registration_flow_ios'), [:], FailureHandling.OPTIONAL)

'Login with PIN flow'
Mobile.callTestCase(findTestCase('Test Cases/CFO/m2e_cfo_mobile_app/May_Release/TC0003_login_flow'), [:], FailureHandling.STOP_ON_FAILURE)

HomePage.verify_loans_financing(languageMap.get('TRADE_FINANCE_AND_SERVICE'))

HomePage.select_account(enterprise_userdata.get('account_selection'))

HomePage.verify_term_loans_financing(languageMap.get('GUARANTEE'))

HomePage.verify_current_account_no_of_account(enterprise_account_userdata, languageMap.get('GUARANTEE'))

HomePage.verify_current_account_ledger_balance(languageMap.get('GUARANTEE'), languageMap.get('OUTSTANDING_BALANCE'))

HomePage.verify_amount_sub_accounts_in_overview_list(languageMap.get('GUARANTEE'), enterprise_account_userdata, 'outstanding_balance', enterprise_userdata.get('sub_account_selection'))

HomePage.verify_overdraft_date(languageMap.get('GUARANTEE'))

HomePage.select_sub_account_from_overview_section(enterprise_userdata.get('sub_account_selection'))

accountManagementPage.verify_page_header(languageMap.TRADE_FINANCE_AND_SERVICE)

DepositPage.verify_list_of_company_button_default(languageMap.get('COMPANY'), languageMap.get('ALL_COMPANIES'))

DepositPage.verify_toggle_reminder_message(languageMap.get('THE_DATA_PRESENTED_IS_ACCURATE_AS_OF'))

accountManagementPage.verify_account_first_details_for_specific_account(company_data, 'consolidated_outstanding_balance', languageMap.get('CONSOLIDATED_OUTSTANDING_BALANCE'))

DepositPage.verify_company_dd_present(languageMap.get('COMPANY'))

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

