package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.OrtakPages;
import utilities.ConfigReader;
import utilities.Driver;
import utilities.ReusableMethods;
import utilities.TestBaseRapor;

import java.io.ObjectInputFilter;

public class US_003 {
    OrtakPages ortakPages;

    /*
 US_003:Ziyaretcinin Home Page sayfasinda tüm ana menü öğelerini net bir şekilde görebilmesini dogrulamak

 TC_001 :Ziyaretcinin Home Page sayfasinda tüm ana menü öğelerini net bir şekilde görebilmesini dogrulamak
 TC_002 :Ana Sayfa Başlığı bölümündeki 'Home' menü öğesine tiklandiginda ana sayfaya yönlendirdiğinin doğrulama testi
 TC_003 :Ana Sayfa Başlığı bölümündeki 'About Us' menü öğesine tiklandiginda About US sayfasina yönlendirdiğinin ve acilan sayfada baslik ismi olarak About Us net olarak göründügü dogrulamak
 TC_004 :Ana Sayfa Başlığı bölümündeki 'Departments' menü öğesine tiklandiginda Departments sayfasina yönlendirdiğinin ve acilan sayfada baslik ismi olarak Departments net olarak göründügü dogrulamak
 TC_005 :Ana Sayfa Başlığı bölümündeki 'Doctors' menü öğesine tiklandiginda Doctors sayfasina yönlendirdiğinin ve acilan sayfada baslik ismi olarak Doctors net olarak göründügü dogrulamak
 TC_006 :Ana Sayfa Başlığı bölümündeki 'Medicinies' menü öğesine tiklandiginda Medicinies sayfasina yönlendirdiğinin ve acilan sayfada baslik ismi olarak Medicinies net olarak göründügü dogrulamak
 TC_007 :Ana Sayfa Başlığı bölümündeki 'Vaccinations' menü öğesine tiklandiginda Vaccinations sayfasina yönlendirdiğinin ve acilan sayfada baslik ismi olarak Vaccinations net olarak göründügü dogrulamak


 */
    @Test
    public void TC_001_verifyHeaderMenuItemsAreVisible() {

        ortakPages = new OrtakPages();

        //URL aç
        Driver.getDriver().get(ConfigReader.getProperty("url"));
        SoftAssert softAssert = new SoftAssert();

        // Menü itemlarının görünür olup olmadığını kontrol et
        softAssert.assertTrue(ortakPages.homeMenu.isDisplayed(), "Menu item görünür değil: " + ortakPages.homeMenu.getText());

        softAssert.assertTrue(ortakPages.aboutUsMenu.isDisplayed(), "Menu item görünür değil: " + ortakPages.aboutUsMenu.getText());
        softAssert.assertTrue(ortakPages.aboutUsMenu.isDisplayed(), "Menu item görünür değil: " + ortakPages.departmentsMenu.getText());
        softAssert.assertTrue(ortakPages.doctorsMenu.isDisplayed(), "Menu item görünür değil: " + ortakPages.doctorsMenu.getText());
        softAssert.assertTrue(ortakPages.medicinesMenu.isDisplayed(), "Menu item görünür değil: " + ortakPages.medicinesMenu.getText());
        softAssert.assertTrue(ortakPages.vaccinationsMenu.isDisplayed(), "Menu item görünür değil: " + ortakPages.vaccinationsMenu.getText());

        softAssert.assertAll();
        Driver.quitDriver();

    }

    //Ana Sayfa Başlığı bölümündeki 'Home' menü öğesine tiklandiginda ana sayfaya yönlendirdiğinin doğrulama testi
    @Test
    public void TC_002_verifyHomeMenuRedirectsToHomePage() {

        ortakPages = new OrtakPages();
        // Step 1: URL aç
        Driver.getDriver().get(ConfigReader.getProperty("url"));

        // Step 2: Home menüye tıkla
        ortakPages.homeMenu.click();

        String urlAfterHomeClick = Driver.getDriver().getCurrentUrl();

        //Step 3:Home sayfasinin yenilendigini dogrula
        Assert.assertEquals(ConfigReader.getProperty("url"), urlAfterHomeClick, "Home click sonrası Home Page URL bekleniyor fakat farklı: " + urlAfterHomeClick);

        // Step 4: About Us menüye tıkla
        ortakPages.aboutUsMenu.click();

        //Step 5:About Us sayfasina yönlendirildigini dogrula
        String urlAfterAboutUsClick = Driver.getDriver().getCurrentUrl();
        Assert.assertTrue(urlAfterAboutUsClick.contains("/about"),
                "About Us yönlendirmesi başarısız!");

        // Step 6: Tekrar Home’a tıkla
        ortakPages.homeMenu.click();
        String urlAfterBackHomeClick = Driver.getDriver().getCurrentUrl();
        //Step 7:Home sayfasina yönlendirildigini dogrula
        Assert.assertEquals(ConfigReader.getProperty("url"), urlAfterBackHomeClick, "Tekrar Home Page'e yönlendirme başarısız!");

        // Step 8: sayfayi kapat
        Driver.quitDriver();


    }

    //Ana Sayfa Başlığı bölümündeki 'About Us' menü öğesine tiklandiginda About US sayfasina yönlendirdiğinin ve acilan sayfada baslik ismi olarak About Us net olarak göründügü dogrulamak
    @Test
    public void TC_003_verifyAboutUsMenuRedirectsToAboutUsPage() {
        ortakPages = new OrtakPages();
        // Step 1: URL aç
        Driver.getDriver().get(ConfigReader.getProperty("url"));

        // Step 2:About Us menüye tıkla
        ortakPages.aboutUsMenu.click();

        //Step 3:About Us sayfasina yönlendirildigini dogrula
        String expectedUrl = "https://qa.loyalfriendcare.com/en/about";
        String actualUrl = Driver.getDriver().getCurrentUrl();

        Assert.assertEquals(actualUrl, expectedUrl, "About Us yönlendirmesi başarısız!" + actualUrl);

        //Step 4:Sayfayi kapat
        Driver.quitDriver();

    }

    //Ana Sayfa Başlığı bölümündeki 'Departments' menü öğesine tiklandiginda Departments sayfasina yönlendirdiğinin ve acilan sayfada baslik ismi olarak Departments net olarak göründügü dogrulamak
    @Test
    public void TC_004_verifyDepartmentsMenuRedirectsToDepartmentsPage() {
        ortakPages = new OrtakPages();
        // Step 1: URL aç
        Driver.getDriver().get(ConfigReader.getProperty("url"));
        // Step 2:Departments menüye tıkla
        ortakPages.departmentsMenu.click();

        ReusableMethods.bekle(1);

        //Step 3:Departments sayfasina yönlendirildigini dogrula
        String expectedUrl = "https://qa.loyalfriendcare.com/en/Departments";
        String actualUrl = Driver.getDriver().getCurrentUrl();
        Assert.assertEquals(actualUrl, expectedUrl, "Departments yönlendirmesi başarısız!" + actualUrl);

        //Step 4:Sayfayi kapat
        Driver.quitDriver();

    }

    //Ana Sayfa Başlığı bölümündeki 'Doctors' menü öğesine tiklandiginda Doctors sayfasina yönlendirdiğinin ve acilan sayfada baslik ismi olarak Doctors net olarak göründügü dogrulamak
    @Test
    public void TC_005_verifyDoctorsMenuRedirectsToDoctorsPage() {
        ortakPages = new OrtakPages();
        // Step 1: URL aç
        Driver.getDriver().get(ConfigReader.getProperty("url"));
        // Step 2:Doctors menüye tıkla
        ortakPages.doctorsMenu.click();

        ReusableMethods.bekle(1);

        //Step 3:Doctors sayfasina yönlendirildigini dogrula
        String expectedUrl = "https://qa.loyalfriendcare.com/en/Doctors";
        String actualUrl = Driver.getDriver().getCurrentUrl();
        Assert.assertEquals(actualUrl, expectedUrl, "Doctors yönlendirmesi başarısız!" + actualUrl);
        //Step 4:Sayfayi kapat
        Driver.quitDriver();
    }

    //Ana Sayfa Başlığı bölümündeki 'Medicinies' menü öğesine tiklandiginda Medicinies sayfasina yönlendirdiğinin ve acilan sayfada baslik ismi olarak Medicinies net olarak göründügü dogrulamak

    @Test
    public void TC_006_verifyMedicinesMenuRedirectsToMedicinesPage() {
        ortakPages = new OrtakPages();
        // Step 1: URL aç
        Driver.getDriver().get(ConfigReader.getProperty("url"));
        // Step 2:Medicinies menüye tıkla
        ortakPages.medicinesMenu.click();
        ReusableMethods.bekle(1);

        //Step 3:Medicinies sayfasina yönlendirildigini dogrula
        String expectedUrl = "https://qa.loyalfriendcare.com/en/Medicines";
        String actualUrl = Driver.getDriver().getCurrentUrl();
        Assert.assertEquals(actualUrl, expectedUrl, "Medicines yönlendirmesi başarısız!" + actualUrl);
        //Step 4:Sayfayi kapat
        Driver.quitDriver();
    }


    //Ana Sayfa Başlığı bölümündeki 'Medicinies' menü öğesine tiklandiginda Medicinies sayfasina yönlendirdiğinin ve acilan sayfada baslik ismi olarak Medicinies net olarak göründügü dogrulamak
    @Test
    public void TC_007_verifyVaccinationsMenuRedirectsToVaccinationsPage() {
        ortakPages = new OrtakPages();
        // Step 1: URL aç
        Driver.getDriver().get(ConfigReader.getProperty("url"));
        // Step 2:Vaccinations menüye tıkla

        ortakPages.vaccinationsMenu.click();

        //Step 3:Vaccinations sayfasina yönlendirildigini dogrula
        String expectedUrl = "https://qa.loyalfriendcare.com/en/Vaccinations";
        String actualUrl = Driver.getDriver().getCurrentUrl();

        Assert.assertEquals(actualUrl, expectedUrl, "Vaccinations yönlendirmesi başarısız!" + actualUrl);

        //Step 4:Sayfayi kapat
        Driver.quitDriver();
    }


}
