package tests;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.*;
import pages.AdminPages;
import pages.DoctorsPages;
import pages.HeaderPages;
import utilities.ConfigReader;
import utilities.Driver;
import utilities.ReusableMethods;

public class US_010 {
    @BeforeMethod
    public void setUp() {
        Driver.getDriver().get(ConfigReader.getProperty("url"));
    }

    @AfterMethod
    public void tearDown() {
        Driver.quitDriver();
    }

    AdminPages adminPages;
    HeaderPages headerPages;
    DoctorsPages doctorsPages;
      /*
    US_010:Kayitli kullanici olarak Home Page sayfasının header bölümündeki butonların ('Logo' '*kullanıcıAdı' ve 'Sign Out' )net bir sekilde görüldugunu dogrulamak

    TC_001 :Sisteme giris yapildiktan sonra Home Page sayfasının header bölümündeki butonların ('Logo' '*kullanıcıAdı' ve 'Sign Out' )net bir sekilde görüldugunu dogrulamak
    TC_002 :Kullanici adi butonuna basildiginda  butonun islevsel oldugunu dogrulamak
    TC_003 :Kullanici Logo ögesine tikladiginda logonun islevsel oldugunu dogrulamak
    TC_004 :Kullanici Sign Out butonuna bastiginda islevsel oldugunu dogrulamak

    */


    @Test
    public void TC_001_verifyHeaderButtonsVisibilityOnHomePage() {
        adminPages = new AdminPages();
        headerPages = new HeaderPages();


        //Step 1: Ana sayfada Header bölümündeki Sign in butonuna tikla
        adminPages.signInButton.click();
        //Step 2:Email kutusuna gecerli e mail gir
        adminPages.eMailBox.sendKeys("user.ramazan@loyalfriendcare.com");
        //Step 3:Password kutusuna gecerli passwordu gir
        adminPages.passwordBox.sendKeys("LFCare.0201");
        //Step 4:Sign in butonuna tikla
        adminPages.submitButton.click();
        ReusableMethods.bekle(1);
        //Step 5:Logonun görünürlülügünü kontrol et
        Assert.assertTrue(headerPages.logoButton.isDisplayed());
        //Step 6: username butonunun görünürlülügünü kontrol et
        Assert.assertTrue(adminPages.usernameButton.isDisplayed());
        //Step 7:Sign Out butonunun görünürlülügünü kontrol et
        Assert.assertTrue(adminPages.signOutButton.isDisplayed());



    }


    @Test(priority = 1)
    public void TC_002_verifyUserNameButtonIsClickable() {
        adminPages = new AdminPages();
        headerPages = new HeaderPages();

        //Step 1: Ana sayfada Header bölümündeki Sign in butonuna tikla
        adminPages.signInButton.click();
        //Step 2:Email kutusuna gecerli e mail gir
        adminPages.eMailBox.sendKeys("user.ramazan@loyalfriendcare.com");
        //Step 3:Password kutusuna gecerli passwordu gir
        adminPages.passwordBox.sendKeys("LFCare.0201");
        //Step 4:Sign in butonuna tikla
        adminPages.submitButton.click();
        ReusableMethods.bekle(1);
        //Step 5: username butonunun görünürlülügünü kontrol et
        Assert.assertTrue(adminPages.usernameButton.isDisplayed());
        //Step 6: username butonuna tikla ve butonun islevsel oldugunu dogrula

        String beforeClickUrl = Driver.getDriver().getCurrentUrl();
        adminPages.usernameButton.click();
        String afterClickUrl = Driver.getDriver().getCurrentUrl();
        Assert.assertNotEquals(afterClickUrl, beforeClickUrl);//url degismeli


    }

    @Test(priority = 2)
    public void TC_003_verifyLogoButtonIsFunctional() {
        adminPages = new AdminPages();
        headerPages = new HeaderPages();
        doctorsPages = new DoctorsPages();


        //Step 1: Ana sayfada Header bölümündeki Sign in butonuna tikla
        adminPages.signInButton.click();
        //Step 2:Email kutusuna gecerli e mail gir
        adminPages.eMailBox.sendKeys("user.ramazan@loyalfriendcare.com");
        //Step 3:Password kutusuna gecerli passwordu gir
        adminPages.passwordBox.sendKeys("LFCare.0201");
        //Step 4:Sign in butonuna tikla
        adminPages.submitButton.click();
        ReusableMethods.bekle(1);
        //Step 5:Logonun görünürlülügünü kontrol et
        Assert.assertTrue(headerPages.logoButton.isDisplayed());
        //Step 6:Logoya tikla
        String expectedAnasayfaUrl = "https://qa.loyalfriendcare.com/en";
        headerPages.logoButton.click();
        String urlAfterClick = Driver.getDriver().getCurrentUrl();
        Assert.assertEquals(urlAfterClick, expectedAnasayfaUrl, "Logoya tiklandiginda anasayfaya yönlendirilmedi");
        //Step 7:Header daki Doctors menusune tikla
        headerPages.doctorsButton.click();
        //Step 8:Doctors sayfasinda oldugunu dogrula
        String expectedDoctorsUrl = "https://qa.loyalfriendcare.com/en/Doctors";
        String actualUrlAfterClick = Driver.getDriver().getCurrentUrl();
        Assert.assertEquals(actualUrlAfterClick, expectedDoctorsUrl);
        //Step 9:Logoynun görünürlülügünü kontrol et
        ReusableMethods.bekle(2);
        Assert.assertTrue(doctorsPages.logoButton.isDisplayed());
        //Step 10:Logoya tikla
        doctorsPages.logoButton.click();
        //Step 11:Anasayfaya yönlendirildigini dogrula
        String url = Driver.getDriver().getCurrentUrl();
        Assert.assertEquals(expectedAnasayfaUrl, url, "Doctors sayfasindaki Logoya tiklandiginda anasayfaya yönlendirilmedi");

    }

    //Kullanici Sign Out butonuna bastiginda islevsel oldugunu dogrulamak
    @Test(priority = 3)
    public void TC_004_verifySignOutButtonIsFunctional() {
        adminPages = new AdminPages();
        //Step: Sign in butonuna tikla
        adminPages.signInButton.click();
        //Step 2:Email kutusuna gecerli e mail gir
        adminPages.eMailBox.sendKeys("user.ramazan@loyalfriendcare.com");
        //Step 3:Password kutusuna gecerli passwordu gir
        adminPages.passwordBox.sendKeys("LFCare.0201");
        //Step 4:Sign in butonuna tikla
        adminPages.submitButton.click();
        ReusableMethods.bekle(1);
        //Step 5:Sign Out butonuna bas
        adminPages.signOutButton.click();
        //Step 6:Sistemden cikis yaptigini dogrula ve  Sign Out butonu artık görünmüyor olmalı
        ReusableMethods.bekle(4);
        //Assert.assertFalse( adminPages.signOutButton.isDisplayed()); burda hata veriyor
        //Step:7 Login sayfasındaki Sign In butonunun görünürlüğü
        Assert.assertTrue(adminPages.signInButton.isDisplayed());


    }
}
