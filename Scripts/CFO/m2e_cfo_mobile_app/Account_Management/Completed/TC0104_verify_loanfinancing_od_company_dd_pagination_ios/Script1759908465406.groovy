import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.mb.convergence.util.DataUtils as DataUtils
import com.mb.convergence.cfo.mobile.HomePage
import com.mb.convergence.cfo.mobile.accountmanagement.DepositPage as depositPage
import com.mb.convergence.cfo.mobile.accountmanagement.AccountManagement as accountManagementPage
import com.mb.convergence.cfo.mobile.accountmanagement.AccountDetailsPage as accountDetailsPage
import com.mb.convergence.cfo.mobile.accountmanagement.MoreDetailsPage as moreDetailsPage
import com.mb.convergence.cfo.mobile.accountmanagement.AccountManagement as accountManagementPage

Map enterprise_details = DataUtils.getUserData1('LOANS_FINANCING_OD_MOBILE')

Map languageMap = DataUtils.loadLanguageData()

Map enterprise_userdata = ((enterprise_details.get('COMPANY_DETAILS')) as List).get(0)

List enterprise_account_userdata = enterprise_details.get('LOANS_FINANCE_OD')

Map company_data = DataUtils.company_data_list(enterprise_account_userdata)

List company_data_list = company_data.values().flatten()

'Login with PIN flow'
Mobile.callTestCase(findTestCase('Test Cases/CFO/m2e_cfo_mobile_app/May_Release/TC0003_login_flow'), [:], FailureHandling.STOP_ON_FAILURE)

HomePage.select_account(enterprise_userdata.get('account_selection'))

HomePage.select_sub_account_from_overview_section(enterprise_userdata.get('sub_account_selection'))

int company_count = accountManagementPage.get_company_names(company_data)

accountManagementPage.click_company_dd(languageMap.get('COMPANY'))

accountManagementPage.verify_pagination_field_present(company_count)

accountManagementPage.verify_pagination_content(company_count)

accountManagementPage.verify_last_page_of_pagination_for_company_list(company_data, company_count)

accountManagementPage.verify_first_page_of_pagination_for_company_list(company_data)

