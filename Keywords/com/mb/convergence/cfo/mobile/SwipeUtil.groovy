package com.mb.convergence.cfo.mobile

import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.testobject.TestObject


public class SwipeUtil {

	def static swipeUp() {
		int device_width = Mobile.getDeviceWidth()
		int device_height = Mobile.getDeviceHeight()
		println("Device resolution: ("+device_width+","+device_height+")")

		int x_start = device_width/2
		int x_end = x_start
		int y_start = device_height/2
		int y_end = 0

		Mobile.swipe(x_start, y_start, x_end, y_end)
	}

	def static swipeDown() {
		int device_width = Mobile.getDeviceWidth()
		int device_height = Mobile.getDeviceHeight()
		println("Device resolution: ("+device_width+","+device_height+")")

		int x_start = device_width/2
		int x_end = x_start
		int y_start = device_height/2
		int y_end = device_height

		Mobile.swipe(x_start, y_start, x_end, y_end)
	}

	def static swipeLeft() {
		int device_width = Mobile.getDeviceWidth()
		int device_height = Mobile.getDeviceHeight()
		println("Device resolution: ("+device_width+","+device_height+")")

		int y = device_height / 2
		int x_start = (int)(device_width * 0.8)  // start from right
		int x_end = (int)(device_width * 0.2)    // swipe to left

		Mobile.swipe(x_start, y, x_end, y)
	}

	def static swipeRight() {
		int device_width = Mobile.getDeviceWidth()
		int device_height = Mobile.getDeviceHeight()
		println("Device resolution: ("+device_width+","+device_height+")")

		int y = device_height / 2
		int x_start = (int)(device_width * 0.2)  // start from left
		int x_end = (int)(device_width * 0.8)    // swipe to right

		Mobile.swipe(x_start, y, x_end, y)
	}

	def static swipeLeftInViewGroup(TestObject container = null) {
		int startX, endX, y

		if (container != null) {
			int left = Mobile.getElementLeftPosition(container, 0)
			int top = Mobile.getElementTopPosition(container, 0)
			int width = Mobile.getElementWidth(container, 0)
			int height = Mobile.getElementHeight(container, 0)

			startX = left + (int)(width * 0.8)
			endX   = left + (int)(width * 0.2)
			y      = top + (height / 2)

			println("Swiping LEFT inside container: ("+startX+","+y+") to ("+endX+","+y+")")
		} else {
			int device_width = Mobile.getDeviceWidth()
			int device_height = Mobile.getDeviceHeight()

			y = device_height / 2
			startX = (int)(device_width * 0.8)
			endX   = (int)(device_width * 0.2)

			println("Swiping LEFT full screen: ("+startX+","+y+") to ("+endX+","+y+")")
		}

		Mobile.swipe(startX, y, endX, y)
	}

	def static swipeRightInViewGroup(TestObject container = null) {
		int startX, endX, y

		if (container != null) {
			int left = Mobile.getElementLeftPosition(container, 0)
			int top = Mobile.getElementTopPosition(container, 0)
			int width = Mobile.getElementWidth(container, 0)
			int height = Mobile.getElementHeight(container, 0)

			startX = left + (int)(width * 0.2)
			endX   = left + (int)(width * 0.8)
			y      = top + (height / 2)

			println("Swiping RIGHT inside container: ("+startX+","+y+") to ("+endX+","+y+")")
		} else {
			int device_width = Mobile.getDeviceWidth()
			int device_height = Mobile.getDeviceHeight()

			y = device_height / 2
			startX = (int)(device_width * 0.2)
			endX   = (int)(device_width * 0.8)

			println("Swiping RIGHT full screen: ("+startX+","+y+") to ("+endX+","+y+")")
		}

		Mobile.swipe(startX, y, endX, y)
	}

	def static swipeUpInViewGroup(TestObject container = null) {
		int startX, yStart, yEnd

		if (container != null) {
			int left = Mobile.getElementLeftPosition(container, 0)
			int top = Mobile.getElementTopPosition(container, 0)
			int width = Mobile.getElementWidth(container, 0)
			int height = Mobile.getElementHeight(container, 0)

			startX = left + (width / 2)
			yStart = top + (int)(height * 0.8)
			yEnd   = top + (int)(height * 0.2)

			println("Swiping UP inside container: ("+startX+","+yStart+") to ("+startX+","+yEnd+")")
		} else {
			int device_width = Mobile.getDeviceWidth()
			int device_height = Mobile.getDeviceHeight()

			startX = device_width / 2
			yStart = (int)(device_height * 0.8)
			yEnd   = (int)(device_height * 0.2)

			println("Swiping UP full screen: ("+startX+","+yStart+") to ("+startX+","+yEnd+")")
		}

		Mobile.swipe(startX, yStart, startX, yEnd)
	}

	def static swipeDownInViewGroup(TestObject container = null) {
		int startX, yStart, yEnd

		if (container != null) {
			int left = Mobile.getElementLeftPosition(container, 0)
			int top = Mobile.getElementTopPosition(container, 0)
			int width = Mobile.getElementWidth(container, 0)
			int height = Mobile.getElementHeight(container, 0)

			startX = left + (width / 2)
			yStart = top + (int)(height * 0.2)
			yEnd   = top + (int)(height * 0.8)

			println("Swiping DOWN inside container: ("+startX+","+yStart+") to ("+startX+","+yEnd+")")
		} else {
			int device_width = Mobile.getDeviceWidth()
			int device_height = Mobile.getDeviceHeight()

			startX = device_width / 2
			yStart = (int)(device_height * 0.2)
			yEnd   = (int)(device_height * 0.8)

			println("Swiping DOWN full screen: ("+startX+","+yStart+") to ("+startX+","+yEnd+")")
		}

		Mobile.swipe(startX, yStart, startX, yEnd)
	}
}
