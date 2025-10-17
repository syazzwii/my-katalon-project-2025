import com.mb.convergence.cfo.mobile.EnableBiometricIdPage as EnableBiometricIdPage
import com.mb.convergence.cfo.mobile.EnterPinPage as EnterPinPage
import com.mb.convergence.cfo.mobile.LoginPage as LoginPage
import com.mb.convergence.cfo.mobile.ProfileNamePage as ProfileNamePage
import com.mb.convergence.cfo.mobile.Secure2UActivationPage as Secure2UActivationPage
import com.mb.convergence.cfo.mobile.SecurityQuestionPage as SecurityQuestionPage
import com.mb.convergence.cfo.mobile.StartPage as StartPage
import com.mb.convergence.util.mobile.DataUtils as DataUtils
import internal.GlobalVariable as GlobalVariable

Map<String, Map> allUsers = DataUtils.getUserRegistration(GlobalVariable.DATA_FILE_NAME)

Map<String, String> user_details = allUsers.get('USER_3')

Map<String, String> system_language = DataUtils.loadLanguageData(GlobalVariable.LANGUAGE)

'Click "Login" button'
StartPage.click_login(system_language.get('LOGIN'))

'Click country selection'
LoginPage.click_select_country(system_language.get('SELECT_COUNTRY'))

'Choose country'
//LoginPage.choose_country(user_details.get('COUNTRY'))
//LoginPage.choose_country("Malaysia")
LoginPage.choose_country('MALAYSIA')

'Enter user id'
LoginPage.enter_userId(user_details.get('FULL_USER_ID'), system_language.get('ENTER_USER_ID'))

'Enter password'
LoginPage.enter_password(user_details.get('PASSWORD'), system_language.get('ENTER_PASSWORD'))

'Click term and conditions checkboard'
LoginPage.click_tnc(system_language.get('I_HAVE_READ_AND_ACCEPT_THE_M2E_TERMS_AND_CONDITIONS'))

'Click login button'
LoginPage.click_login(system_language.get('LOGIN'))

'Click link to device'
LoginPage.click_link(system_language.get('LINK'))

'Create 6 digit PIN'
EnterPinPage.enter_pin(user_details.get('PIN'))

EnterPinPage.tap_keyboard_OK()

'Confirm 6 digit PIN'
EnterPinPage.enter_pin(user_details.get('PIN'))

EnterPinPage.tap_keyboard_OK()

user_details = [('SECURITY_QUESTION_1') : 'What is the name of your oldest nephew?', ('SECURITY_ANSWER_1') : 'Syazzwi1', ('SECURITY_QUESTION_2') : 'Who is your funniest family member?'
    , ('SECURITY_ANSWER_2') : 'Syazzwi2', ('SECURITY_QUESTION_3') : 'What was the name of your 1st pet?', ('SECURITY_ANSWER_3') : 'Syazzwi3']

/*
 * 'Click security question selection'
 * SecurityQuestionPage.click_security_question(system_language.get('
 * SELECT_QUESTION'))
 * 
 * 'Choose security question'
 * SecurityQuestionPage.select_question(user_details.get('SECURITY_QUESTION_1'))
 * 
 * //SecurityQuestionPage.select_question_randomly(user_details) 'Enter security
 * answer'
 * SecurityQuestionPage.enter_answer(user_details.get('SECURITY_ANSWER_1'),
 * system_language.get('ENTER_ANSWER'))
 * 
 * //SecurityQuestionPage.enter_answer_by_visible_question(user_details,
 * system_language.get("ENTER_ANSWER"))
 */

SecurityQuestionPage.select_question_and_enter_answer(user_details, system_language.get("ENTER_ANSWER"))

SecurityQuestionPage.click_next(system_language.get('NEXT'))

'Enter profile name '
ProfileNamePage.enter_name(user_details.get('PROFILE_NAME'), system_language.get('ENTER_YOUR_NAME'))
//ProfileNamePage.enter_name("MYSYAZWI05", system_language.get('ENTER_YOUR_NAME'))

'Click submit button'
ProfileNamePage.click_submit(system_language.get('SUBMIT'))

'Skip biometric id'
EnableBiometricIdPage.click_skip(system_language.get('SKIP'))

'Enter id number'
//Secure2UActivationPage.enter_id_number(user_details.get('ID_NUMBER'))
Secure2UActivationPage.enter_id_number("980509036328")

Secure2UActivationPage.click_next(system_language.get('NEXT'))

Secure2UActivationPage.click_next2(system_language.get('NEXT'))

'Enter OTP'
Secure2UActivationPage.enter_otp()

Secure2UActivationPage.tap_keyboard_OK()

'Click "Got It" button'
Secure2UActivationPage.click_got_it(system_language.get('GOT_IT'))
//Secure2UActivationPage.click_got_it("Got It")