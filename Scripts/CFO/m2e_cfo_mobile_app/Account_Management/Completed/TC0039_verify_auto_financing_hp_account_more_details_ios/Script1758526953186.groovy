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

Map enterprise_details = DataUtils.getUserData1('AUTO_FINANCING_HP_MOBILE')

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

accountManagementPage.select_specific_account_for_validation(company_data)

accountManagementPage.verify_page_header(languageMap.ACCOUNT_DETAILS)

accountManagementPage.click_on_more_details(languageMap.MORE_DETAILS)

Map hp_details = DataUtils.getUserData1('HP_DETAILS_MY_MOBILE')

List deposit_account_userdata = hp_details.get('HP_DETAILS')

Map hp_data = DataUtils.fetch_data_list(deposit_account_userdata, 'data_key')

accountDetailsPage.verify_expand_details(hp_data,languageMap.PRODUCT_NAME,"product_name")

accountDetailsPage.verify_expand_details(hp_data,languageMap.PRODUCT_TYPE,"product_type")

accountDetailsPage.verify_expand_details(hp_data,languageMap.VEHICLE_REG_SERIAL_NUMBER,"vehicle_reg_no")

accountDetailsPage.verify_expand_details(hp_data,languageMap.FINANCING_PERIOD,"financing_period")

accountDetailsPage.verify_expand_details(hp_data,languageMap.INTEREST_RATE,"interest_rate")

accountDetailsPage.verify_expand_details(hp_data,languageMap.MONTHLY_INSTALMENT,"monthly_instalment")

accountDetailsPage.verify_expand_details(hp_data,languageMap.AMOUNT_DUE,"amount_due")

accountDetailsPage.verify_expand_details(hp_data,languageMap.NUMBER_OF_INSTALMENTS_PAID,"number_of_instalment_paid")

accountDetailsPage.verify_expand_details(hp_data,languageMap.NUMBER_OF_MONTHS_DUE,"number_of_months_due")

accountDetailsPage.verify_expand_details(hp_data,languageMap.INSTALMENT_DUE,"instalment_due")

accountDetailsPage.verify_expand_details(hp_data,languageMap.OVERDUE_INTEREST,"overdue_interest")

accountDetailsPage.verify_expand_details(hp_data,languageMap.OTHER_CHARGES,"other_charges")

accountDetailsPage.verify_expand_details(hp_data,languageMap.SETTLEMENT_AMOUNT_AS_OF_TODAY,"settlement_amount_as_today")

accountDetailsPage.verify_expand_details(hp_data,languageMap.NEXT_INSTALMENT_DUE_DATE,"next_instalment_due_date")

accountDetailsPage.verify_expand_details(hp_data,languageMap.DUE_DATE,"due_date")

accountDetailsPage.verify_expand_details(hp_data,languageMap.SETTLEMENT_AMOUNT,"settlement_amount")





