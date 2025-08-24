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

// Simple generate random data
String RANDOM_NIK = CustomKeywords.'utils.DataGenerator.generateSimpleNIK'()

String PHONE_NUMBER = CustomKeywords.'utils.DataGenerator.generatePhoneNumber'()

//KeywordUtil.logInfo("NIK Simple: " + RANDOM_NIK)
String RANDOM_EMAIL = CustomKeywords.'utils.DataGenerator.generateEmail'('qamail.com')

KeywordUtil.logInfo("Generated email: " + RANDOM_EMAIL)

GlobalVariable.RANDOM_EMAIL_REGISTER = RANDOM_EMAIL

String ACCOUNT_NUMBER = CustomKeywords.'utils.DataGenerator.generateAccountNumber'()
KeywordUtil.logInfo("Generated Account Number: " + ACCOUNT_NUMBER)
WebUI.openBrowser('')

WebUI.maximizeWindow()

// VAR URL dengan basic auth
String DIRECT_URL = (((('https://' + GlobalVariable.BASIC_USERNAME) + ':') + GlobalVariable.BASIC_PASSWORD) + '@') + GlobalVariable.BASE_URL.replace(
    'https://', '')

' Navigate url '
WebUI.navigateToUrl(DIRECT_URL)

' Click Register'
WebUI.click(findTestObject('Object Repository/LELANG_MOBILKU/LOGIN_PAGE/LINK_REGISTER'))

'Assert direct to page form pendaftaran'
WebUI.verifyElementText(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/TITLE_REGISTER_PAGE'), 'Form Pendaftaran')

'Form Data Diri'
'Input field name depan'
WebUI.setText(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/FIELD_NAMA_DEPAN'), DataGenerator.getRandomName())

'Input field name belakang'
WebUI.setText(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/FIELD_NAMA_BELAKANG'), DataGenerator.getRandomName() + 
    'Test')

'Input field tempat lahir'
WebUI.setText(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/FIELD_TEMPAT_LAHIR'), 'DEPONG')

'Input tanggal lahir'
CustomKeywords.'datePicker.DateHandler.selectDate'(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/FIELD_TANGGAL_LAHIR'), 
    '22/08/1995')

WebUI.click(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/SELECT_DATE'))

'Input Nik'
WebUI.setText(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/FIELD_NOMOR_KTP'), RANDOM_NIK)

WebUI.scrollToElement(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/FIELD_NOMOR_KTP'), 0)

'Input Upload File KTP'
String filePath = RunConfiguration.getProjectDir() + '/Upload/KTP.jpeg'

TestObject uploadInput = findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/FIELD_UPLOUD_FOTO')

// Upload file
WebUI.uploadFile(uploadInput, filePath)

'Check Seumur hidup Berlaku KTP'
WebUI.click(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/CHECKBOX_SEUMUR_HIDUP'))

'Select Province'
WebUI.click(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/LOV_PROVINSI'))

WebUI.setText(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/LOV_PROVINSI'), 'Jawa Barat')

WebUI.sendKeys(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/LOV_PROVINSI'), Keys.chord(Keys.ENTER))

'Select Kota'
WebUI.click(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/LOV_KOTA'))

WebUI.setText(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/LOV_KOTA'), 'Kab. Bogor')

WebUI.sendKeys(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/LOV_KOTA'), Keys.chord(Keys.ENTER))

'Input Alamat Domisili'
WebUI.setText(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/TEXT_ALAMAT_DOMISILI'), 'Jalan Raya Bogor No 88')

'Input Nomor Telepon'
WebUI.setText(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/FIELD_NOMOR_TELEPON'), PHONE_NUMBER)

'Select Pekerjaan'
WebUI.click(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/LOV_PEKERJAAN'))

WebUI.setText(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/LOV_PEKERJAAN'), 'Pegawai Swasta')

WebUI.sendKeys(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/LOV_PEKERJAAN'), Keys.chord(Keys.ENTER))

'Input nama perusahaan'
WebUI.setText(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/FIELD_NAMA_PERUSAHAAN'), 'FARM JAYA MAKMUR')

'Input Alamat Perusahaan'
WebUI.setText(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/TEXT_ALAMAT_PERUSAHAAN'), 'SENTUL CITY NO 89')

'Input Nomer Perusahaan'
WebUI.setText(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/FIELD_NOMOR_PERUSAHAAN'), '0219121200')

'Click button NPWP NIK'
WebUI.click(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/BUTTON_NPWP_NIK'))

'Verify Nomor NPWP'
String NPWP_COPY = WebUI.getAttribute(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/FIELD_NOMOR_NPWP'), 
    'value')

WebUI.verifyMatch(NPWP_COPY, RANDOM_NIK, false)

'Select Kendaraan'
WebUI.click(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/LOV_KENDARAAN'))

WebUI.setText(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/LOV_KENDARAAN'), 'Mobil')

WebUI.sendKeys(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/LOV_KENDARAAN'), Keys.chord(Keys.ENTER))

'Select Kendaraan yang di cari'
WebUI.click(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/LOV_KENDARAAN_YANG_DICARI'))

WebUI.setText(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/LOV_KENDARAAN_YANG_DICARI'), 'Kendaraan Penumpang')

WebUI.sendKeys(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/LOV_KENDARAAN_YANG_DICARI'), Keys.chord(Keys.ENTER))

'Select Tujuan Pembelian'
WebUI.click(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/LOV_TUJUAN_PEMBELIAN'))

WebUI.setText(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/LOV_TUJUAN_PEMBELIAN'), 'Pribadi')

WebUI.sendKeys(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/LOV_TUJUAN_PEMBELIAN'), Keys.chord(Keys.ENTER))

'Input email'
WebUI.setText(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/FIELD_EMAIL'), RANDOM_EMAIL)

'Input Kata Sandi'
WebUI.setEncryptedText(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/FIELD_KATA_SANDI'),  GlobalVariable.PASSWORD)


'Input Konfirmasi Kata Sandi'
WebUI.setEncryptedText(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/FIELD_KONFIRMASI_KATA_SANDI'),  GlobalVariable.PASSWORD)

'Click button Selanjutnya'
WebUI.click(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/BUTTON_SELANJUTNYA'))

'Form Data Pembayaran'

'Input Nomer Rekening'
WebUI.setText(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/FIELD_NOMER_REKENING'), ACCOUNT_NUMBER)

'Select Bank'
WebUI.click(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/LOV_BANK'))

WebUI.setText(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/LOV_BANK'), 'BANK BCA')

WebUI.sendKeys(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/LOV_BANK'), Keys.chord(Keys.ENTER))

'Input Nama Pemilik Rekening'
WebUI.setText(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/FIELD_NAMA_PEMILIK_REKENING'), DataGenerator.getRandomName() +' Test')

'Select Sumber Data'
WebUI.click(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/LOV_SUMBER_DANA'))

WebUI.setText(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/LOV_SUMBER_DANA'), 'USAHA')

WebUI.sendKeys(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/LOV_SUMBER_DANA'), Keys.chord(Keys.ENTER))

'Select Metode Pembayaran'
WebUI.click(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/LOV_METODE_PEMBAYARAN'))

WebUI.setText(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/LOV_METODE_PEMBAYARAN'), 'Bank Transfer')

WebUI.sendKeys(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/LOV_METODE_PEMBAYARAN'), Keys.chord(Keys.ENTER))

'Click Button Daftar'
WebUI.click(findTestObject('Object Repository/LELANG_MOBILKU/REGISTER_PAGE/BUTTON_DAFTAR'))

WebUI.delay(5)

'Verify direct to login page'
String currentUrl = WebUI.getUrl()

WebUI.verifyMatch(currentUrl, "https://auction.lelangmobilku.co.id/login", true)
