
/**
 * This class is generated automatically by Katalon Studio and should not be modified or deleted.
 */

import com.kms.katalon.core.testobject.TestObject

import java.lang.String


 /**
	 * Select date into input datepicker
	 * @param dateInput TestObject untuk input date picker
	 * @param date format dd/MM/yyyy
	 */ 
def static "datePicker.DateHandler.selectDate"(
    	TestObject dateInput	
     , 	String date	) {
    (new datePicker.DateHandler()).selectDate(
        	dateInput
         , 	date)
}


def static "utils.DataGenerator.generatePhoneNumber"() {
    (new utils.DataGenerator()).generatePhoneNumber()
}


def static "utils.DataGenerator.getRandomName"() {
    (new utils.DataGenerator()).getRandomName()
}

 /**
	 * Generate NIK simple (16 digit random)
	 */ 
def static "utils.DataGenerator.generateSimpleNIK"() {
    (new utils.DataGenerator()).generateSimpleNIK()
}

 /**
	 * Generate Fake NIK lebih mirip asli
	 * Format: 3174 + ddMMyy + nomor urut 6 digit
	 * @param birthDate (format ddMMyy, contoh: 220895)
	 */ 
def static "utils.DataGenerator.generateFakeNIK"(
    	String birthDate	) {
    (new utils.DataGenerator()).generateFakeNIK(
        	birthDate)
}

 /**
	 * Generate emial
	 * @param domain
	 * @return
	 */ 
def static "utils.DataGenerator.generateEmail"(
    	String domain	) {
    (new utils.DataGenerator()).generateEmail(
        	domain)
}

 /**
	 * Generate account number
	 * @param
	 * @return
	 */ 
def static "utils.DataGenerator.generateAccountNumber"(
    	int length	) {
    (new utils.DataGenerator()).generateAccountNumber(
        	length)
}


def static "utils.DataGenerator.generateFakeNIK"() {
    (new utils.DataGenerator()).generateFakeNIK()
}


def static "utils.DataGenerator.generateEmail"() {
    (new utils.DataGenerator()).generateEmail()
}


def static "utils.DataGenerator.generateAccountNumber"() {
    (new utils.DataGenerator()).generateAccountNumber()
}
