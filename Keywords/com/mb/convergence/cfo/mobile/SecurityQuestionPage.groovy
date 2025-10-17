package com.mb.convergence.cfo.mobile

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType


import internal.GlobalVariable

/*
 * Author Name: Syazzwii
 * Created Date: 13/06/2025
 * Modified Date: 15/07/2025
 *
 */

public class SecurityQuestionPage {

	def static click_security_question(String selectQuestion) {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/Android/btn_Security_Question', ['selectQuestion' : selectQuestion]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/Android/btn_Security_Question', ['selectQuestion' : selectQuestion]), 0)
		}
		else {
			Mobile.takeScreenshot()
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/iOS/btn_Security_Question', ['selectQuestion' : selectQuestion]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/iOS/btn_Security_Question', ['selectQuestion' : selectQuestion]), 0)
			Mobile.takeScreenshot()
		}
	}

	def static click_security_question_2(String selectQuestion) {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/Android/btn_Security_Question', ['selectQuestion' : selectQuestion]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/Android/btn_Security_Question', ['selectQuestion' : selectQuestion]), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/iOS/btn_Security_Question', ['selectQuestion' : selectQuestion]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/iOS/btn_Security_Question', ['selectQuestion' : selectQuestion]), 0)
		}
	}

	def static click_security_question_3(String selectQuestion) {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/Android/btn_Security_Question', ['selectQuestion' : selectQuestion]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/Android/btn_Security_Question', ['selectQuestion' : selectQuestion]), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/iOS/btn_Security_Question', ['selectQuestion' : selectQuestion]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/iOS/btn_Security_Question', ['selectQuestion' : selectQuestion]), 0)
		}
	}

	def static click_continue(String continue_txt) {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/Android/btn_Continue', ['continue' : continue_txt]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/Android/btn_Continue', ['continue' : continue_txt]), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/iOS/btn_Continue', ['continue' : continue_txt]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/iOS/btn_Continue', ['continue' : continue_txt]), 0)
		}
	}

	def static select_question(String securityQuestion) {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/Android/dd_Select_Question', ['question' : securityQuestion]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/Android/dd_Select_Question', ['question' : securityQuestion]), 0)
		}
		else {
			Mobile.takeScreenshot()
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/iOS/dd_Select_Question', ['question' : securityQuestion]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/iOS/dd_Select_Question', ['question' : securityQuestion]), 0)
			Mobile.takeScreenshot()
		}
	}

	def static select_question_randomly1(Map<String, String> userDetails) {
		List<String> questionKeys = [
			'SECURITY_QUESTION_1',
			'SECURITY_QUESTION_2',
			'SECURITY_QUESTION_3'
		]

		String matchedQuestion = null

		for (String key : questionKeys) {
			String questionText = userDetails.get(key)
			if (questionText == null) continue

				TestObject questionObj

			if (GlobalVariable.PLATFORM_NAME == 'Android') {
				questionObj = findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/Android/dd_Select_Question', ['question': questionText])
			} else {
				questionObj = findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/iOS/dd_Select_Question', ['question': questionText])
			}

			boolean isPresent = Mobile.waitForElementPresent(questionObj, GlobalVariable.DEFAULT_TIMEOUT, FailureHandling.OPTIONAL)

			if (isPresent) {
				matchedQuestion = questionText
				Mobile.tap(questionObj, 0)
				KeywordUtil.logInfo("Tapped on security question: " + matchedQuestion)
				return
			}
		}

		KeywordUtil.markFailed("None of the expected security questions were found in the list.")
	}

	def static enter_answer_by_visible_question(Map<String, String> userDetails, String txt_enterAnswer) {
		List<String> questionKeys = [
			'SECURITY_QUESTION_1',
			'SECURITY_QUESTION_2',
			'SECURITY_QUESTION_3'
		]
		String matchedQuestionKey = null

		for (String key : questionKeys) {
			String questionText = userDetails.get(key)
			if (questionText == null) continue

				TestObject questionObj
			if (GlobalVariable.PLATFORM_NAME == 'Android') {
				questionObj = findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/Android/dd_Select_Question', ['question': questionText])
			} else {
				questionObj = findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/iOS/dd_Select_Question', ['question': questionText])
			}

			boolean found = Mobile.waitForElementPresent(questionObj, GlobalVariable.DEFAULT_TIMEOUT, FailureHandling.OPTIONAL)
			if (found) {
				matchedQuestionKey = key
				break
			}
		}

		if (matchedQuestionKey == null) {
			KeywordUtil.markFailed("No matching security question was found on the screen.")
			return
		}

		String answerKey = matchedQuestionKey.replace("QUESTION", "ANSWER")
		String answerToEnter = userDetails.get(answerKey)

		TestObject inputObj
		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			inputObj = findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/Android/input_Answer', ['enter_answer': txt_enterAnswer])
		} else {
			inputObj = findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/iOS/input_Answer', ['enter_answer': txt_enterAnswer])
		}

		Mobile.waitForElementPresent(inputObj, GlobalVariable.DEFAULT_TIMEOUT)
		Mobile.sendKeys(inputObj, answerToEnter)
		Mobile.hideKeyboard()

		KeywordUtil.logInfo("Entered answer for: ${matchedQuestionKey}")
	}




	def static enter_answer(String answer_1, String txt_enterAnswer) {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/Android/input_Answer', ['enter_answer' : txt_enterAnswer]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.sendKeys(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/Android/input_Answer', ['enter_answer' : txt_enterAnswer]), answer_1)
			Mobile.hideKeyboard()
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/iOS/input_Answer', ['enter_answer' : txt_enterAnswer]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.sendKeys(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/iOS/input_Answer', ['enter_answer' : txt_enterAnswer]), answer_1)
		}
	}

	def static enter_answer_2(String answer_2, String txt_enterAnswer) {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/Android/input_Answer', ['enter_answer' : txt_enterAnswer]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.sendKeys(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/Android/input_Answer', ['enter_answer' : txt_enterAnswer]), answer_2)
			Mobile.hideKeyboard()
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/iOS/input_Answer', ['enter_answer' : txt_enterAnswer]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.sendKeys(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/iOS/input_Answer', ['enter_answer' : txt_enterAnswer]), answer_2)
		}
	}

	def static enter_answer_3(String answer_3, String txt_enterAnswer) {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/Android/input_Answer', ['enter_answer' : txt_enterAnswer]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.sendKeys(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/Android/input_Answer', ['enter_answer' : txt_enterAnswer]), answer_3)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/iOS/input_Answer', ['enter_answer' : txt_enterAnswer]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.sendKeys(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/iOS/input_Answer', ['enter_answer' : txt_enterAnswer]), answer_3)
			Mobile.hideKeyboard()
		}
	}

	def static verify_error_message(String expErrorMessage) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/Android/txt_Error_Message', ['errorMessage': expErrorMessage])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/iOS/txt_Error_Message', ['errorMessage': expErrorMessage])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		String actErrorMessage = Mobile.getText(testObj, 0)
		KeywordUtil.logInfo("Actual Error Message: " + actErrorMessage)
		KeywordUtil.logInfo("Expected Error Message: " + expErrorMessage)

		assert actErrorMessage.contains(expErrorMessage) : ("Error message assertion failed. Expected text to be contained: " + expErrorMessage + ", but got: " + actErrorMessage)
		Mobile.takeScreenshot()
	}

	def static click_next(String next) {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.hideKeyboard()
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/btn_Next', ['next': next]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/Secure2UActivationPage/btn_Next', ['next': next]), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/iOS/btn_Next', ['next': next]), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/iOS/btn_Next', ['next': next]), 0)
			//			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/Android/btn_Next2', ['next': next]), GlobalVariable.DEFAULT_TIMEOUT)
			//			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/Android/btn_Next2', ['next': next]), 0)
		}
	}

	def static verify_error_message_flow(String q1,String q2,String q3,String answer,String errMsg1, String errMsg2) {
		click_security_question()
		select_question(q1)
		enter_answer(answer,)
		click_continue()
		verify_error_message(errMsg1)

		click_security_question_2()
		select_question(q2)
		enter_answer(answer)
		click_continue()
		verify_error_message(errMsg1)

		click_security_question_3()
		select_question(q3)
		enter_answer(answer)
		click_continue()
		verify_error_message(errMsg2)
	}


	def static verify_security_question_header(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/Android/txt_Security_Question_Header', ['securityQuestionHeader': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/iOS/txt_Security_Question_Header', ['securityQuestionHeader': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Security question header is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Security question header is not visible")
		}
	}

	def static verify_help_us_confirm(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/Android/txt_Help_Us_Confirm', ['helpUsConfirm': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/iOS/txt_Help_Us_Confirm', ['helpUsConfirm': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Help us confirm is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Help us confirm is not visible")
		}
	}

	def static verify_security_question(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/Android/txt_Security_Question', ['securityQuestion': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/iOS/txt_Security_Question', ['securityQuestion': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Security question is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Security question is not visible")
		}
	}

	def static verify_select_question_placeholder(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/Android/txt_Select_Question', ['selectQuestion': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/iOS/txt_Select_Question', ['selectQuestion': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Select question is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Select question is not visible")
		}
	}

	def static verify_list_of_question(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/Android/list_Question', expText)
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/iOS/list_Question', expText)
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("List of question is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("List of question is not visible")
		}
	}

	def static verify_enter_answer_placeholder(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/Android/txt_Enter_Answer', ['enterAnswer': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/iOS/txt_Enter_Answer', ['enterAnswer': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Enter answer placeholder is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Enter answer placeholder is not visible")
		}
	}

	def static verify_next_button(String expText) {
		def testObj

		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/Android/btn_Next', ['next': expText])
		} else {
			testObj = findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/iOS/btn_Next', ['next': expText])
		}

		Mobile.waitForElementPresent(testObj, GlobalVariable.DEFAULT_TIMEOUT)

		if (Mobile.verifyElementVisible(testObj, 0)) {
			String actText = Mobile.getText(testObj, 0)
			if (actText == expText) {
				KeywordUtil.markPassed("Next button is visible and text is correct: '${actText}'")
			} else {
				KeywordUtil.markFailed("Text mismatch. Expected: '${expText}', Found: '${actText}'")
			}
		} else {
			KeywordUtil.markFailed("Next button is not visible")
		}
	}






	def static click_security_question1() {
		if(GlobalVariable.PLATFORM_NAME == 'Android') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/Android/btn_Security_Question_1'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/Android/btn_Security_Question_1'), 0)
		}
		else {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/iOS/btn_Security_Question_1'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/iOS/btn_Security_Question_1'), 0)
		}
	}


	def static select_question_randomly(Map<String, String> userDetails) {
		// Click dropdown first
		click_security_question1()

		List<String> questionKeys = [
			'SECURITY_QUESTION_1',
			'SECURITY_QUESTION_2',
			'SECURITY_QUESTION_3'
		]

		for (String key : questionKeys) {
			String questionText = userDetails.get(key)
			if (questionText == null) continue

				TestObject questionObj
			if (GlobalVariable.PLATFORM_NAME == 'Android') {
				questionObj = findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/Android/dd_Select_Question', ['question': questionText])
			} else {
				questionObj = findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/iOS/dd_Select_Question', ['question': questionText])
			}

			boolean isPresent = Mobile.waitForElementPresent(questionObj, GlobalVariable.DEFAULT_TIMEOUT, FailureHandling.OPTIONAL)

			if (isPresent) {
				Mobile.tap(questionObj, 0)
				KeywordUtil.logInfo("Tapped on security question: " + questionText)
				return key  // Return matched question key like SECURITY_QUESTION_1
			}
		}

		KeywordUtil.markFailed("None of the expected security questions were found in the list.")
		return null
	}

	def static enter_answer_by_key(Map<String, String> userDetails, String questionKey, String txt_enterAnswer) {
		String answerKey = questionKey.replace("QUESTION", "ANSWER")
		String answerToEnter = userDetails.get(answerKey)

		TestObject inputObj
		if (GlobalVariable.PLATFORM_NAME == 'Android') {
			inputObj = findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/Android/input_Answer', ['enter_answer': txt_enterAnswer])
		} else {
			inputObj = findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/iOS/input_Answer', ['enter_answer': txt_enterAnswer])
		}

		Mobile.waitForElementPresent(inputObj, GlobalVariable.DEFAULT_TIMEOUT)
		Mobile.sendKeys(inputObj, answerToEnter)
		Mobile.hideKeyboard()

		KeywordUtil.logInfo("Entered answer for: ${questionKey}")
	}

	def static select_question_and_enter_answer(Map<String, String> userDetails, String enterAnswerText) {
		click_security_question1()

		List<String> questionKeys = [
			'SECURITY_QUESTION_1',
			'SECURITY_QUESTION_2',
			'SECURITY_QUESTION_3'
		]

		for (String key : questionKeys) {
			String questionText = userDetails.get(key)
			if (questionText == null) continue

				TestObject questionObj
			if (GlobalVariable.PLATFORM_NAME == 'Android') {
				questionObj = findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/Android/dd_Select_Question', ['question': questionText])
			} else {
				questionObj = findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/iOS/dd_Select_Question', ['question': questionText])
			}

			boolean isPresent = Mobile.waitForElementPresent(questionObj, GlobalVariable.DEFAULT_TIMEOUT, FailureHandling.OPTIONAL)

			if (isPresent) {
				Mobile.tap(questionObj, 0)
				KeywordUtil.logInfo("Tapped on security question: " + questionText)

				// Enter the answer
				String answerKey = key.replace("QUESTION", "ANSWER")
				String answerToEnter = userDetails.get(answerKey)

				TestObject inputObj
				if (GlobalVariable.PLATFORM_NAME == 'Android') {
					inputObj = findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/Android/input_Answer', ['enter_answer': enterAnswerText])
				} else {
					inputObj = findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/iOS/input_Answer', ['enter_answer': enterAnswerText])
				}

				Mobile.waitForElementPresent(inputObj, GlobalVariable.DEFAULT_TIMEOUT)
				Mobile.sendKeys(inputObj, answerToEnter)
				//				dismissKeyboard()
				//            Mobile.hideKeyboard()

				KeywordUtil.logInfo("Entered answer for: ${key}")
				dismissKeyboard()
				return
			}
		}

		KeywordUtil.markFailed("None of the expected security questions were found in the list.")
	}

	def static dismissKeyboard() {
		if (GlobalVariable.PLATFORM_NAME == 'iOS') {
			Mobile.waitForElementPresent(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/Android/btn_keyboard_Next'), GlobalVariable.DEFAULT_TIMEOUT)
			Mobile.tap(findTestObject('Object Repository/cfo_mobile/May_Release/SecurityQuestionPage/Android/btn_keyboard_Next'), 0)
		} else {
			Mobile.hideKeyboard()
		}
	}
}
