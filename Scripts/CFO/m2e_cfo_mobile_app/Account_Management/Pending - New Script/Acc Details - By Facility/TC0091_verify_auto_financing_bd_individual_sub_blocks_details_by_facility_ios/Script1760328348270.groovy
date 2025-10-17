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
import com.mb.convergence.cfo.mobile.accountmanagement.Sub_BlocksPage as sub_BlocksPage
import com.mb.convergence.cfo.mobile.accountmanagement.AgreementDetailsPage as agreementDetailsPage

Map enterprise_details = DataUtils.getUserData1('AUTO_FINANCING_BD_MOBILE')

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

Map account_details = DataUtils.getUserData1('AUTO_FINANCING_FACILITY_BD_MOBILE')

List account_userdata = account_details.get('AF_FACILITY')

Map account_data = DataUtils.fetch_data_list(account_userdata, 'data_key')

int total_accounts_count = accountsPage.get_total_funds_for_account(account_data, "account_number")

masterAccountDetailsPage.verify_page_header(languageMap.MASTER_ACCOUNT_DETAILS)

masterAccountDetailsPage.click_on_accounts_button(total_accounts_count, languageMap.ACCOUNT, languageMap.ACCOUNTS)

accountsPage.select_specific_account_number_for_validation(account_data)

Map sub_blocks_details = DataUtils.getUserData1('AF_FACILITY_BD_SUB_BLOCKS_MOBILE')

List sub_blocks_userdata = sub_blocks_details.get('AF_SUB_BLOCKS')

Map sub_blocks_data = DataUtils.fetch_data_list(sub_blocks_userdata, 'data_key')

int total_sub_blocks_count = sub_BlocksPage.get_total_sub_blocks_for_account(sub_blocks_data, "sub_block_name")

accountDetailsPage.verify_page_header(languageMap.ACCOUNT_DETAILS)

accountDetailsPage.click_on_sub_blocks_button(total_sub_blocks_count, languageMap.SUB_BLOCK, languageMap.SUB_BLOCKS)

sub_BlocksPage.verify_page_header(languageMap.SUB_BLOCKS)

sub_BlocksPage.select_specific_sub_blocks_for_validation(sub_blocks_data)

agreementDetailsPage.verify_page_header(languageMap.AGREEMENT_DETAILS)

agreementDetailsPage.verify_account_name_for_specific_account(sub_blocks_data)

agreementDetailsPage.verify_account_first_details_for_specific_account(sub_blocks_data, 'financed_amount', languageMap.get('FINANCED_AMOUNT'))

agreementDetailsPage.verify_account_second_details_for_specific_account(sub_blocks_data, 'outstanding_balance', languageMap.get('OUTSTANDING_BALANCE'))

agreementDetailsPage.verify_expand_detail(sub_blocks_data,languageMap.UTILISED_AMOUNT,"utilised_amount")

agreementDetailsPage.verify_expand_detail(sub_blocks_data,languageMap.NUMBER_OF_INSTALMENT_PAID,"number_of_instalment_paid")

agreementDetailsPage.verify_expand_detail(sub_blocks_data,languageMap.NUMBER_OF_INSTALMENT_IN_ARREARS,"number_of_instalment_in_arrears")

agreementDetailsPage.verify_expand_detail(sub_blocks_data,languageMap.AMOUNT_IN_ARREARS,"amount_in_arrears")

agreementDetailsPage.verify_expand_detail(sub_blocks_data,languageMap.DUE_DATE,"due_date")

agreementDetailsPage.verify_expand_detail(sub_blocks_data,languageMap.AGREEMENT_STATUS,"agreement_status")



