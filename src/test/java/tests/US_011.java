package tests;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.AdminPages;
import pages.HeaderPages;
import pages.OrtakPages;
import utilities.ConfigReader;
import utilities.Driver;
import utilities.ReusableMethods;

public class US_011 {

    HeaderPages headerPages;
    OrtakPages ortakPages;
    AdminPages adminPages;


    /*

    US_011:
    Bir kayıtlı kullanıcı olarak,
    body bölümünde bulunan departmanların sayfalarına erişebilmeli ve seçtiğim departman için randevu talebi oluşturabilmeliyim.

    TC_001: Ana sayfa Body bölümünde “Departments” alanındaki kart/metinlerin görünür ve tıklanabilir olduğunu doğrulamak
    TC_002: Body bölümündeki bir departman kartına tıklayınca doğru departman sayfasına yönlendirdiğini doğrulamak
    TC_003: Body’den gidilen seçili departman sayfasında Appointment Booking formundaki tüm elemanların görünür ve işlevsel olduğunu doğrulamak
    TC_004: Body’den gidilen departman sayfasında geçerli bilgilerle randevu oluşturulabildiğini test etmek
    TC_005: Geçmiş tarih girildiğinde randevu oluşturulamadığını doğrulamak
    TC_006: Standart dışıtelefon numarası girildiğinde randevu oluşturulamadığını doğrulamak
    TC_007: Form alanları boş bırakıldığında randevu oluşturulamadığını test etmek

     */

    @Test
    public void TC_001_verifyDepartmentsCardsVisibleAndClickableOnHomeBody() {

        ortakPages = new OrtakPages();
        adminPages = new AdminPages();


        //1. Kullanıcı ana sayfaya gider
        Driver.getDriver().get(ConfigReader.getProperty("url"));

        //2. Kullanıcı sisteme giriş yapar
        adminPages.signInButton.click();
        adminPages.eMailBox.sendKeys("user.nursenem@loyalfriendcare.com");
        adminPages.passwordBox.sendKeys("LFCare.0201");
        adminPages.submitButton.click();


        //3. Ana sayfada Body bölümünü görüntüler
        //4. Body’de “Departments” alanının göründüğünü doğrular
        Assert.assertTrue(ortakPages.departmentsLink.isDisplayed(),
                "Departments linki görünmüyor!");


        //5.Departman kart/metinlerinin tıklanabilir olduğunu doğrular
        for (WebElement card : ortakPages.departmentCards) {
            // görünürlük
            Assert.assertTrue(card.isDisplayed(), "Bir department kartı görünür değil!");

            // tıklanabilirlik
            Assert.assertTrue(card.isEnabled(), "Bir department kartı tıklanabilir değil!");
        }
        //6. Sign out yapılır.
        adminPages.signOutButton.click();

        Driver.quitDriver();

    }

    @Test (priority = 1)
    public void TC_002_verifyClickingDepartmentCardNavigatesToCorrectDepartmentPage() {

        ortakPages  = new OrtakPages();
        adminPages  = new AdminPages();

        //1. Kullanıcı ana sayfaya gider
        Driver.getDriver().get(ConfigReader.getProperty("url"));

        //2. Kullanıcı sisteme giriş yapar
        adminPages.signInButton.click();
        adminPages.eMailBox.sendKeys("user.nursenem@loyalfriendcare.com");
        adminPages.passwordBox.sendKeys("LFCare.0201");
        adminPages.submitButton.click();

        //3. Ana sayfada Body bölümünü görüntüler
        //4. Açılan sayfanın Wellness departman sayfası olduğunu doğrular
        ortakPages.departmentCards.get(0).click();

        String currentUrl   = Driver.getDriver().getCurrentUrl().toLowerCase();
        String expectedUrlContains = "wellness";

        Assert.assertTrue(currentUrl.contains("wellness"),
                "Açılan sayfa Wellness departman sayfası değil!");


        //5. Sign out yapar.
        adminPages.signOutButton.click();

        Driver.quitDriver();
    }

    @Test (priority = 2)
    public void TC_003_verifyAppointmentFormElementsVisibleAndFunctionalOnSelectedDepartmentPage() {

        ortakPages = new OrtakPages();
        adminPages = new AdminPages();
        SoftAssert softAssert = new SoftAssert();

        //1. Kullanıcı ana sayfaya gider
        Driver.getDriver().get(ConfigReader.getProperty("url"));

        //2. Kullanıcı sisteme giriş yapar
        adminPages.signInButton.click();
        adminPages.eMailBox.sendKeys("user.nursenem@loyalfriendcare.com");
        adminPages.passwordBox.sendKeys("LFCare.0201");
        adminPages.submitButton.click();

        //3. “Wellness” departman kartına tıklar
        ortakPages.departmentCards.get(0).click();

        //4. Departman sayfasında Appointment Booking formunu görüntüler
        softAssert.assertTrue(ortakPages.appointmentBookingForm.isDisplayed(), "Form görünmüyor!");

        //5. Tarih alanının işlevsel olduğunu doğrular
        softAssert.assertTrue(ortakPages.dateInput.isDisplayed(), "Tarih alanı görünmüyor!");
        softAssert.assertTrue(ortakPages.dateInput.isEnabled(), "Tarih alanı işlevsel değil!");

        //6. Telefon alanının işlevsel olduğunu doğrular
        softAssert.assertTrue(ortakPages.phoneNumberInput.isDisplayed(), "Telefon alanı görünmüyor!");
        softAssert.assertTrue(ortakPages.phoneNumberInput.isEnabled(), "Telefon alanı işlevsel değil!");

        //7. Departman seçim kutusunun işlevsel olduğunu doğrular
        softAssert.assertTrue(ortakPages.departmentBox.isDisplayed(), "Departman kutusu görünmüyor!");
        softAssert.assertTrue(ortakPages.departmentBox.isEnabled(), "Departman kutusu işlevsel değil!");


        //8. Doktor seçim kutusunun işlevsel olduğunu doğrular
        softAssert.assertTrue(ortakPages.doctorBox.isDisplayed(), "Doktor kutusu görünmüyor!");
        softAssert.assertTrue(ortakPages.doctorBox.isEnabled(), "Doktor kutusu işlevsel değil!");

        //9. Mesaj kutusunun işlevsel olduğunu doğrular
        softAssert.assertTrue(ortakPages.messageTextarea.isDisplayed(), "Mesaj alanı görünmüyor!");
        softAssert.assertTrue(ortakPages.messageTextarea.isEnabled(), "Mesaj alanı işlevsel değil!");


        //10.“Appointment Booking” butonunun işlevsel olduğunu doğrular
        softAssert.assertTrue(ortakPages.submitAppointmentButton.isDisplayed(), "Appointment butonu görünmüyor!");
        softAssert.assertTrue(ortakPages.submitAppointmentButton.isEnabled(), "Appointment butonu işlevsel değil!");

        //11. Sign out yapar.
        adminPages.signOutButton.click();

        Driver.quitDriver();

        softAssert.assertAll();

    }

    @Test (priority = 3)
    public void TC_004_verifyAppointmentCanBeCreatedWithValidDataFromDepartmentPage() {

        ortakPages = new OrtakPages();
        adminPages = new AdminPages();

        //1. Kullanıcı ana sayfaya gider
        Driver.getDriver().get(ConfigReader.getProperty("url"));

        //2. Kullanıcı sisteme giriş yapar
        adminPages.signInButton.click();
        adminPages.eMailBox.sendKeys("user.nursenem@loyalfriendcare.com");
        adminPages.passwordBox.sendKeys("LFCare.0201");
        adminPages.submitButton.click();

        //3. “Wellness” departman kartına tıklar
        ortakPages.departmentCards.get(0).click();

        //4. Appointment Booking formunu açar
        Assert.assertTrue(ortakPages.appointmentBookingForm.isDisplayed(), "Appointment formu görünmüyor!");

        //5. Tarih alanına gelecek tarih girer
        String futureDate = java.time.LocalDate.now()
                .plusDays(7)
                .format(java.time.format.DateTimeFormatter.ofPattern("dd-MM-yyyy"));

        ortakPages.dateInput.clear();
        ortakPages.dateInput.sendKeys(futureDate);

        //6. Telefon alanına geçerli numara girer
        ortakPages.phoneNumberInput.clear();
        ortakPages.phoneNumberInput.sendKeys("5551234567");

        // Departmanin Wellness oldugunu dogrular
        String selectedDepartment = ortakPages.departmentBox.getText().trim();
        Assert.assertTrue(selectedDepartment.equalsIgnoreCase("Wellness"),
                "Department kutusunda Wellness seçili değil! Gerçek: " + selectedDepartment);

        //7. Doktor’u seçer
        Select selectDoctor = new Select(ortakPages.doctorDropdown);
        selectDoctor.selectByVisibleText("Dr. Alejandro Martinez");

        //8. Mesaj yazar.
        ortakPages.messageTextarea.clear();
        ortakPages.messageTextarea.sendKeys("Test");

        //9. “Appointment Booking” butonuna tıklar.
        ortakPages.submitAppointmentButton.click();

        //10. Randevu onay mesajını görüntüler
        Assert.assertTrue(ortakPages.successAlert.isDisplayed(), "Randevu onay mesajı görünmedi!");

        //11. Sign out yapar.
        adminPages.signOutButton.click();
        Driver.quitDriver();


    }

    @Test (priority = 4)
    public void TC_005_verifyAppointmentCreationBlockedForPastDate() {

        ortakPages = new OrtakPages();
        adminPages = new AdminPages();
        SoftAssert softAssert = new SoftAssert();

        //1. Kullanıcı ana sayfaya gider
        Driver.getDriver().get(ConfigReader.getProperty("url"));

        //2. Kullanıcı sisteme giriş yapar
        adminPages.signInButton.click();
        adminPages.eMailBox.sendKeys("user.nursenem@loyalfriendcare.com");
        adminPages.passwordBox.sendKeys("LFCare.0201");
        adminPages.submitButton.click();

        //3. “Wellness” departman kartına tıklar
        ortakPages.departmentCards.get(0).click();

        //4. Appointment Booking formunu açar
        softAssert.assertTrue(ortakPages.appointmentBookingForm.isDisplayed(), "Appointment formu görünmüyor!");

        //5. Tarih alanına gecmiş tarih girer
        String pastDate = java.time.LocalDate.now()
                .minusDays(1)
                .format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        ortakPages.dateInput.clear();
        ortakPages.dateInput.sendKeys(pastDate);

        //6. Telefon alanına geçerli numara girer
        ortakPages.phoneNumberInput.clear();
        ortakPages.phoneNumberInput.sendKeys("5551234567");

        //7. Doktor’u seçer
        Select selectDoctor = new Select(ortakPages.doctorDropdown);
        selectDoctor.selectByVisibleText("Dr. Alejandro Martinez");

        //8. Mesaj yazar.
        ortakPages.messageTextarea.clear();
        ortakPages.messageTextarea.sendKeys("Negative test test: past date should be blocked.");

        //9. “Appointment Booking” butonuna tıklar.
        ortakPages.submitAppointmentButton.click();

        //10. Randevu red mesajını görüntüler
        boolean successVisible = false;
        try {
            successVisible = ortakPages.successAlert.isDisplayed();
        } catch (Exception e){}


        softAssert.assertFalse(successVisible, "Geçmiş tarih ile randevu OLUŞTURULMAMALIYDI, ancak success mesajı göründü!");

        //11. Sign out yapar.
        adminPages.signOutButton.click();
        Driver.quitDriver();

        softAssert.assertAll();
    }

    @Test (priority = 5)
    public void TC_006_verifyAppointmentCreationBlockedForInvalidPhoneNumber() {
        ortakPages = new OrtakPages();
        adminPages = new AdminPages();
        SoftAssert softAssert = new SoftAssert();

        //1. Kullanıcı ana sayfaya gider
        Driver.getDriver().get(ConfigReader.getProperty("url"));

        //2. Kullanıcı sisteme giriş yapar
        adminPages.signInButton.click();
        adminPages.eMailBox.sendKeys("user.nursenem@loyalfriendcare.com");
        adminPages.passwordBox.sendKeys("LFCare.0201");
        adminPages.submitButton.click();

        //3. “Wellness” departman kartına tıklar
        ortakPages.departmentCards.get(0).click();

        //4. Appointment Booking formunu açar
        softAssert.assertTrue(ortakPages.appointmentBookingForm.isDisplayed(), "Appointment formu görünmüyor!");

        //5. Tarih alanına gelecek tarih girer
        String futureDate = java.time.LocalDate.now()
                .plusDays(7)
                .format(java.time.format.DateTimeFormatter.ofPattern("dd-MM-yyyy"));

        ortakPages.dateInput.clear();
        ortakPages.dateInput.sendKeys(futureDate);

        //6. Telefon alanına gecersiz numara (harf iceren numara) girer
        ortakPages.phoneNumberInput.clear();
        ortakPages.phoneNumberInput.sendKeys("abc12345");

        //7. Doktor’u seçer
        Select selectDoctor = new Select(ortakPages.doctorDropdown);
        selectDoctor.selectByVisibleText("Dr. Alejandro Martinez");

        //8. Mesaj yazar.
        ortakPages.messageTextarea.clear();
        ortakPages.messageTextarea.sendKeys("Negative test: invalid phone number should be blocked.");

        //9. “Appointment Booking” butonuna tıklar.
        ortakPages.submitAppointmentButton.click();

        //10. Randevu red mesajını görüntüler
        boolean successVisible = false;
        try {
            successVisible = ortakPages.successAlert.isDisplayed();
        } catch (Exception e) {
            // element bulunmazsa false kalır
        }


        softAssert.assertFalse(successVisible,
                "Geçersiz telefon numarası ile randevu OLUŞTURULMAMALIYDI, ancak success mesajı göründü!");

        //11. Sign out yapar.
        adminPages.signOutButton.click();
        Driver.quitDriver();

        softAssert.assertAll();

    }

    @Test (priority = 6)
    public void TC_007_verifyAppointmentCreationBlockedWhenFormFieldsAreEmpty() {

        ortakPages = new OrtakPages();
        adminPages = new AdminPages();
        SoftAssert softAssert = new SoftAssert();

        //1. Kullanıcı ana sayfaya gider
        Driver.getDriver().get(ConfigReader.getProperty("url"));

        //2. Kullanıcı sisteme giriş yapar
        adminPages.signInButton.click();
        adminPages.eMailBox.sendKeys("user.nursenem@loyalfriendcare.com");
        adminPages.passwordBox.sendKeys("LFCare.0201");
        adminPages.submitButton.click();

        //3. “Wellness” departman kartına tıklar
        ortakPages.departmentCards.get(0).click();

        //4. Appointment Booking formunu açar
        softAssert.assertTrue(ortakPages.appointmentBookingForm.isDisplayed(), "Appointment formu görünmüyor!");

        //5. “Appointment Booking” butonuna tıklar.
        ortakPages.submitAppointmentButton.click();

        //6. Randevu olusturulamadi uyarısını görüntüler
        boolean successVisible = false;
        try {
            successVisible = ortakPages.successAlert.isDisplayed();
        } catch (Exception e) {
            // Element DOM'da yoksa false kalır
        }

        softAssert.assertFalse(successVisible,
                "Form alanları boşken randevu OLUŞTURULMAMALIYDI, ancak success mesajı göründü!");

        //7. Sign out yapar.
        adminPages.signOutButton.click();
        Driver.quitDriver();

        softAssert.assertAll();

    }







}
