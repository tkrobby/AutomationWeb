package datePicker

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
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows

import internal.GlobalVariable

import org.openqa.selenium.WebElement
import com.kms.katalon.core.webui.driver.DriverFactory
import org.openqa.selenium.JavascriptExecutor

public class DateHandler {

	/**
	 * Select date into input datepicker
	 * @param dateInput TestObject untuk input date picker
	 * @param date format dd/MM/yyyy
	 */
	@Keyword
	def selectDate(TestObject dateInput, String date) {
		// Klik input untuk buka datepicker (kalau butuh)
		WebUI.click(dateInput)

		// Ambil elemen input
		WebElement element = WebUI.findWebElement(dateInput)

		// Set value pakai JavaScript (bypass readonly)
		JavascriptExecutor js = (JavascriptExecutor) DriverFactory.getWebDriver()
		js.executeScript(
				"arguments[0].removeAttribute('readonly'); arguments[0].value='" + date + "'; arguments[0].dispatchEvent(new Event('input'));",
				element
				)

		// Opsional: verifikasi value terisi
		assert WebUI.getAttribute(dateInput, 'value') == date
	}
}
