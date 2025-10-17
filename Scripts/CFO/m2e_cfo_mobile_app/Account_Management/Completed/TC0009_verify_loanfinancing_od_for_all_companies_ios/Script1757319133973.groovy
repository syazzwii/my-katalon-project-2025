import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.mb.convergence.util.DataUtils as DataUtils
import com.mb.convergence.cfo.mobile.HomePage
import com.mb.convergence.cfo.mobile.accountmanagement.DepositPage as depositPage
import com.mb.convergence.cfo.mobile.accountmanagement.AccountManagement as accountManagementPage


Map enterprise_details = DataUtils.getUserData1('LOANS_FINANCING_OD_MOBILE')

Map languageMap = DataUtils.loadLanguageData()

Map enterprise_userdata = ((enterprise_details.get('COMPANY_DETAILS')) as List).get(0)

List enterprise_account_userdata = enterprise_details.get('LOANS_FINANCE_OD')

Map company_data = DataUtils.company_data_list(enterprise_account_userdata)

'Login with PIN flow'
Mobile.callTestCase(findTestCase('Test Cases/CFO/m2e_cfo_mobile_app/May_Release/TC0003_login_flow'), [:], FailureHandling.STOP_ON_FAILURE)

HomePage.select_account(enterprise_userdata.get('account_selection'))

HomePage.select_sub_account_from_overview_section(enterprise_userdata.get('sub_account_selection'))

accountManagementPage.verify_companies_display(company_data, languageMap.get('COMPANY'))

accountManagementPage.verify_company_account_details(company_data, 'overdraft_limit', 'utilised_amount', languageMap.get('OVERDRAFT_LIMIT'), languageMap.get('UTILISED_AMOUNT'))

accountManagementPage.verify_company_account_details_open_tagging_company_selection(company_data, languageMap.get('COMPANY'),'overdraft_limit', 'utilised_amount', languageMap.get('OVERDRAFT_LIMIT'), languageMap.get('UTILISED_AMOUNT'))




