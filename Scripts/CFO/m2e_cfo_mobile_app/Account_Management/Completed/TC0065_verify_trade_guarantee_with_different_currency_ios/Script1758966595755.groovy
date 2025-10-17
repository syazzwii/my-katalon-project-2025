import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.mb.convergence.util.DataUtils as DataUtils
import com.mb.convergence.cfo.mobile.HomePage as HomePage
import com.mb.convergence.cfo.mobile.accountmanagement.DepositPage as DepositPage
import com.mb.convergence.cfo.mobile.accountmanagement.AccountManagement as accountManagementPage

Map enterprise_details = DataUtils.getUserData1('TRADE_GUARANTEE_MOBILE')

Map languageMap = DataUtils.loadLanguageData()

Map enterprise_userdata = ((enterprise_details.get('COMPANY_DETAILS')) as List).get(0)

List enterprise_account_userdata = enterprise_details.get('TRADE_GUARANTEE')

Map company_data = DataUtils.company_data_list(enterprise_account_userdata)

List company_data_list = company_data.values().flatten()

//'Register'
//Mobile.callTestCase(findTestCase('Test Cases/CFO/m2e_cfo_mobile_app/May_Release/TC0002_registration_flow_ios'), [:], FailureHandling.OPTIONAL)

'Login with PIN flow'
Mobile.callTestCase(findTestCase('Test Cases/CFO/m2e_cfo_mobile_app/May_Release/TC0003_login_flow'), [:], FailureHandling.STOP_ON_FAILURE)

HomePage.select_account(enterprise_userdata.get('account_selection'))

HomePage.select_sub_account_from_overview_section(enterprise_userdata.get('sub_account_selection'))

accountManagementPage.verify_page_header(languageMap.TRADE_FINANCE_AND_SERVICE)

accountManagementPage.verify_currency(languageMap.DEFAULT)

accountManagementPage.click_currency_dropdown(enterprise_userdata.get('sub_account_selection'))

accountManagementPage.select_currency('AED','Saudi Arabia')

accountManagementPage.click_apply()

accountManagementPage.verify_currency('AED')

accountManagementPage.verify_acc_details_with_currency(company_data, 'consolidated_outstanding_balance_AED', languageMap.get('CONSOLIDATED_OUTSTANDING_BALANCE'),'AED')
