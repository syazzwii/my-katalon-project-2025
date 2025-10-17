import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.mb.convergence.util.DataUtils

import internal.GlobalVariable

import com.mb.convergence.cfo.mobile.HomePage
import com.mb.convergence.cfo.mobile.accountmanagement.DepositPage as depositPage
import com.mb.convergence.cfo.mobile.accountmanagement.AccountManagement as accountManagementPage
import org.openqa.selenium.WebElement
import com.mb.convergence.cfo.mobile.accountmanagement.DepositDetails as depositDetailsPage

Map enterprise_details = DataUtils.getUserData1('ACC_DEPOSIT_FD_MOBILE')

Map languageMap = DataUtils.loadLanguageData()

Map enterprise_userdata = ((enterprise_details.get('COMPANY_DETAILS')) as List).get(0)

List enterprise_account_userdata = enterprise_details.get('DEPOSIT_FD')

Map company_data = DataUtils.company_data_list(enterprise_account_userdata)

List company_data_list = company_data.values().flatten()

'Login with PIN flow'
Mobile.callTestCase(findTestCase('Test Cases/CFO/m2e_cfo_mobile_app/May_Release/TC0003_login_flow'), [:], FailureHandling.STOP_ON_FAILURE)

HomePage.select_account(enterprise_userdata.get('account_selection'))

HomePage.select_sub_account_from_overview_section(enterprise_userdata.get('sub_account_selection'))

accountManagementPage.select_specific_company_for_validation(company_data)

accountManagementPage.select_specific_account_for_validation(company_data)

accountManagementPage.verify_page_header(languageMap.FIXED_DEPOSIT_DETAILS)

Map deposit_details = DataUtils.getUserData1('DEPOSIT_DETAILS_MY_MOBILE')

List deposit_account_userdata = deposit_details.get('DEPOSIT_DETAILS')

Map deposit_data = DataUtils.fetch_data_list(deposit_account_userdata, 'data_key')

accountManagementPage.click_individual_details_button()

accountManagementPage.verify_page_header(languageMap.DEPOSITS)

accountManagementPage.verify_individual_details_for_account(deposit_data, "principal_amount", "maturity_date")

accountManagementPage.select_specific_deposit_for_validation(deposit_data)

accountManagementPage.verify_page_header(languageMap.DEPOSIT_DETAILS)

depositDetailsPage.verify_the_deposit_currency(deposit_data, languageMap.CURRENCY,'currency')

depositDetailsPage.verify_the_deposit_placement_date(deposit_data, languageMap.PLACEMENT_DATE,'placement_date')

depositDetailsPage.verify_the_deposit_tenure(deposit_data, languageMap.TENURE, 'tenure')

depositDetailsPage.verify_the_deposit_interest_rate(deposit_data, languageMap.INTEREST_RATE,'interest_rate')

depositDetailsPage.verify_the_deposit_maturity_interest(deposit_data, languageMap.MATURITY_INTEREST,'maturity_interest')

depositDetailsPage.verify_the_deposit_maturity_date(deposit_data, languageMap.MATURITY_DATE,'maturity_date')

depositDetailsPage.verify_the_deposit_instruction_on_maturity(deposit_data, languageMap.INSTRUCTION_ON_MATURITY, 'instruction_on_maturity')

depositDetailsPage.verify_the_deposit_interest_payment_mode(deposit_data, languageMap.INTEREST_PAYMENT_MODE,'interest_payment_mode')















