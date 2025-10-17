import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.mb.convergence.cfo.mobile.HomePage
import com.mb.convergence.cfo.mobile.accountmanagement.AccountManagement as accountManagementPage
import com.mb.convergence.cfo.mobile.accountmanagement.DepositPage as depositPage
import com.mb.convergence.util.DataUtils as DataUtils

Map enterprise_details = DataUtils.getUserData1('TRADE_GUARANTEE_MOBILE')

Map languageMap = DataUtils.loadLanguageData()

Map enterprise_userdata = ((enterprise_details.get('COMPANY_DETAILS')) as List).get(0)

List enterprise_account_userdata = enterprise_details.get('TRADE_GUARANTEE')

Map company_data = DataUtils.company_data_list(enterprise_account_userdata)

//'Register'
//Mobile.callTestCase(findTestCase('Test Cases/CFO/m2e_cfo_mobile_app/May_Release/TC0002_registration_flow_ios'), [:], FailureHandling.OPTIONAL)

'Login with PIN flow'
Mobile.callTestCase(findTestCase('Test Cases/CFO/m2e_cfo_mobile_app/May_Release/TC0003_login_flow'), [:], FailureHandling.STOP_ON_FAILURE)

HomePage.select_account(enterprise_userdata.get('account_selection'))

HomePage.select_sub_account_from_overview_section(enterprise_userdata.get('sub_account_selection'))

accountManagementPage.verify_page_header(languageMap.TRADE_FINANCE_AND_SERVICE)

accountManagementPage.verify_companies_display(company_data, languageMap.get('COMPANY'))

accountManagementPage.verify_company_account_details_open_tagging_company_selection(company_data,  languageMap.get('COMPANY'), 'item', 'outstanding_balance_t_1', languageMap.get('ITEM'), languageMap.get('OUTSTANDING_BALANCE'))
