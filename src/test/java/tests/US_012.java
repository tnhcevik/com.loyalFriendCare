package tests;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.AdminPages;
import pages.OrtakPages;
import utilities.ConfigReader;
import utilities.Driver;
import utilities.ReusableMethods;

import java.util.List;


import static utilities.ReusableMethods.highLightToElement;

public class US_012 {



    @BeforeMethod
    public void setUp() {
        Driver.getDriver().get(ConfigReader.getProperty("url"));
    }

    @AfterMethod
    public void tearDown() {
        Driver.quitDriver();
    }

    @Test
    /*
   TC  = 01  Bir kayıtlı kullanıcı olarak, body bölümünde bulunan doktorların sayfalarına erişebilmeli
   1-Ana sayfa https://qa.loyalfriendcare.com/en body bölümündeki sing in butonu görünür ve erişir
   2-Login sayafasında user ıd  ve pasword kutusu ve sing in  görünür olmalı
   3-"GEÇERLİ" user ID ve pw gİrilip sign ip tıklanmalı
   4-Yanlış kullanıcı ıd veya şifre girilirse uyarı görüntülenmeli "HATA MESAJI"
   5-Login olduktan sonra Anasayfa sorunsuz görüntülenmeli
   6-Body bölümünde bulunan Doktorlar  ve alt hizmetleri görünteler ve erişir
     */
    public void TC01() {
        AdminPages adminPages = new AdminPages();
        OrtakPages ortakPages = new OrtakPages();

        ReusableMethods.highLightToElement(adminPages.signInButton).click();
        ReusableMethods.highLightToElement(adminPages.eMailBox).sendKeys("user.onur@loyalfriendcare.com");
        ReusableMethods.bekle(1);
        ReusableMethods.highLightToElement(adminPages.passwordBox).sendKeys("LFCare.0201");
        ReusableMethods.bekle(1);
        ReusableMethods.highLightToElement(adminPages.submitButton).click();
        ReusableMethods.bekle(1);
        try {
            WebElement errorMessage = ortakPages.loginErrorMessage;
            if (errorMessage.isDisplayed()) {
                System.out.println("Hata mesajı görünüyor: " + errorMessage.getText());
            }
        } catch (Exception e) {
        }
        Assert.assertTrue(ortakPages.Logo.isDisplayed());
        Assert.assertTrue(highLightToElement(ortakPages.populerDoctorsTitles).isDisplayed());
        List<WebElement> populerDoctors = ortakPages.populerDoctorsList;
        Assert.assertTrue(populerDoctors.size() > 0, "Hiç doktor bulunamadı!");
        for (int i = 0; i < populerDoctors.size(); i++) {
            populerDoctors = ortakPages.populerDoctorsList;
            WebElement doktor = populerDoctors.get(i);
            String ad = doktor.getText().trim();
            highLightToElement(doktor);
            System.out.println("DoctorsName: " + ad);
            Assert.assertTrue(doktor.isDisplayed(), "Popüler Doktorlar görünmüyor: " + ad);
            if (ad.equalsIgnoreCase("Dr. Sophia Kim")) {
                break;
            }
        }
    }


    @Test
     /*
     TC 02=Body bölümünde Seçtiğim doktordan randevu talebi oluşturabilmeliyim.
    1-Seçilen Doktor sayfası görüntülenmeli
    2-Seçilen Doktor sayfasında ""Appointment Booking ""  bölümünü görüntüler"
    3-""Appointment Booking"" bölümündeki Tarih,telefon,bölüm,Dr ismi,gerekli mesaj ve Appointment Booking  butonunu görüntüler
    4-Doğru ve gerekli bilgiler girilir.Randevu talebi oluşturulur. ""Appointment Booking"" butonuna basılır
    5-Yanlış veya eksik bilgi girildiğinde hata mesajı görüntülenmeli   *
    6-Randevu talebi başarılı olduğunda "Congratulations on your well-deserved success." mesajı görülmelidir
    */
    public void TC02() {

        AdminPages adminPages = new AdminPages();
        OrtakPages ortakPages = new OrtakPages();

        ReusableMethods.highLightToElement(adminPages.signInButton).click();
        ReusableMethods.highLightToElement(adminPages.eMailBox).sendKeys("user.onur@loyalfriendcare.com");
        ReusableMethods.bekle(1);
        ReusableMethods.highLightToElement(adminPages.passwordBox).sendKeys("LFCare.0201");
        ReusableMethods.bekle(1);
        ReusableMethods.highLightToElement(adminPages.submitButton).click();
        ReusableMethods.bekle(1);

        ortakPages.drSophia.click();

        ReusableMethods.bekle(2);


    }

    @Test
    /*
  TC 03 =   Tıklanan doktor sayfasında geçmiş tarihli randevu oluşturmanın mümkün olmaması
  1- Kullanıcı ""https://qa.loyalfriendcare.com/tr"" URL sayfasına gider."
  2- Ana sayfadaki "Giriş Yap" butonuna tıklar.
  3- Geçerli bir E-posta ve Şifre girer.
  4- "Giriş Yap" butonuna tıklar.
  5- Ana sayfadaki gövde bölümündeki doktorlar menüsünden ilk doktora tıklar.
  6- Tıklanan doktor sayfasında, "Randevu Al" bölümündeki tarih bölümüne geçmiş bir tarih girer ve verilen diğer bilgileri girer.
  7- "Randevu Al" butonuna tıklar.
  8- Randevunun oluşturulamadığını onaylar

     */

    public void TC03(){


    }


}






