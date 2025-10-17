import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.mb.convergence.util.DataUtils as DataUtils
import com.mb.convergence.cfo.mobile.HomePage as HomePage
import com.mb.convergence.cfo.mobile.accountmanagement.DepositPage as depositPage
import com.mb.convergence.cfo.mobile.accountmanagement.AccountManagement as accountManagementPage
//import com.mb.convergence.cfo.mobile.accountmanagement.MasterAccountDetails as masterAccountDetailsPage
//import com.mb.convergence.cfo.mobile.accountmanagement.Accounts as accountsPage

Map enterprise_details = DataUtils.getUserData1('AUTO_FINANCING_BD_MOBILE')

Map languageMap = DataUtils.loadLanguageData()

Map enterprise_userdata1 = ((enterprise_details.get('COMPANY_DETAILS')) as List).get(0)

List enterprise_account_userdata1 = enterprise_details.get('AUTO_FINANCE_FACILITY')

Map master_account_data = DataUtils.company_data_list(enterprise_account_userdata1)

'Login with PIN flow'
Mobile.callTestCase(findTestCase('Test Cases/CFO/m2e_cfo_mobile_app/May_Release/TC0003_login_flow'), [:], FailureHandling.STOP_ON_FAILURE)

HomePage.select_account(enterprise_userdata1.get('account_selection'))

HomePage.select_sub_account_from_overview_section(enterprise_userdata1.get('sub_account_selection'))

accountManagementPage.select_account_type(languageMap.VIEW_BY, languageMap.FACILITY)

accountManagementPage.verify_companies_display(master_account_data, languageMap.get('COMPANY'))

accountManagementPage.verify_company_master_account_details(master_account_data, 'total_facility_limit_t', 'total_outstanding_balance_t', languageMap.get('TOTAL_FACILITY_LIMIT'), languageMap.get('TOTAL_OUTSTANDING_BALANCE'))

depositPage.click_toggle_btn(languageMap.get('SHOW_YESTERDAYS_DETAILS'))

accountManagementPage.verify_companies_display(master_account_data, languageMap.get('COMPANY'))

accountManagementPage.verify_company_master_account_details(master_account_data, 'total_facility_limit_t_1', 'total_outstanding_balance_t_1', languageMap.get('TOTAL_FACILITY_LIMIT'), languageMap.get('TOTAL_OUTSTANDING_BALANCE'))

