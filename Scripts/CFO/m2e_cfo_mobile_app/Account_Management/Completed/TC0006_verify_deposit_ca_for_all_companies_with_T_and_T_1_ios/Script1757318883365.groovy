import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase

import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.mb.convergence.cfo.mobile.HomePage
import com.mb.convergence.cfo.mobile.accountmanagement.AccountManagement as accountManagementPage
import com.mb.convergence.cfo.mobile.accountmanagement.DepositPage as depositPage
import com.mb.convergence.util.DataUtils

Map enterprise_details = DataUtils.getUserData1('ACC_DEPOSIT_CA_MOBILE')

Map languageMap = DataUtils.loadLanguageData()

Map enterprise_userdata = ((enterprise_details.get('COMPANY_DETAILS')) as List).get(0)

List enterprise_account_userdata = enterprise_details.get('DEPOSIT_CA')

Map company_data = DataUtils.company_data_list(enterprise_account_userdata)

'Login with PIN flow'
Mobile.callTestCase(findTestCase('Test Cases/CFO/m2e_cfo_mobile_app/May_Release/TC0003_login_flow'), [:], FailureHandling.STOP_ON_FAILURE)

HomePage.select_account(enterprise_userdata.get('account_selection'))

HomePage.select_sub_account_from_overview_section(enterprise_userdata.get('sub_account_selection'))

accountManagementPage.verify_companies_display(company_data, languageMap.get('COMPANY'))

accountManagementPage.verify_company_account_details(company_data, 'account_ledger_balance_T', 'account_available_balance_T', languageMap.get('LEDGER_BALANCE'), languageMap.get('AVAILABLE_BALANCE'))

accountManagementPage.verify_company_account_details_open_tagging_company_selection(company_data, languageMap.get('COMPANY'), 'account_ledger_balance_T', 'account_available_balance_T', languageMap.get('LEDGER_BALANCE'), languageMap.get('AVAILABLE_BALANCE'))

depositPage.click_toggle_btn(languageMap.get('SHOW_YESTERDAYS_DETAILS'))

accountManagementPage.verify_companies_display(company_data, languageMap.get('COMPANY'))

accountManagementPage.verify_company_account_details(company_data, 'account_ledger_balance_T_1', 'account_available_balance_T_1', languageMap.get('LEDGER_BALANCE'), languageMap.get('AVAILABLE_BALANCE'))

accountManagementPage.verify_company_account_details_open_tagging_company_selection(company_data, languageMap.get('COMPANY'),  'account_ledger_balance_T_1', 'account_available_balance_T_1', languageMap.get('LEDGER_BALANCE'), languageMap.get('AVAILABLE_BALANCE'))






