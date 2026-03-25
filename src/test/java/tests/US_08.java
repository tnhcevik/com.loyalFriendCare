package tests;

import org.apache.hc.core5.reactor.Command;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.AdminPages;
import pages.OrtakPages;
import utilities.ConfigReader;
import utilities.Driver;
import utilities.ReusableMethods;

public class US_08 {
    @BeforeMethod
    public void setup() {
        Driver.getDriver().get(ConfigReader.getProperty("url"));
    }

    @AfterMethod
    public void tearDown() {
        Driver.quitDriver();
    }

    AdminPages adminPages;

    @Test
    public void TC_01() {
        adminPages = new AdminPages();
        //TC_01  Bir kullanici olarak, siteye giriş yapabilmek için login sayfasına erişebilmeli.
        /* 1-Tarayıcıya url girilir ve doğru adrese gidilir
           2-Budy bölümünde sign in butonuna basar.
           3-Login sayfasına erişir.
         */
        adminPages.signInButton.click();
    }

    @Test
    public void TC_02() {
        adminPages = new AdminPages();

        //TC_02 Giriş formunu doldurarak hesabıma giriş yapabilmek istiyorum(sign In)
           /* 1-User ıd ve password yazar.
           2-Sign in butonuna basar.
           3-Kullanıcı girişi yapar
         */

        adminPages.signInButton.click();
        adminPages.eMailBox.sendKeys("user.tunahan@loyalfriendcare.com");
        adminPages.passwordBox.sendKeys("LFCare.0201");
        adminPages.submitButton.click();
    }

    @Test
    public void TC_03() {

        adminPages = new AdminPages();
        //TC_03  Geçersiz e-posta ve geçersiz şifre testiyle giriş başarısız olmali
   /* 1-Geçersiz e-posta ve şifre girilmeli
    2-Hatalı giriş yapıldı uyarısı alınmalı ve giriş yapılamamalı
    */
        adminPages.signInButton.click();
        adminPages.eMailBox.sendKeys("user.tunahan@gmail.com");
        adminPages.passwordBox.sendKeys("LFCare.0202");
        adminPages.submitButton.click();

        String expectedHataMesaji = "These credentials do not match our records.";
        String actualHataMesaji = adminPages.errorMessage.getText();
        Assert.assertEquals(actualHataMesaji, expectedHataMesaji);
        System.out.println("Hata Mesajı: " + actualHataMesaji);
    }


    @Test
    public void TC_04() {
        adminPages = new AdminPages();
        // TC_04  Gecerli emali ve gecesiz sirfe ile giriş yapılamamalı
            /* 1-Geçerli e-posta ve  geçersiz şifre girilmeli
               2- Hatalı giriş yapıldı uyarısı alınmalı ve giriş yapılamamalı
             */
        adminPages.signInButton.click();
        adminPages.eMailBox.sendKeys("user.tunahan@loyalfriendcare.com");
        adminPages.passwordBox.sendKeys("LFCare.0202");
        adminPages.submitButton.click();

        String expectedHataMesaji = "These credentials do not match our records.";
        String actualHataMesaji = adminPages.errorMessage.getText();
        Assert.assertEquals(actualHataMesaji, expectedHataMesaji);
        System.out.println("Hata Mesajı: " + actualHataMesaji);
    }

    @Test
    public void TC_05() {
        adminPages = new AdminPages();
        //TC_05   Gecersiz email ve gecerli sifre ile giriş yapılamamalı
            /* 1-Geçersiz  e-posta ve geçerli şifre girilmeli
               2-Hatalı giriş yapıldı uyarısı alınmalı ve giriş yapılamamalı
             */
        adminPages.signInButton.click();
        adminPages.eMailBox.sendKeys("user.tunahan@gmail.com");
        adminPages.passwordBox.sendKeys("LFCare.0201");
        adminPages.submitButton.click();

        String expectedhatamesajı = "These credentials do not match our records.";
        String actualhatamesajı = adminPages.errorMessage.getText();
        Assert.assertEquals(expectedhatamesajı, actualhatamesajı);
        System.out.println("Hata Mesajı: " + actualhatamesajı);
    }

    @Test
    public void TC_06() {
        adminPages = new AdminPages();
        //TC_06  E-posta ve şifre metin kutuları boş bırakıldığında oturum açılamaması
        // 1-e-mail ve şifre kutuları boş iken sıgn ın butonu tıklandıgında giriş yapılamamalı
        adminPages.signInButton.click();
        adminPages.eMailBox.sendKeys("");
        adminPages.passwordBox.sendKeys("");
        adminPages.submitButton.click();

        String expectedMesaj = "Lütfen bu alanı doldurun."; // tarayıcı diline göre değişebilir
        Assert.assertEquals(adminPages.eMailBox.getAttribute("validationMessage"), expectedMesaj);
        System.out.println("Hayalet Mesaj: " + expectedMesaj);
        ReusableMethods.bekle(5);

    }

    @Test
    public void TC_07() {
        adminPages = new AdminPages();
        //TC_07  Beni Hatırla' fonksiyonuyla kullanıcı bilgilerini  kaydetme testi
        //kullanıcı veya admin olarak giriş esnasında (beni hatırla )butonu tıklandıgında her giriş için otomatik olarak doldurmalı
        adminPages.signInButton.click();
        adminPages.eMailBox.sendKeys("user.tunahan@loyalfriendcare.com");
        adminPages.passwordBox.sendKeys("LFCare.0201");
        adminPages.rememberMeButton.click();
        adminPages.submitButton.click();
        Driver.getDriver().navigate().back();
        ReusableMethods.bekle(1);
    }


}