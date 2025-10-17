import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.mb.convergence.util.DataUtils as DataUtils
import com.mb.convergence.cfo.mobile.HomePage
import com.mb.convergence.cfo.mobile.accountmanagement.DepositPage as depositPage
import com.mb.convergence.cfo.mobile.accountmanagement.AccountManagement as accountManagementPage

Map enterprise_details = DataUtils.getUserData1('ACC_DEPOSIT_CA_MOBILE')

Map languageMap = DataUtils.loadLanguageData()

Map enterprise_userdata = ((enterprise_details.get('COMPANY_DETAILS')) as List).get(0)

List enterprise_account_userdata = enterprise_details.get('DEPOSIT_CA')

Map company_data = DataUtils.company_data_list(enterprise_account_userdata)

List company_data_list = company_data.values().flatten()

'Login with PIN flow'
Mobile.callTestCase(findTestCase('Test Cases/CFO/m2e_cfo_mobile_app/May_Release/TC0003_login_flow'), [:], FailureHandling.STOP_ON_FAILURE)

HomePage.select_account(enterprise_userdata.get('account_selection'))

HomePage.select_sub_account_from_overview_section(enterprise_userdata.get('sub_account_selection'))

accountManagementPage.select_specific_company_for_validation(company_data)

accountManagementPage.select_specific_account_for_validation(company_data)

accountManagementPage.verify_page_header(languageMap.ACCOUNT_DETAILS)

accountManagementPage.verify_account_name_for_specific_account(company_data)

accountManagementPage.verify_account_number_for_specific_account(company_data)

accountManagementPage.verify_account_first_details_for_specific_account(company_data, 'account_ledger_balance', languageMap.get('LEDGER_BALANCE'))

accountManagementPage.verify_account_second_details_for_specific_account(company_data, 'account_available_balance', languageMap.get('AVAILABLE_BALANCE'))

accountManagementPage.click_on_more_details(languageMap.MORE_DETAILS)

accountManagementPage.verify_account_details_on_more_details_popup_for_ca(company_data, languageMap.ACCOUNT_DETAILS, languageMap.PRODUCT_NAME, languageMap.ACCOUNT_TYPE, languageMap.HOLD_AMOUNT)

accountManagementPage.verify_float_details_on_more_details_popup_for_ca(company_data, languageMap.FLOAT, languageMap.ONE_FLOAT, languageMap.TWO_FLOAT, languageMap.OTHER_FLOAT, languageMap.TOTAL_FLOAT )