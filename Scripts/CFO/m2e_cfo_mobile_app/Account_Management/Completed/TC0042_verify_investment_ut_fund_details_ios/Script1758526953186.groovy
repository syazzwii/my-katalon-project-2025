import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.mb.convergence.util.DataUtils

import internal.GlobalVariable

import com.mb.convergence.cfo.mobile.HomePage
import com.mb.convergence.cfo.mobile.accountmanagement.DepositPage as depositPage
import com.mb.convergence.cfo.mobile.accountmanagement.AccountManagement as accountManagementPage
import org.openqa.selenium.WebElement
import com.mb.convergence.cfo.mobile.accountmanagement.FundDetailsPage as fundDetailsPage

Map enterprise_details = DataUtils.getUserData1('INVESTMENTS_UT_MOBILE')

Map languageMap = DataUtils.loadLanguageData()

Map enterprise_userdata = ((enterprise_details.get('COMPANY_DETAILS')) as List).get(0)

List enterprise_account_userdata = enterprise_details.get('INVESTMENT_UT')

Map company_data = DataUtils.company_data_list(enterprise_account_userdata)

List company_data_list = company_data.values().flatten()

'Login with PIN flow'
Mobile.callTestCase(findTestCase('Test Cases/CFO/m2e_cfo_mobile_app/May_Release/TC0003_login_flow'), [:], FailureHandling.STOP_ON_FAILURE)

HomePage.select_account(enterprise_userdata.get('account_selection'))

HomePage.select_sub_account_from_overview_section(enterprise_userdata.get('sub_account_selection'))

accountManagementPage.select_specific_company_for_validation(company_data)

accountManagementPage.select_specific_account_for_validation(company_data)

accountManagementPage.verify_page_header(languageMap.UNIT_TRUST_DETAILS)

Map deposit_details = DataUtils.getUserData1('INVESTMENTS_UT_DETAILS_MY_MOBILE')

List deposit_account_userdata = deposit_details.get('UT_DETAILS')

Map deposit_data = DataUtils.fetch_data_list(deposit_account_userdata, 'data_key')

accountManagementPage.click_individual_details_ut(deposit_data)

accountManagementPage.verify_page_header(languageMap.UNIT_TRUST_FUNDS)

accountManagementPage.verify_individual_details_for_unit_trust(deposit_data)

accountManagementPage.select_specific_ut_for_validation(deposit_data)

accountManagementPage.verify_page_header(languageMap.FUND_DETAILS)

fundDetailsPage.verify_the_ut_last_closing_nav(deposit_data, languageMap.LAST_CLOSING_NAV,'last_closing_nav')

fundDetailsPage.verify_the_ut_currency(deposit_data, languageMap.CURRENCY,'currency')

fundDetailsPage.verify_the_ut_account_number(deposit_data, languageMap.ACCOUNT_NUMBER,'account_number')

fundDetailsPage.verify_the_ut_account_name(deposit_data, languageMap.ACCOUNT_NAME,'fund_id')

fundDetailsPage.verify_the_ut_reinvest_dividend(deposit_data, languageMap.REINVEST_DIVIDEND,'reinvest_dividend')

fundDetailsPage.verify_the_ut_pending_subscription_amount(deposit_data, languageMap.PENDING_SUBSCRIPTION_AMOUNT,'pending_subscription_amount')

fundDetailsPage.verify_the_ut_pending_redemption_units(deposit_data, languageMap.PENDING_REDEMPTION_UNITS,'pending_redemption_units')

fundDetailsPage.verify_the_ut_units_pledged(deposit_data, languageMap.UNITS_PLEDGED,'unit_pledged')

fundDetailsPage.verify_the_ut_unit(deposit_data, languageMap.UNIT,'unit')

fundDetailsPage.verify_the_ut_cost(deposit_data, languageMap.COST,'cost')

fundDetailsPage.verify_the_ut_instruction_on_maturity_date(deposit_data, languageMap.INSTRUCTION_ON_MATURITY_DATE,'instruction_on_maturity_date')



















