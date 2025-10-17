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
import com.mb.convergence.cfo.mobile.accountmanagement.MasterAccountDetailsPage as masterAccountDetailsPage


Map enterprise_details = DataUtils.getUserData1('AUTO_FINANCING_PBR_MOBILE')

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

//masterAccountDetailsPage.verify_master_account_details(company_data)

masterAccountDetailsPage.select_specific_master_account_for_validation(company_data)

masterAccountDetailsPage.verify_page_header(languageMap.MASTER_ACCOUNT_DETAILS)

masterAccountDetailsPage.verify_master_account_number_for_specific_account(company_data)

masterAccountDetailsPage.verify_account_first_details_for_specific_account(company_data, 'facility_limit', languageMap.get('FACILITY_LIMITS'))

masterAccountDetailsPage.verify_account_second_details_for_specific_account(company_data, 'total_financed_amount', languageMap.get('TOTAL_FINANCED_AMOUNT'))

masterAccountDetailsPage.verify_account_second_details_for_specific_account(company_data, 'total_settlement_amount', languageMap.get('TOTAL_SETTLEMENT_AMOUNT'))

masterAccountDetailsPage.click_on_more_details(languageMap.MORE_DETAILS)

Map pbr_details = DataUtils.getUserData1('PBR_DETAILS_MY_MOBILE')

List deposit_account_userdata = pbr_details.get('PBR_DETAILS')

Map pbr_data = DataUtils.fetch_data_list(deposit_account_userdata, 'data_key')

masterAccountDetailsPage.verify_expand_detail(pbr_data,languageMap.PRODUCT_NAME,"product_name")

masterAccountDetailsPage.verify_expand_detail(pbr_data,languageMap.PRODUCT_TYPE,"product_type")

masterAccountDetailsPage.verify_expand_detail(pbr_data,languageMap.NUMBER_OF_ACCOUNTS,"number_of_accounts")

masterAccountDetailsPage.verify_expand_detail(pbr_data,languageMap.CONSOLIDATED_UNUTILISED_AMOUNT,"consolidated_unutilised_amount")

masterAccountDetailsPage.verify_expand_detail(pbr_data,languageMap.NUMBER_OF_DAYS_ALLOWED,"number_of_days_allowed")

masterAccountDetailsPage.verify_expand_detail(pbr_data,languageMap.TOTAL_PENALTY,"total_penalty")

masterAccountDetailsPage.verify_expand_detail(pbr_data,languageMap.TOTAL_UNIT_EXPIRED,"total_unit_expired")

masterAccountDetailsPage.verify_expand_detail(pbr_data,languageMap.DATE_APPROVED,"date_approved")

masterAccountDetailsPage.verify_expand_detail(pbr_data,languageMap.PBR_STATUS,"pbr_status")





