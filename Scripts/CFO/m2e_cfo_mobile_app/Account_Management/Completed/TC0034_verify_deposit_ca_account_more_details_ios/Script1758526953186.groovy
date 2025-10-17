import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.mb.convergence.util.DataUtils as DataUtils
import com.mb.convergence.cfo.mobile.HomePage
import com.mb.convergence.cfo.mobile.accountmanagement.DepositPage as depositPage
import com.mb.convergence.cfo.mobile.accountmanagement.AccountManagement as accountManagementPage
import com.mb.convergence.cfo.mobile.accountmanagement.AccountDetailsPage as accountDetailsPage
import com.mb.convergence.cfo.mobile.accountmanagement.MoreDetailsPage as moreDetailsPage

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

accountManagementPage.click_on_more_details(languageMap.MORE_DETAILS)

moreDetailsPage.verify_account_title_name_on_more_details(company_data)

moreDetailsPage.verify_account_name_on_more_details(company_data, languageMap.PRODUCT_NAME, 'account_name')

moreDetailsPage.verify_account_type_on_more_details(company_data, languageMap.ACCOUNT_TYPE,'account_type')

moreDetailsPage.verify_hold_amount_on_more_details(company_data, languageMap.HOLD_AMOUNT, 'hold_amount')

moreDetailsPage.verify_one_day_float_on_more_details(company_data, languageMap.ONE_FLOAT, 'one_day_float' )

moreDetailsPage.verify_two_day_float_on_more_details(company_data, languageMap.TWO_FLOAT, 'two_day_float')

moreDetailsPage.verify_other_float_on_more_details(company_data, languageMap.OTHER_FLOAT, 'other_float')

moreDetailsPage.verify_total_float_of_the_popup(company_data, languageMap.TOTAL_FLOAT, 'total_float')
