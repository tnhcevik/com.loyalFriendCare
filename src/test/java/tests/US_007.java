package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AdminPages;
import utilities.ConfigReader;
import utilities.Driver;
import utilities.ReusableMethods;

public class US_007 {
    //USER STORY - Bir ziyaretçi olarak, siteye üye olabilmek için üye kayıt formuna erisebilmek
    // ve üye kayıt formunu doldurup kaydımı tamamlayabilmek istiyorum. (signUp)

    AdminPages adminPages = new AdminPages();
    String kullaniciAdi = "kullanici123nesimi";
    String emailAdres = "nesimi.ergun123ia@lfqc.com";
    String emailAdresYanlisFormat = "nesimi.ergun123lfqc.com";
    String password = "nesimi34523!5";
    String passwordTekrar = password;
    String passwordTekrarHatali = password + 1;

    @Test(priority = -1)
    public void kayitFormDeneme() {
        // TC01 Kayıt formunda kullanıcı bilgileri girişi için gereken bütün alanların bulunduğunu test etmek

        //1. Ziyaretçi tarayıcı üzerinden ana sayfayı açar.
        Driver.getDriver().get(ConfigReader.getProperty("url"));
        ReusableMethods.bekle(1);
        //2. Sign Up butonunu görüntüler ve tıklar.
        adminPages.signUpButton.click();
        //3. Üye kayıt form sayfasının açıldığını görür
        // ve username, email adres, password ve password tekrar alanlarının görüntülendiğini test eder.
        Assert.assertTrue(adminPages.userNameBox.isEnabled());
        Assert.assertTrue(adminPages.eMailBox.isEnabled());
        Assert.assertTrue(adminPages.passwordBox.isEnabled());
        Assert.assertTrue(adminPages.confirmPasswordBox.isEnabled());
        Driver.quitDriver();
    }

    @Test
    public void kayitFormBasarili() {
        adminPages = new AdminPages();
        // TC02 Ziyaretçinin yeni bir kullanıcı için formu valid bilgilerle
        // doldurabildiğini ve kayıt olduğu bilgisi aldığını test etmek.

        //1. Ziyaretçi tarayıcı üzerinden ana sayfayı açar.
        Driver.getDriver().get(ConfigReader.getProperty("url"));
        ReusableMethods.bekle(1);
        //2. Sign Up butonunu görüntüler ve tıklar.
        adminPages.signUpButton.click();
        //3. Üye kayıt form sayfasının açıldığını görür ve valid girişler yapıp, Sign Up butonuna tıklar.
        adminPages.userNameBox.sendKeys(kullaniciAdi);
        adminPages.eMailBox.sendKeys(emailAdres);
        adminPages.passwordBox.sendKeys(password);
        adminPages.confirmPasswordBox.sendKeys(passwordTekrar);
        adminPages.submitButton.submit();
        ReusableMethods.bekle(1);
        //4. Anasayfaya yönlendirildiğini ve header bölümünde SignOut butonu olduğunu görüntüler.
        Assert.assertTrue(adminPages.signOutButton.isEnabled());
        Driver.quitDriver();
    }

    @Test
    public void kayitFormBasarisiz() {
        adminPages = new AdminPages();
        //TC03 Ziyaretçinin yeni bir kullanıcı için kaydolurken kayıtlı bir kullanıcı bilgileriyle
        // formu doldurduğunu ve kayıt olamadığını test etmek.

        //1. Ziyaretçi tarayıcı üzerinden ana sayfayı açar.
        Driver.getDriver().get(ConfigReader.getProperty("url"));
        ReusableMethods.bekle(1);
        //2. Sign Up butonunu görüntüler ve tıklar.
        adminPages.signUpButton.click();
        //3. Üye kayıt form sayfasının açıldığını görür ve kayıtlı bir kullanıcıya ait
        // girişleri yapıp, Sign Up butonuna tıklar.
        adminPages.userNameBox.sendKeys(kullaniciAdi);
        adminPages.eMailBox.sendKeys(emailAdres);
        adminPages.passwordBox.sendKeys(password);
        adminPages.confirmPasswordBox.sendKeys(passwordTekrar);
        adminPages.submitButton.submit();
        ReusableMethods.bekle(1);
        //4. Hata aldığı için aynı sayfada kaldığını ve sayfadaki bir webelement' in bulunduğunu görüntüler.
        Assert.assertTrue(adminPages.userNameBox.isDisplayed());
        Driver.quitDriver();
    }

    @Test
    public void kayitFormBasarisizBosGirisle() {
        adminPages = new AdminPages();
        //TC04 Gerekli alanlara giriş yapılmadığı durumda hata mesajı verdiğini doğrulamak

        //1. Ziyaretçi tarayıcı üzerinden ana sayfayı açar.
        Driver.getDriver().get(ConfigReader.getProperty("url"));
        ReusableMethods.bekle(1);
        //2. Sign Up butonunu görüntüler ve tıklar.
        adminPages.signUpButton.click();
        //3. Üye kayıt form sayfasının açıldığını görür ve username, email adres, password
        // ve password tekrar alanları boşken Sign Up butonuna tıklar.
        adminPages.submitButton.submit();
        ReusableMethods.bekle(1);
        //4. Hata aldığı için aynı sayfada kaldığını ve sayfadaki bir webelement' in bulunduğunu görüntüler.
        Assert.assertTrue(adminPages.userNameBox.isDisplayed());
        Driver.quitDriver();
    }

    @Test
    public void kayitFormBasarisizSifreTekrarHata() {
        adminPages = new AdminPages();
        //TC05 Yeni bir kullanıcı için kaydolurken Şifre ve Şifre Tekrar eşleşmeme kontrolü test etmek

        //1. Ziyaretçi tarayıcı üzerinden ana sayfayı açar.
        Driver.getDriver().get(ConfigReader.getProperty("url"));
        ReusableMethods.bekle(1);
        //2. Sign Up butonunu görüntüler ve tıklar.
        adminPages.signUpButton.click();
        //3. Üye kayıt form sayfasının açıldığını görür ve username, email adres uygun şekilde,
        // password ve password tekrar alanlarını farklı değerlerle doldurup Sign Up butonuna tıklar.
        adminPages.userNameBox.sendKeys(kullaniciAdi);
        adminPages.eMailBox.sendKeys(emailAdres);
        adminPages.passwordBox.sendKeys(password);
        adminPages.confirmPasswordBox.sendKeys(passwordTekrarHatali);
        adminPages.submitButton.submit();
        ReusableMethods.bekle(1);
        //4. Hata aldığı için aynı sayfada kaldığını ve sayfadaki bir webelement' in bulunduğunu görüntüler.
        Assert.assertTrue(adminPages.userNameBox.isDisplayed());
        Driver.quitDriver();
    }
    @Test
    public void kayitFormBasarisizEmailFormatHata() {
        adminPages = new AdminPages();
        //TC06 Ziyaretçinin yeni bir kullanıcı için kaydolurken doğru e-mail formatı için kontrol yaptığını test etmek

        //1. Ziyaretçi tarayıcı üzerinden ana sayfayı açar.
        Driver.getDriver().get(ConfigReader.getProperty("url"));
        ReusableMethods.bekle(1);
        //2. Sign Up butonunu görüntüler ve tıklar.
        adminPages.signUpButton.click();
        //3. Üye kayıt form sayfasının açıldığını görür ve username, password ve password tekrar alanlarını
        // doğru değerlerle doldurur, email adres formata aykırı şekilde doldurur, Sign Up butonuna tıklar.
        adminPages.userNameBox.sendKeys(kullaniciAdi);
        adminPages.eMailBox.sendKeys(emailAdresYanlisFormat);
        adminPages.passwordBox.sendKeys(password);
        adminPages.confirmPasswordBox.sendKeys(passwordTekrar);
        adminPages.submitButton.submit();
        ReusableMethods.bekle(1);
        //4. Hata aldığı için aynı sayfada kaldığını ve sayfadaki bir webelement' in bulunduğunu görüntüler.
        Assert.assertTrue(adminPages.userNameBox.isDisplayed());
        Driver.quitDriver();
    }
}