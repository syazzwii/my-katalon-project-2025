import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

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

Map enterprise_details = DataUtils.getUserData1('AUTO_FINANCING_FS_MOBILE')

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

Map account_details = DataUtils.getUserData1('AUTO_FINANCING_FACILITY_FS_MOBILE')

List account_userdata = account_details.get('AF_FACILITY')

Map account_data = DataUtils.fetch_data_list(account_userdata, 'data_key')

int total_accounts_count = accountsPage.get_total_funds_for_account(account_data, "account_no")

masterAccountDetailsPage.verify_page_header(languageMap.MASTER_ACCOUNT_DETAILS)

masterAccountDetailsPage.click_on_accounts_button(total_accounts_count, languageMap.ACCOUNT, languageMap.ACCOUNTS)

accountsPage.verify_account_details(account_data)

