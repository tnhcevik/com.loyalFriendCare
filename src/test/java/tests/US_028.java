package tests;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.AdminPages;
import pages.BedManagersPage;
import pages.OrtakPages;
import pages.SidebarPage;
import utilities.ConfigReader;
import utilities.Driver;
import utilities.ReusableMethods;

public class US_028 {
    /*
    US_028 :Bir yönetici olarak, yeni bir yatak oluşturabilmeli ve bu kaydı yataklar listesine ekleyebilmeliyim.

    TC_001 :Yatak olusturma formunun ve doldurulmasi gereken zorunlu alanlar ve opsiyonel alanlar net olarak göründugunun ve kayit ekleme butonunun erisebilir oldugunu ve  sayfanin URL dogrulamak
    TC_002 :Gecerli veriler ile yeni bir yatak olusturma isleminin basariyla olusturulmasinin dogrulanmasi
    TC_003 :Tüm zorunlu alanlar bos birakildiginda  yatak olusturulamadiginin dogrulanmasi
    TC_004 :Zorunlu alanlardan biri boş bırakıldığında yatak olusturulamadigini ve hata mesajı alindigini doğrulama
    TC_005 :Aynı isimle ve bilgilerle ikinci kez yatak eklenmeye çalışıldığında yatak eklenmedigini dogrulama.
    TC_006 :Yatak oluşturma işlemi sonrası olusturulan yatagin yataklar listesinde görüntülenmesi  ve bilgilerin dogru olmasi testi
    TC_007 :Yanlış formatta dosya yüklenmesini test etme (Consultation alanı)
    TC_008 :Yanlış formatta resim yüklenmesini test etme (Bed image alanı)

    */
    BedManagersPage bedManagersPages;
    AdminPages adminPages;
    OrtakPages ortakPages;
    SidebarPage sidebarPage;

    @BeforeMethod
    public void setUp() {
        Driver.getDriver().get(ConfigReader.getProperty("url"));
        adminPages = new AdminPages();
        ortakPages = new OrtakPages();
        sidebarPage = new SidebarPage();
        bedManagersPages = new BedManagersPage();
    }

    @AfterMethod
    public void tearDown() {
        Driver.quitDriver();
    }

    @Test
    public void TC_001_verifyBedCreationFormElementsAndURL() {

        SoftAssert softAssert = new SoftAssert();

        loginAsAdmin(softAssert);
        navigateToCreateBedManagerPage(softAssert);
        verifyPageDetails(softAssert);
        verifyFormElements(softAssert);

        softAssert.assertAll();

    }

    @Test
    public void TC_002_verifySuccessfulBedCreationWithValidData() {
        SoftAssert softAssert = new SoftAssert();
        Select select;
        //Step:1 Admin olarak sisteme giris yapiyor
        loginAsAdmin(softAssert);
        //Step:2 Create bed managers sayfasina gidiyor
        navigateToCreateBedManagerPage(softAssert);
        //Step:3 "Bed Managers Title" alanına geçerli bir başlık girilir
        bedManagersPages.bedManagersTitle.sendKeys("Test Bed 001");
        //Step:4 "Bed managers Content" alanına geçerli içerik girilir.
        bedManagersPages.bedManagersContent.sendKeys("Test content for bed");
        //Step:5 "Bed Managers" dropdown’ından geçerli bir departman seçilir.
        select = new Select(bedManagersPages.bedManagersDropdown);
        select.selectByIndex(2);
        System.out.println(select.getFirstSelectedOption().getText());

        //Step:6 "Created Doctor" dropdown’ından geçerli bir doktor seçilir
        select = new Select(bedManagersPages.createdDoctorDropdown);
        select.selectByIndex(3);
        System.out.println(select.getFirstSelectedOption().getText());

        //Step:7 "Created Medicines" dropdown’ından geçerli bir ilaç seçilir
        select = new Select(bedManagersPages.createdMedicinesDropdown);
        select.selectByIndex(3);

        //Step:8 "Bed Managers Price" alanına geçerli bir fiyat girilir.
        bedManagersPages.bedManagersPriceField.sendKeys("150");

        //Step:9 “Availability” butonu açık konuma getirilir.
        if (bedManagersPages.availabilityToggle.isSelected()) {
            bedManagersPages.availabilityToggle.click();

        }
        ReusableMethods.bekle(3);
        Actions actions = new Actions(Driver.getDriver());
        actions.sendKeys(Keys.PAGE_DOWN).perform();
        //Step 10:"Drag and drop Bed image Here" alanına geçerli bir resim yüklenir.

        bedManagersPages.bedImageFileInput.sendKeys("C:\\Users\\karah\\Pictures\\test_bed_image.png");
        ReusableMethods.bekle(3);

        // Step:11 "Drag and drop consultation Here" alanına geçerli bir dosya yüklenir.
        bedManagersPages.bedConsultationFileInput.sendKeys("C:\\Users\\karah\\Pictures\\consultation_doc.txt");
        ReusableMethods.bekle(3);
        //Step:12  “Bed managers save” butonuna tıklanır.
        bedManagersPages.bedManagersSaveButton.click();
        ReusableMethods.bekle(3);


        softAssert.assertAll();

    }


    private void loginAsAdmin(SoftAssert softAssert) {
        //Step:1 Acilan sayfada header bölümünde Sign in butonunun görünürlülügünü dogrular
        softAssert.assertTrue(adminPages.signInButton.isDisplayed(), "Sign in butonu görünmüyor");
        //Step :2 Sign in butonuna tikla
        adminPages.signInButton.click();
        //Step:3 Gecerli Email gir
        adminPages.eMailBox.sendKeys("admin.ramazan@loyalfriendcare.com" + Keys.ENTER);
        //Step:4 Gecerli passwordu gir
        adminPages.passwordBox.sendKeys("LFCare.0201" + Keys.ENTER);
        //Step:5 Header bölümünde admin isminin görünürlülügünü dogrular
        softAssert.assertTrue(ortakPages.adminNameButton.isDisplayed(), "Admin adı görünmüyor");
        //Step:6 Admin isminin oldugu butona tiklar ve admin paneline gider
        ortakPages.adminNameButton.click();
    }

    private void navigateToCreateBedManagerPage(SoftAssert softAssert) {
        Actions actions = new Actions(Driver.getDriver());
        actions.moveToElement(ortakPages.sidebar).perform();
        ReusableMethods.bekle(1);
        //Step:7 Bed managers menusunun sidebar da göründügünü dogrular
        softAssert.assertTrue(sidebarPage.bedManagersLink.isDisplayed(), "Bed Managers linki görünmüyor");
        //Step:8 Bed managers menusunu tiklayip alt menulerinden Create Bed managers görünür oldugunu dogrular
        sidebarPage.bedManagersLink.click();
        ReusableMethods.bekle(1);
        softAssert.assertTrue(sidebarPage.createBedManagersLink.isDisplayed());
        //Step:9 Create Bed managers linkine tikla
        sidebarPage.createBedManagersLink.click();

    }

    private void verifyPageDetails(SoftAssert softAssert) {
        //Step:10 Create bad managers sayfasinda oldugunu dogrula
        String expectedTitle = "Create Bed managers";
        softAssert.assertEquals(bedManagersPages.createBedManagersTitle.getText(), expectedTitle, "Sayfa başlığı yanlış");

        //Step:11   url dogru  oldugunu dogrula
        String expectedUrl = "https://qa.loyalfriendcare.com/en/Dashboard/Bedmanagers/create";
        softAssert.assertEquals(Driver.getDriver().getCurrentUrl(), expectedUrl, "URL yanlış");
    }

    private void verifyFormElements(SoftAssert softAssert) {
        //Step:12 Yatak olusturma formunudaki text boxlarin.butonlarin ve dropdown menulerin görünebilir ve islevsel  oldugunu dogrula

        assertElementVisibleAndEnabled(bedManagersPages.bedManagersTitle, "Title alanı", softAssert);
        assertElementVisibleAndEnabled(bedManagersPages.bedManagersContent, "Content alanı", softAssert);
        assertElementVisibleAndEnabled(bedManagersPages.bedManagersDropdown, "Category dropdown", softAssert);
        assertElementVisibleAndEnabled(bedManagersPages.createdDoctorDropdown, "Doctor dropdown", softAssert);
        assertElementVisibleAndEnabled(bedManagersPages.createdMedicinesDropdown, "Medicines dropdown", softAssert);
        assertElementVisibleAndEnabled(bedManagersPages.bedManagersPriceField, "Price field", softAssert);
        assertElementVisibleAndEnabled(bedManagersPages.availabilityToggle, "Availability toggle", softAssert);
        assertElementVisibleAndEnabled(bedManagersPages.bedManagersSaveButton, "Save butonu", softAssert);
        assertElementVisibleAndEnabled(bedManagersPages.bedImageDropzone, "Bed image yükleme alanı", softAssert);
        assertElementVisibleAndEnabled(bedManagersPages.consultationDropzone, "Consultation yükleme alanı", softAssert);

    }

    private void assertElementVisibleAndEnabled(WebElement element, String name, SoftAssert softAssert) {

        softAssert.assertTrue(element.isDisplayed(), name + " görünmüyor");
        softAssert.assertTrue(element.isEnabled(), name + " islevsel değil");
    }
}
