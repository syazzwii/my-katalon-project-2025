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

Map enterprise_details = DataUtils.getUserData1('AUTO_FINANCING_PBR_MOBILE')

Map languageMap = DataUtils.loadLanguageData()

Map enterprise_userdata = ((enterprise_details.get('COMPANY_DETAILS')) as List).get(0)

List enterprise_account_userdata = enterprise_details.get('AUTO_FINANCE')

Map company_data = DataUtils.company_data_list(enterprise_account_userdata)

List company_data_list = company_data.values().flatten()

'Login with PIN flow'
Mobile.callTestCase(findTestCase('Test Cases/CFO/m2e_cfo_mobile_app/May_Release/TC0003_login_flow'), [:], FailureHandling.STOP_ON_FAILURE)

HomePage.select_account(enterprise_userdata.get('account_selection'))

HomePage.select_sub_account_from_overview_section(enterprise_userdata.get('sub_account_selection'))

accountManagementPage.select_specific_company_for_validation(company_data)

accountManagementPage.verify_payment_before_registration_account_details(company_data)

accountManagementPage.select_specific_account_for_validation(company_data)

accountManagementPage.verify_page_header(languageMap.ACCOUNT_DETAILS)

accountManagementPage.verify_account_name_for_specific_account(company_data)

accountManagementPage.verify_account_number_for_specific_pbr_account(company_data)

accountManagementPage.verify_account_first_details_for_specific_account(company_data, 'financed_amount', languageMap.get('FINANCED_AMOUNT'))

accountManagementPage.verify_account_second_details_for_specific_account(company_data, 'settlement_amount', languageMap.get('SETTLEMENT_AMOUNT'))

//ADD DETAILS
Map pbr_details = DataUtils.getUserData1('PBR_DETAILS_MY_MOBILE')

List deposit_account_userdata = pbr_details.get('PBR_DETAILS')

Map pbr_data = DataUtils.fetch_data_list(deposit_account_userdata, 'data_key')

accountDetailsPage.verify_expand_details(pbr_data,languageMap.PURCHASED_PRICE,"purchased_price")

accountDetailsPage.verify_expand_details(pbr_data,languageMap.AMOUNT_DUE,"amount_due")

accountDetailsPage.verify_expand_details(pbr_data,languageMap.PENALTY_AMOUNT,"penalty_amount")

accountDetailsPage.verify_expand_details(pbr_data,languageMap.OUTSTANDING_BALANCE,"outstanding_balance")

accountDetailsPage.verify_expand_details(pbr_data,languageMap.ENGINE_NUMBER,"engine_number")

accountDetailsPage.verify_expand_details(pbr_data,languageMap.CHASSIS_NUMBER,"chassis_number")

accountDetailsPage.verify_expand_details(pbr_data,languageMap.NUMBER_OF_DAYS,"number_of_days")

accountDetailsPage.verify_expand_details(pbr_data,languageMap.EXPIRY_DATE,"expiry_date")

accountDetailsPage.verify_expand_details(pbr_data,languageMap.UNIT_STATUS,"unit_status")

accountDetailsPage.verify_expand_details(pbr_data,languageMap.DATE_FINANCED,"date_financed")


