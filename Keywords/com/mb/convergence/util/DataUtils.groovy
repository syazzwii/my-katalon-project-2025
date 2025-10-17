package com.mb.convergence.util

import com.kms.katalon.core.testdata.TestDataFactory

import internal.GlobalVariable


public class DataUtils  {

	static Map getUserData1(String dataFileName) {
		def testData = TestDataFactory.findTestData("Data Files/"+GlobalVariable.COUNTRY_CODE+"/"+dataFileName)
		def columnHeaders = testData.getColumnNames()
		Map<String, List<Map<String, String>>> result = [:]
		for (int i = 1; i <= testData.getRowNumbers(); i++) {
			String dataKey = testData.getValue(1, i) // First column is the key
			Map<String, String> rowMap = [:]
			for (int j = 1; j < columnHeaders.size(); j++) {
				String header = columnHeaders[j]
				String value = testData.getValue(j + 1, i) // j+1 because column index starts at 1
				rowMap[header] = value
			}
			List<Map> mpList = []

			if(result[dataKey]==null) {
				mpList.add(rowMap)
				result[dataKey] = mpList
			}else {
				List ls = result.get(dataKey)
				ls.add(rowMap)
			}
		}
		return result
	}

	static Map company_data_list(List allCompanies) {
		Map companyNameWiseData = [:]
		for(Map company : allCompanies) {
			String company_name = company.get("company_name")
			if(companyNameWiseData.containsKey(company_name)) {
				((List)companyNameWiseData.get(company_name)).add(company)
			}
			else {
				List ls = [company]
				companyNameWiseData.put(company_name, ls)
			}
		}
		println companyNameWiseData
		return companyNameWiseData
	}

	static List company_dt_test(Map dataMap) {

		List<String> accountNumbers = new ArrayList<>()

		for (Object entryObj : dataMap.entrySet()) {
			Map.Entry entry = (Map.Entry) entryObj
			Object recordsListObj = entry.getValue()

			if (recordsListObj instanceof List) {
				List recordsList = (List) recordsListObj

				for (int i = 0; i < recordsList.size(); i++) {
					Object recordObj = recordsList.get(i)

					if (recordObj instanceof Map) {
						Map record = (Map) recordObj
						Object accNoObj = record.get("company_name")

						if (accNoObj != null) {
							String accNo = accNoObj.toString().trim()
							// Optional: remove leading zeros
							accNo = accNo.replaceFirst(/^0+/, "")

							accountNumbers.add(accNo)
						}
					}
				}
			}
		}
		return accountNumbers
	}




	static int total_no_of_account_per_account(List enterprise_data) {
		return enterprise_data.size()
	}



	static BigDecimal amount_validation_as_per_account(List enterprise_data, String column) {
		BigDecimal sum = 0
		for (Map<String, String> map : enterprise_data) {
			String valueStr = map[column]?.replace(",", "")?.trim()
			if(!valueStr || valueStr.equalsIgnoreCase("-") || valueStr.equals("--")) {
				valueStr = "0.00"
			}
			BigDecimal value = new BigDecimal(valueStr)
			sum += value
		}
		return sum
	}

	BigDecimal amount_validation_as_per_account12(Map<String, List<Map<String, String>>> result, String column) {
		BigDecimal sum = 0

		List<Map<String, String>> mapList = result.get("list")?.toList() ?: []

		for (Map<String, String> map : mapList) {
			println("HT")
			String value = map.get(column)
			BigDecimal accountAmount = new BigDecimal(value)
			sum += accountAmount
		}
		return sum
	}




	static List<Map<String, String>> filterByCompanySelection(List<Map<String, String>> data) {
		List<Map<String, String>> filtered = []
		String dd_selection
		for (Map<String, String> row : data) {
			if (row.containsKey('company_dd_selection')&& row.get("company_dd_selection")!=null  && !row.get("company_dd_selection").trim().isEmpty()) {
				dd_selection =  row.get("company_dd_selection")
			}
		}
		for (Map<String, String> row : data) {
			if (row.get("company_name")==dd_selection) {
				filtered << row
			}
		}
		return filtered
	}


	static Set company_name_dd(List enterprise_data, String column) {
		Map companyNameWiseData = [:]
		Set<String> companies = new HashSet<>()
		for (Map<String, String> map : enterprise_data) {
			String company = map[column]?.trim()
			//			String company = map[column].trim()
			if (company) {
				companies.add(company)
			}
		}
		return companies
	}


	static int no_of_accounts_for_open_tagging_per_company(String dataFileName, String data_key, String column_header_name, String company_name) {
		def testData = TestDataFactory.findTestData("Data Files/"+dataFileName)
		def columnHeaders = testData.getColumnNames()
		String value =  null
		int count =0
		for (int i = 1; i <= testData.getRowNumbers(); i++) {
			String dataKey = testData.getValue(1, i) // First column is the key
			Map<String, String> rowMap = [:]
			for (int j = 1; j < columnHeaders.size(); j++) {
				String header = columnHeaders[j]
				if (header==column_header_name) {
					value = testData.getValue(j + 1, i) // j+1 because column index starts at 1
					if(value==company_name) {
						count++
					}
					else continue
				}
			}
		}
		return count
	}

	static Map<String, Map<String, String>> getUserData2(String dataFileName) {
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


	static Map loadLanguageData() {
		Map langMap =[:]
		def testData = TestDataFactory.findTestData('Data Files/MultiLanguageData')
		String lang = GlobalVariable.LANGUAGE
		// Find column index for selected language
		int langColIndex = testData.getColumnNames().findIndexOf {
			it.equalsIgnoreCase(lang)
		} + 1
		if (langColIndex <= 0) {
			throw new Exception("Language column not found for: " + lang)
		}
		// Load all rows
		for (int i = 1; i <= testData.getRowNumbers(); i++) {
			String key = testData.getValue(1, i) // column 1 = Key
			String value = testData.getValue(langColIndex, i)
			langMap.put(key, value)
		}
		return langMap
	}
	
	static Map fetch_data_list(List allCompanies, String data_name) {
		Map companyNameWiseData = [:]
		for(Map company : allCompanies) {
			//			String company_name = company.get("company_name")
			if(companyNameWiseData.containsKey(data_name)) {
				((List)companyNameWiseData.get(data_name)).add(company)
			}
			else {
				List ls = [company]
				companyNameWiseData.put(data_name, ls)
			}
		}
		return companyNameWiseData
	}
}
