package com.mb.convergence.util.mobile


import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testdata.TestDataFactory
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows

import internal.GlobalVariable

public class DataUtils {

	static Map<String, Map<String, String>> getNestedMap(String dataFileName) {
		def testData = TestDataFactory.findTestData("Data Files/"+dataFileName)
		def columnHeaders = testData.getColumnNames()
		Map<String, Map<String, String>> result = [:]
		for (int i = 1; i <= testData.getRowNumbers(); i++) {
			String dataKey = testData.getValue(1, i) // First column is the key
			Map<String, String> rowMap = [:]
			for (int j = 1; j < columnHeaders.size(); j++) {
				String header = columnHeaders[j]
				String value = testData.getValue(j + 1, i) // j+1 because column index starts at 1
				rowMap[header] = value
			}
			result[dataKey] = rowMap
		}
		return result
	}

	static void loadLanguageData1(String dataSystemLanguage) {
		//		def testData = TestDataFactory.findTestData('Data Files/LanguageData')
		def testData = TestDataFactory.findTestData("Data Files/"+dataSystemLanguage)
		String lang = ""
		// Find column index for selected language
		int langColIndex = testData.getColumnNames().findIndexOf { it.equalsIgnoreCase(lang) } + 1
		if (langColIndex <= 0) {
			throw new Exception("Language column not found for: " + lang)
		}
		// Load all rows
		for (int i = 1; i <= testData.getRowNumbers(); i++) {
			String key = testData.getValue(1, i) // column 1 = Key
			String value = testData.getValue(langColIndex, i)
			//			langMap.put(key, value)
		}
	}

	static Map<String, String> loadLanguageData(String language) {
		def testData = TestDataFactory.findTestData("Data Files/MultiLanguageData") // Make sure the file name is correct
		int langColIndex = testData.getColumnNames().findIndexOf { it.equalsIgnoreCase(language) } + 1
		if (langColIndex <= 0) {
			throw new Exception("Language column not found for: " + language)
		}
		Map<String, String> langMap = [:]
		for (int i = 1; i <= testData.getRowNumbers(); i++) {
			String key = testData.getValue(1, i) // column A: key
			String value = testData.getValue(langColIndex, i)
			langMap.put(key, value)
		}
		return langMap
	}



	static Map<String, Map<String, String>> getUserRegistration(String dataFileName) {
		def testData = TestDataFactory.findTestData("Data Files/"+GlobalVariable.COUNTRY_CODE+"/"+dataFileName)
		def columnHeaders = testData.getColumnNames()
		Map<String, Map<String, String>> result = [:]
		for (int i = 1; i <= testData.getRowNumbers(); i++) {
			String dataKey = testData.getValue(1, i) // First column is the key
			Map<String, String> rowMap = [:]
			for (int j = 1; j < columnHeaders.size(); j++) {
				String header = columnHeaders[j]
				String value = testData.getValue(j + 1, i) // j+1 because column index starts at 1
				rowMap[header] = value
			}
			result[dataKey] = rowMap
		}
		return result
	}
}
