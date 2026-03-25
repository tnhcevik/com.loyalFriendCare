package tests;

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

public class US_026 {
    Actions actions = new Actions(Driver.getDriver());
    @BeforeMethod
    public void setup(){
        Driver.getDriver().get(ConfigReader.getProperty("url"));}
    @AfterMethod
    public void teardown(){Driver.quitDriver();}
    AdminPages adminPages;
    OrtakPages ortakPages;

    @Test
    public void TC_01(){
        adminPages =new AdminPages();
        ortakPages = new OrtakPages();
        //Bir yönetici olarak, yeni bir kullanıcı oluşturabilmeli.
        /*
        1-Kullanıcı home görüntüler.
        2- Sign in butonuna basar.
        3-User ıd ve password girişi yapar.
        4-Sign in butonuna basar.
        5-Adminı girişi gerçekleşir.
        6-Admin  isminin yazdığı butona tıklar.
        7-Yönetici sayfasına erişir.
        8-Gösterge (Dashboard) paneline arişir.
        9-Kullanıcılar butonuna tıklar.
        10-Kullanıcı ekle kutusunda gerekli ( isim,telno,şifre,vs)
        bilgileri girerek yeni kullanıcı oluşturmak için save butonuna basar.
         */

        adminPages.signInButton.click();
        adminPages.eMailBox.sendKeys("admin.tunahan@loyalfriendcare.com");
        adminPages.passwordBox.sendKeys("LFCare.0201");
        adminPages.submitButton.click();
        ortakPages.adminSıngınButton.click();
        actions.moveToElement(ortakPages.sliderBarMenu).perform();
        ortakPages.rolesbuton.click();
        ortakPages.Createrole.click();
        ortakPages.CreateName.sendKeys("halil");
        ortakPages.CreateDısplayName.sendKeys("doktor");
        ortakPages.SaveButton.click();
        ortakPages.Randevuhalil.click();
        ReusableMethods.bekle(6);
        ortakPages.Randevuolusumunusilmebutonu.click();
        // En son oluşturduğum ortakPages.Randevuhalil.click();methodu
        // Birden fazla girişde bu kullanıcı daha önce giriş yaptı uyarısı alındığı için
        // Her girişte oluşturulan randevuyu görüp 6 sanıye bekleyim ardından delete butonuna
        // tıklanıyor kı aynı name ve dısplay name ıle degısıklık yapılmadan her kodu çalıştırdıgımızda
        // Yeniden isim değisişliği yapmayalım.
        // her çalıştıran kişi kayıt oluşturup ardından otomatik oluşturduğu üyeyi silip sayfayı kapatacak.

    }




}
