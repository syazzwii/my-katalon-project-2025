import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.mb.convergence.util.DataUtils as DataUtils
import com.mb.convergence.cfo.mobile.HomePage
import com.mb.convergence.cfo.mobile.accountmanagement.DepositPage as depositPage
import com.mb.convergence.cfo.mobile.accountmanagement.AccountManagement as accountManagementPage
import org.openqa.selenium.WebElement
import com.mb.convergence.cfo.mobile.accountmanagement.DepositDetails as depositDetailsPage
import com.mb.convergence.cfo.mobile.accountmanagement.AccountDetailsPage as accountDetailsPage

Map enterprise_details = DataUtils.getUserData1('LOANS_FINANCING_RC_MOBILE')

Map languageMap = DataUtils.loadLanguageData()

Map enterprise_userdata = ((enterprise_details.get('COMPANY_DETAILS')) as List).get(0)

List enterprise_account_userdata = enterprise_details.get('LOANS_FINANCE_RC')

Map company_data = DataUtils.company_data_list(enterprise_account_userdata)

List company_data_list = company_data.values().flatten()

'Login with PIN flow'
Mobile.callTestCase(findTestCase('Test Cases/CFO/m2e_cfo_mobile_app/May_Release/TC0003_login_flow'), [:], FailureHandling.STOP_ON_FAILURE)

HomePage.select_account(enterprise_userdata.get('account_selection'))

HomePage.select_sub_account_from_overview_section(enterprise_userdata.get('sub_account_selection'))

accountManagementPage.select_specific_company_for_validation(company_data)

accountManagementPage.verify_rc_account_details(company_data)

accountManagementPage.select_specific_account_for_validation(company_data)

accountManagementPage.verify_page_header(languageMap.ACCOUNT_DETAILS)

accountManagementPage.verify_account_name_for_specific_account(company_data)

accountManagementPage.verify_account_number_for_specific_account(company_data)

accountManagementPage.verify_account_first_details_for_specific_account(company_data, 'drawdown_amount', languageMap.get('DRAWDOWN_AMOUNT'))

accountManagementPage.verify_account_second_details_for_specific_account(company_data, 'outstanding_balance', languageMap.get('OUTSTANDING_BALANCE'))

accountDetailsPage.verify_expand_details(company_data,languageMap.PRODUCT_NAME,'product_name')

accountDetailsPage.verify_expand_details(company_data,languageMap.PRODUCT_TYPE,'product_type')

accountDetailsPage.verify_expand_details(company_data,languageMap.REVOLVING_CREDIT_TYPE,'revolving_credit_type')

accountDetailsPage.verify_expand_details(company_data,languageMap.WORK_ITEM_NUMBER,'work_item_number')

accountDetailsPage.verify_expand_details(company_data,languageMap.MATURITY_DATE,'maturity_date')


