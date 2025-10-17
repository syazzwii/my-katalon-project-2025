import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.mb.convergence.util.DataUtils as DataUtils
import com.mb.convergence.cfo.mobile.HomePage
import com.mb.convergence.cfo.mobile.accountmanagement.DepositPage as depositPage
import com.mb.convergence.cfo.mobile.accountmanagement.AccountManagement as accountManagementPage

Map enterprise_details = DataUtils.getUserData1('AUTO_FINANCING_PBR_MOBILE')

Map languageMap = DataUtils.loadLanguageData()

Map enterprise_userdata = ((enterprise_details.get('COMPANY_DETAILS')) as List).get(0)

List enterprise_account_userdata = enterprise_details.get('AUTO_FINANCE_FACILITY')

Map company_data = DataUtils.company_data_list(enterprise_account_userdata)

List company_data_list = company_data.values().flatten()

'Login with PIN flow'
Mobile.callTestCase(findTestCase('Test Cases/CFO/m2e_cfo_mobile_app/May_Release/TC0003_login_flow'), [:], FailureHandling.STOP_ON_FAILURE)

HomePage.select_account(enterprise_userdata.get('account_selection'))

HomePage.select_sub_account_from_overview_section(enterprise_userdata.get('sub_account_selection'))

accountManagementPage.select_account_type(languageMap.VIEW_BY, languageMap.FACILITY)

depositPage.click_toggle_btn(languageMap.get('SHOW_YESTERDAYS_DETAILS'))

'verifying search with company name'
accountManagementPage.verify_no_of_search_results_for_companyname(company_data, 3)

String invalid_search_String = "abc"
accountManagementPage.search(invalid_search_String)
int actual_records = accountManagementPage.get_no_of_search_results(invalid_search_String)
int expected  = accountManagementPage.get_no_of_matches_in_excel(company_data_list, 'company_name', invalid_search_String)
accountManagementPage.verify_no_of_search_result(expected, invalid_search_String)
accountManagementPage.clear_search_txt()

'verifying search with account name for opentagging'
String companyName = accountManagementPage.select_specific_company_for_search(company_data, languageMap.COMPANY)
String search_string = accountManagementPage.get_search_string(company_data, "master_account_name", 3)
accountManagementPage.search(search_string)
int actual_records1 = accountManagementPage.get_no_of_search_results(search_string)
String companyNameFromExcel = accountManagementPage.fetch_details_from_excel_for_selected_company(company_data, companyName)
int expected_records1 = accountManagementPage.get_matched_results_for_selected_company_from_excel(company_data_list, companyNameFromExcel, "master_account_name", search_string)
accountManagementPage.verify_no_of_search_result_for_opentagging(actual_records1, expected_records1, search_string)
accountManagementPage.clear_search_txt()

'verifying search with account number for opentagging'
String search_string2 = accountManagementPage.get_search_string(company_data, "master_account_no", 3)
accountManagementPage.search(search_string2)
int actual_records2 = accountManagementPage.get_no_of_search_results(search_string2)
String companyNameFromExcel2 = accountManagementPage.fetch_details_from_excel_for_selected_company(company_data, companyName)
int expected_records2 = accountManagementPage.get_matched_results_for_selected_company_from_excel(company_data_list, companyNameFromExcel2, "master_account_no", search_string2)
accountManagementPage.verify_no_of_search_result_for_opentagging(actual_records2, expected_records2, search_string2)
accountManagementPage.clear_search_txt()

String invalid_search_String1 = "abc"
accountManagementPage.search(invalid_search_String1)
int actual_records3 = accountManagementPage.get_no_of_search_results(invalid_search_String1)
int expected_records3 = accountManagementPage.get_no_of_matches_in_excel(company_data_list, "master_account_no", invalid_search_String1)
accountManagementPage.verify_no_of_search_result_for_opentagging(actual_records3, expected_records3, invalid_search_String1)
accountManagementPage.clear_search_txt()


