package com.mb.convergence.util

import org.testng.Reporter
import org.testng.asserts.SoftAssert


public class AssertUtil extends SoftAssert {



	def static verify(String expected, String actual, Comparator comparator, String message="") {
		String message1 = message + "\n Actual : " + actual + "\n Expected : "+ expected
		Reporter.log(message1)
		assert comparator(expected,actual,comparator) : message1
	}


	def static boolean comparator(String expected, String actual, Comparator comparator ) {

		switch(comparator) {
			case Comparator.EQUALS:
				return actual == expected
				break;
			case Comparator.CONTAINS:
				return actual.contains(expected)
				break;
			case Comparator.LESS_THAN:
				return actual < expected
				break;
		}
		return false
	}
}
