import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil
import utils.DataGenerator as DataGenerator
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration


WebUI.openBrowser('')

WebUI.maximizeWindow()

// VAR URL dengan basic auth
String DIRECT_URL = (((('https://' + GlobalVariable.BASIC_USERNAME) + ':') + GlobalVariable.BASIC_PASSWORD) + '@') + GlobalVariable.BASE_URL.replace(
    'https://', '')

' Navigate url '
WebUI.navigateToUrl(DIRECT_URL)

'Input Email'
WebUI.setText(findTestObject('Object Repository/LELANG_MOBILKU/LOGIN_PAGE/FIELD_EMAIL'), GlobalVariable.RANDOM_EMAIL_REGISTER)

'Input Password'
WebUI.setEncryptedText(findTestObject('Object Repository/LELANG_MOBILKU/LOGIN_PAGE/FIELD_PASSWORD'),  GlobalVariable.PASSWORD)

WebUI.switchToFrame(findTestObject('Object Repository/LELANG_MOBILKU/LOGIN_PAGE/RECAPCHA'), 0)
WebUI.click(findTestObject('Object Repository/LELANG_MOBILKU/LOGIN_PAGE/CHECK_NOT_ROBOT'))
WebUI.switchToDefaultContent()

WebUI.click(findTestObject('Object Repository/LELANG_MOBILKU/LOGIN_PAGE/CHECK_REMEMBER_ME'))

WebUI.click(findTestObject('Object Repository/LELANG_MOBILKU/LOGIN_PAGE/BUTTON_MASUK'))

WebUI.delay(5)

'Verify direct to data diri page'
String currentUrl = WebUI.getUrl()

WebUI.verifyMatch(currentUrl, "https://auction.lelangmobilku.co.id/profil/data-diri", true)