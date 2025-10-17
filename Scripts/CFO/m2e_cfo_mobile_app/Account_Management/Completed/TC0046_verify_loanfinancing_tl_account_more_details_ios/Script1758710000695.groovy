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

Map enterprise_details = DataUtils.getUserData1('LOANS_FINANCING_TL_MOBILE')

Map languageMap = DataUtils.loadLanguageData()

Map enterprise_userdata = ((enterprise_details.get('COMPANY_DETAILS')) as List).get(0)

List enterprise_account_userdata = enterprise_details.get('LOANS_FINANCE_TL')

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

Map tl_details = DataUtils.getUserData1('TERMLOAN_DETAILS_MY_MOBILE')

List deposit_account_userdata = tl_details.get('TERMLOAN_DETAILS')

Map tl_data = DataUtils.fetch_data_list(deposit_account_userdata, 'data_key')

accountDetailsPage.verify_expand_details(tl_data,languageMap.PRODUCT_NAME,"product_name")

accountDetailsPage.verify_expand_details(tl_data,languageMap.PRODUCT_TYPE,"product_type")

accountDetailsPage.verify_expand_details(tl_data,languageMap.TERM,"term")

accountDetailsPage.verify_expand_details(tl_data,languageMap.INSTALMENT_AMOUNT,"instalment_amount")

accountDetailsPage.verify_expand_details(tl_data,languageMap.INSTALMENT_DUE_DATE,"instalment_due_date")

accountDetailsPage.verify_expand_details(tl_data,languageMap.INSTALMENT_FREQUENCY,"instalment_frequency")

accountDetailsPage.verify_expand_details(tl_data,languageMap.PROFIT_RATE,"profit_rate")

accountDetailsPage.verify_expand_details(tl_data,languageMap.PROFIT_FREQUENCY,"profit_frequency")

accountDetailsPage.verify_expand_details(tl_data,languageMap.PROFIT_DUE_DATE,"profit_due_date")

accountDetailsPage.verify_expand_details(tl_data,languageMap.OUTSTANDING_PROGRESSIVE_PROFIT,"outstanding _progressive_profit")

accountDetailsPage.verify_expand_details(tl_data,languageMap.OUTSTANDING_COST_OF_FINANCE,"outstanding_cost_of_finance")

accountDetailsPage.verify_expand_details(tl_data,languageMap.FIIRST_DRAWDOWN_DATE,"first_drawdown_date")

accountDetailsPage.verify_expand_details(tl_data,languageMap.LAST_DRAWDOWN_DATE,"last_drawdown_date")

accountDetailsPage.verify_expand_details(tl_data,languageMap.PAYMENT_OPTION,"payment_option")

accountDetailsPage.verify_expand_details(tl_data,languageMap.PAYMENT_IN_ADVANCE,"payment_in_advance")

accountDetailsPage.verify_expand_details(tl_data,languageMap.SELLING_PRICE,"selling_price")

accountDetailsPage.verify_expand_details(tl_data,languageMap.PROFIT_ON_COST_OF_FUNDS,"profit_on_cost_of_funds")

accountDetailsPage.verify_expand_details(tl_data,languageMap.MISCELLANEOUS_CHARGES,"miscellaneous_charges")

accountDetailsPage.verify_expand_details(tl_data,languageMap.LATE_PAYMENT_CHARGES,"late_payment_charges")




