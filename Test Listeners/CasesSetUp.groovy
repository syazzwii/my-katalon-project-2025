import com.kms.katalon.core.annotation.BeforeTestCase
import com.kms.katalon.core.context.TestCaseContext
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory
import com.kms.katalon.core.util.KeywordUtil

import internal.GlobalVariable

class CasesSetUp {
	@BeforeTestCase
	def setupAppBeforeTestCase(TestCaseContext testCaseContext) {
		String platformName = null

		try {
			platformName = GlobalVariable.PLATFORM_NAME
		} catch (MissingPropertyException ignored) {
			// PLATFORM_NAME not defined → assume Web
		}

		if (platformName == null || platformName.trim() == "") {
			KeywordUtil.logInfo("No PLATFORM_NAME set. Assuming Web — skipping Mobile startup.")
			return
		}

		try {
			if (platformName == 'Android') {
				KeywordUtil.logInfo("Detected Android platform. Starting app...")
				Mobile.startExistingApplication(GlobalVariable.APP_PACKAGE)
			} else if (platformName == 'iOS') {
				KeywordUtil.logInfo("Detected iOS platform. Starting app...")
				Mobile.startApplication(GlobalVariable.APP_PACKAGE, false)
			} else {
				KeywordUtil.logInfo("Unknown PLATFORM_NAME: " + platformName + " — skipping Mobile startup.")
				return
			}

			// Only get driver if app actually started
			def driver = MobileDriverFactory.getDriver()
			KeywordUtil.logInfo("Mobile driver instance: " + driver)
		} catch (Exception e) {
			KeywordUtil.markWarning("Failed to start mobile application: " + e.message)
		}
	}
}