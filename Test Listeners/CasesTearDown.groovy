import com.kms.katalon.core.annotation.AfterTestCase
import com.kms.katalon.core.context.TestCaseContext
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory
import com.kms.katalon.core.util.KeywordUtil

import internal.GlobalVariable

class CasesTearDown {
	@AfterTestCase
	def closeAppAfterEachCase(TestCaseContext testCaseContext) {
		String platformName = null

		try {
			platformName = GlobalVariable.PLATFORM_NAME
		} catch (MissingPropertyException ignored) {
			// PLATFORM_NAME not defined → assume Web
		}

		if (platformName == null || platformName.trim() == "") {
			KeywordUtil.logInfo("No PLATFORM_NAME set. Assuming Web — skipping Mobile close.")
			return
		}

		try {
			if (MobileDriverFactory.getDriver() != null) {
				KeywordUtil.logInfo("Closing mobile app...")
				Mobile.closeApplication()
			} else {
				KeywordUtil.logInfo("No mobile driver found. Skipping close.")
			}
		} catch (Exception e) {
			KeywordUtil.markWarning("Failed to close mobile app: " + e.message)
		}
	}
}