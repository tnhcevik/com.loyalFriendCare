package tests;

import org.openqa.selenium.Keys;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.AdminPages;
import pages.HeaderPages;
import pages.OrtakPages;
import utilities.ConfigReader;
import utilities.Driver;
import utilities.ReusableMethods;

public class US_019 {
    @BeforeMethod
    public void setUp() {
        Driver.getDriver().get(ConfigReader.getProperty("url"));
    }

    @AfterMethod
    public void tearDown() {
        Driver.quitDriver();
    }

    HeaderPages headerPages;
    AdminPages adminPages;
    OrtakPages ortakPages;
    /*
    US_019:Bir kayıtlı kullanıcı olarak(kullanıcı ve admin), hesabımdan çıkış yapabilmek için Sign Out özelliğini kullanarak oturumumu güvenli bir şekilde kapatabilmeliyim.

    TC_001 :Kullanici rolu olarak header bölümünde Sign Out butonunu net bir sekilde görebildigini dogrulamak
    TC_002 :Admin rolu olarak header bölümünde Sign Out butonunun net olarak göründügünü dogrulamak
    TC_003 :Kullanici rolu olarak Sign Out butonuna basildiginda oturumun güvenli bir sekilde  kapattigini dogrulamak
    TC_004 :Kullanici rolu olarak Vaccinations sayfasinda  Sign Out butonuna basildiginda oturumun güvenli bir sekilde  kapattigini dogrulamak
    TC_005 :Admin rolu olarak Sign Out butonuna basildiginda oturumu güvenli bir sekilde kapattigini dogrulamak
    TC_006 :Admin rolu olarak Medicinies sayfasinda  Sign Out butonuna basildiginda oturumun güvenli bir sekilde  kapattigini dogrulamak


    */

    @Test
    public void TC_001_verifyHeaderSignOutButtonVisibleForUser() {
        adminPages=new AdminPages();

        //Step:1 Acilan sayfada header bölümünde Sign in butonunun görünürlülügünü dogrular
        Assert.assertTrue(adminPages.signInButton.isDisplayed(),"Sign in butonu görünmüyor");
        //Step :2 Sign in butonuna tikla
        adminPages.signInButton.click();
        //Step:3 Gecerli Email gir
        adminPages.eMailBox.sendKeys("user.ramazan@loyalfriendcare.com" + Keys.ENTER);
        //Step:4 Gecerli passwordu gir
        adminPages.passwordBox.sendKeys("LFCare.0201" + Keys.ENTER);
        //Step:5 Sisteme basariyla girdigini Sign out butonunun görünürlülügü ile kontrol et
        Assert.assertTrue(adminPages.signOutButton.isDisplayed(),"Sign out butonu görünmüyor");

    }

    @Test
    public void TC_002_verifyHeaderSignOutButtonVisibleForAdmin() {
        adminPages=new AdminPages();

        //Step:1 Acilan sayfada header bölümünde Sign in butonunun görünürlülügünü dogrular
        Assert.assertTrue(adminPages.signInButton.isDisplayed(),"Sign in butonu görünmüyor");
        //Step :2 Sign in butonuna tikla
        adminPages.signInButton.click();
        //Step:3 Gecerli Email gir
        adminPages.eMailBox.sendKeys("admin.ramazan@loyalfriendcare.com" + Keys.ENTER);
        //Step:4 Gecerli passwordu gir
        adminPages.passwordBox.sendKeys("LFCare.0201" + Keys.ENTER);
        //Step:5 Sisteme basariyla girdigini Sign out butonunun görünürlülügü ile kontrol et
        Assert.assertTrue(adminPages.signOutButton.isDisplayed(),"Sign out butonu görünmüyor");
    }

    @Test
    public void TC_003_verifyUserCanLogoutSafelyViaSignOutButton() {
        adminPages=new AdminPages();

        //Step:1 Acilan sayfada header bölümünde Sign in butonunun görünürlülügünü dogrular
        Assert.assertTrue(adminPages.signInButton.isDisplayed(),"Sign in butonu görünmüyor");
        //Step :2 Sign in butonuna tikla
        adminPages.signInButton.click();
        //Step:3 Gecerli Email gir
        adminPages.eMailBox.sendKeys("user.ramazan@loyalfriendcare.com" + Keys.ENTER);
        //Step:4 Gecerli passwordu gir
        adminPages.passwordBox.sendKeys("LFCare.0201" + Keys.ENTER);
        //Step:5 Sign out butonuna bas
        adminPages.signOutButton.click();
        //Step:6 Ana sayfaya yönlendirildigini ve sistemden cikis yaptigini kontrol eder
        String expectedUrl=ConfigReader.getProperty("url");
        String actualUrl=Driver.getDriver().getCurrentUrl();
        Assert.assertEquals(actualUrl,expectedUrl,"Ana sayfaya yönlendirilmiyor");
        //Step:7 Geri dön butonuna bas
        Driver.getDriver().navigate().back();
        //Step:8 cikis yaptiktan sonra geri tusuna basildiginda tekrar cikis yapmadan önceki sayfaya gitmedigini kontrol et sign in butonunun görünüyor olmasiyla
        ReusableMethods.bekle(2);
        Assert.assertTrue(adminPages.signInButton.isDisplayed());
        ReusableMethods.bekle(2);


    }

    @Test
    public void TC_004__verifyUserCanLogoutSafelyFromVaccinationsWithSignOut() {
        adminPages=new AdminPages();
        headerPages=new HeaderPages();
        ortakPages=new OrtakPages();

        //Step:1 Acilan sayfada header bölümünde Sign in butonunun görünürlülügünü dogrular
        Assert.assertTrue(adminPages.signInButton.isDisplayed(),"Sign in butonu görünmüyor");
        //Step :2 Sign in butonuna tikla
        adminPages.signInButton.click();
        //Step:3 Gecerli Email gir
        adminPages.eMailBox.sendKeys("user.ramazan@loyalfriendcare.com" + Keys.ENTER);
        //Step:4 Gecerli passwordu gir
        adminPages.passwordBox.sendKeys("LFCare.0201" + Keys.ENTER);
        //Step:5 Headerda Vaccinations görünürlülünü dogrular
        Assert.assertTrue(headerPages.vaccinationsButton.isDisplayed());
        //Step:6 Vaccinations menuye tikla
        headerPages.vaccinationsButton.click();
        //Step:7  Sign out butonunun görünürlülügünü kontrol et
        Assert.assertTrue(adminPages.signOutButton.isDisplayed(),"Sign out butonu görünmüyor");
        //Step:8 Sign out butonun tikla
        adminPages.signOutButton.click();
        //Step:9 Ana sayfaya yönlendirildigini ve sistemden cikis yaptigini kontrol eder
        String expectedUrl=ConfigReader.getProperty("url");
        String actualUrl=Driver.getDriver().getCurrentUrl();
        Assert.assertEquals(actualUrl,expectedUrl,"Ana sayfaya yönlendirilmiyor");
        ReusableMethods.bekle(2);
        //Step:10 Geri dön butonuna bas
        Driver.getDriver().navigate().back();
        ReusableMethods.bekle(2);
        //Step:11 Tekrar Vaccinations sayfasina ulasamadigini kontrol et user.name buton vasitasiyla
        Assert.assertFalse(ortakPages.userNameButton.isDisplayed());




    }

    @Test
    public void TC_005_verifyAdminCanLogoutSafelyViaSignOutButton() {
        adminPages=new AdminPages();
        ortakPages=new OrtakPages();

        //Step:1 Acilan sayfada header bölümünde Sign in butonunun görünürlülügünü dogrular
        Assert.assertTrue(adminPages.signInButton.isDisplayed(),"Sign in butonu görünmüyor");
        //Step :2 Sign in butonuna tikla
        adminPages.signInButton.click();
        //Step:3 Gecerli Email gir
        adminPages.eMailBox.sendKeys("admin.ramazan@loyalfriendcare.com" + Keys.ENTER);
        //Step:4 Gecerli passwordu gir
        adminPages.passwordBox.sendKeys("LFCare.0201" + Keys.ENTER);

        //Step:5 Sign Out butonuna bas
        adminPages.signOutButton.click();
        //Step:6 Ana sayfaya yönlendirildigini ve sistemden cikis yaptigini kontrol et
        String expectedUrl=ConfigReader.getProperty("url");
        String actualUrl=Driver.getDriver().getCurrentUrl();
        Assert.assertEquals(actualUrl,expectedUrl,"Ana sayfaya yönlendirilmiyor");
        ReusableMethods.bekle(2);
        //Step:10 Geri dön butonuna bas
        Driver.getDriver().navigate().back();
        ReusableMethods.bekle(2);
        //Step:11 cikis yaptiktan sonra geri tusuna basildiginda tekrar cikis yapmadan önceki sayfaya gitmedigini kontrol et sign in butonunun görünüyor olmasiyla
        Assert.assertTrue(adminPages.signInButton.isDisplayed());

    }

    @Test
    public void TC_006_verifyAdminCanLogoutSafelyFromMedicinesWithSignOut() {
        adminPages=new AdminPages();
        ortakPages=new OrtakPages();
        headerPages=new HeaderPages();

        //Step:1 Acilan sayfada header bölümünde Sign in butonunun görünürlülügünü dogrular
        Assert.assertTrue(adminPages.signInButton.isDisplayed(),"Sign in butonu görünmüyor");
        //Step :2 Sign in butonuna tikla
        adminPages.signInButton.click();
        //Step:3 Gecerli Email gir
        adminPages.eMailBox.sendKeys("admin.ramazan@loyalfriendcare.com" + Keys.ENTER);
        //Step:4 Gecerli passwordu gir
        adminPages.passwordBox.sendKeys("LFCare.0201" + Keys.ENTER);

        //Step :5 Headerda Medicinies menusunun  görünürlülünü dogrular
        Assert.assertTrue(headerPages.medicinesButton.isDisplayed());
        //Step:6  Medicinies menüsüne tikla
        headerPages.medicinesButton.click();
        //Step:7 Sign out butonunun görünürlülügünü kontrol et
        Assert.assertTrue(adminPages.signOutButton.isDisplayed());

        //Step:8 Sign Out butonuna tikla
        adminPages.signOutButton.click();

        //Step:9 Ana sayfaya yönlendirildigini ve sistemden cikis yaptigini kontrol et sign in butonunun görünürlülügüyle
        String expectedUrl=ConfigReader.getProperty("url");
        String actualUrl=Driver.getDriver().getCurrentUrl();
        Assert.assertEquals(actualUrl,expectedUrl);

        Assert.assertTrue(adminPages.signInButton.isDisplayed());
        //Step:10 Geri dön butonuna bas
        Driver.getDriver().navigate().back();
        ReusableMethods.bekle(2);
        //Step:11 Tekrar Medicinies sayfasina kayitli olarak ulasamadigini kontrol et
        String urlAfterBack=Driver.getDriver().getCurrentUrl();
        String anasayfaUrl=ConfigReader.getProperty("url");
        Assert.assertEquals(urlAfterBack,anasayfaUrl);
        System.out.println(urlAfterBack);
        System.out.println(anasayfaUrl);


    }


}
