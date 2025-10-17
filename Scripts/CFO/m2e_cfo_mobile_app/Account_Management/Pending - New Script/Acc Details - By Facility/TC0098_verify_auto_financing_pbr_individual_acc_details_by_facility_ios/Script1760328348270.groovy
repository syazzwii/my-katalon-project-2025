import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.mb.convergence.util.DataUtils as DataUtils
import com.mb.convergence.cfo.mobile.HomePage as HomePage
import com.mb.convergence.cfo.mobile.accountmanagement.DepositPage as depositPage
import com.mb.convergence.cfo.mobile.accountmanagement.AccountManagement as accountManagementPage
import com.mb.convergence.cfo.mobile.accountmanagement.MasterAccountDetailsPage as masterAccountDetailsPage
import com.mb.convergence.cfo.mobile.accountmanagement.Accounts as accountsPage
import com.mb.convergence.cfo.mobile.accountmanagement.AccountDetailsPage as accountDetailsPage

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

accountManagementPage.select_specific_company_for_validation(company_data)

masterAccountDetailsPage.select_specific_master_account_for_validation(company_data)

Map account_details = DataUtils.getUserData1('AUTO_FINANCING_FACILITY_PBR_MOBILE')

List account_userdata = account_details.get('AF_FACILITY')

Map account_data = DataUtils.fetch_data_list(account_userdata, 'data_key')

int total_accounts_count = accountsPage.get_total_funds_for_account(account_data, "account_number")

masterAccountDetailsPage.verify_page_header(languageMap.MASTER_ACCOUNT_DETAILS)

masterAccountDetailsPage.click_on_accounts_button(total_accounts_count, languageMap.ACCOUNT, languageMap.ACCOUNTS)

accountsPage.select_specific_account_number_for_validation(account_data)

accountManagementPage.verify_page_header(languageMap.ACCOUNT_DETAILS)

accountManagementPage.verify_account_name_for_specific_account(account_data)

accountManagementPage.verify_account_first_details_for_specific_account(account_data, 'financed_amount', languageMap.get('FINANCED_AMOUNT'))

accountManagementPage.verify_account_second_details_for_specific_account(account_data, 'settlement_amount', languageMap.get('SETTLEMENT_AMOUNT'))

masterAccountDetailsPage.verify_expand_detail(account_data,languageMap.PURCHASED_PRICE,"purchased_price")

masterAccountDetailsPage.verify_expand_detail(account_data,languageMap.AMOUNT_DUE,"amount_due_ac")

masterAccountDetailsPage.verify_expand_detail(account_data,languageMap.PENALTY_AMOUNT,"penalty_amount")

masterAccountDetailsPage.verify_expand_detail(account_data,languageMap.OUTSTANDING_BALANCE,"outstanding_balance_ac")

masterAccountDetailsPage.verify_expand_detail(account_data,languageMap.ENGINE_NUMBER,"engine_number")

masterAccountDetailsPage.verify_expand_detail(account_data,languageMap.CHASSIS_NUMBER,"chassis_number")

masterAccountDetailsPage.verify_expand_detail(account_data,languageMap.NUMBER_OF_DAYS,"number_of_days")

masterAccountDetailsPage.verify_expand_detail(account_data,languageMap.EXPIRY_DATE,"expiry_date_ac")

masterAccountDetailsPage.verify_expand_detail(account_data,languageMap.UNIT_STATUS,"unit_status")

masterAccountDetailsPage.verify_expand_detail(account_data,languageMap.DATE_FINANCED,"date_financed")






