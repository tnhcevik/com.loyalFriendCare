package tests;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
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

import javax.swing.*;

public class US_017 {

    @BeforeMethod
    public void setup() {
        Driver.getDriver().get(ConfigReader.getProperty("url"));
    }
    @AfterMethod
    public void tearDown() {Driver.quitDriver();}
    AdminPages adminPages;
    HeaderPages headerPages;
    OrtakPages ortakPages;

    @Test(priority = 1)
    public void TC_01(){
        //TC_01  Bir kayıtlı kullanıcı olarak, Home Page sayfasından Aşılar sayfasına erişebilmeli
        // Aşılar sayfasındaki aşı bilgilerini inceleyebilmeli
        /*
        1-Kullanıcı home sayfa görüntüler.
         2-Kullanıcı header bölümündeki Aşılar butonuna basar
         3- Doğru url' e gider ve inceler
         */
        adminPages = new AdminPages();
        headerPages = new HeaderPages();

        adminPages.signInButton.click();
        adminPages.eMailBox.sendKeys("user.tunahan@loyalfriendcare.com");
        adminPages.passwordBox.sendKeys("LFCare.0201");
        adminPages.submitButton.click();
        headerPages.vaccinationsButton.click();
        String expecteddogruurl = "https://qa.loyalfriendcare.com/en/Pets";
        String actualdogruurl = Driver.getDriver().getCurrentUrl();
        Assert.assertEquals(actualdogruurl,(expecteddogruurl));
    }
    @Test(priority = 2)
    public void TC_02(){
        Actions actions = new Actions(Driver.getDriver());

      //TC_02  seçtiğim aşının sayfasına erişerek  o aşı için randevu talebi oluşturabilmeliyim
        /*
        1-kuduz aşısı butonuna basar
        2-Kullanıcı randevu alma kutusundan gerekli bilgileri ve tarihi seçer
        3-Doktor seçimi yapar
        4-Mesaj oluştur kutusuna istenilen mesajı yazar
        5-randevu alma butonuna basar
        6--Kullanıcı randevu oluştuğuna dair bilgi mesajı alır (Congratulations on your well-deserved success)
        7- randevu kaydı oluşturulur.
         */
        adminPages = new AdminPages();
        headerPages = new HeaderPages();
        ortakPages = new OrtakPages();

        adminPages.signInButton.click();
        adminPages.eMailBox.sendKeys("user.tunahan@loyalfriendcare.com");
        adminPages.passwordBox.sendKeys("LFCare.0201");
        adminPages.submitButton.click();
        headerPages.vaccinationsButton.click();
        ortakPages.kuduzasisielementi.click();
        ortakPages.tarihkutusu.click();
        actions.sendKeys("26")
                .sendKeys("11")
                .sendKeys("2025")
                .sendKeys(Keys.TAB)
                .sendKeys(Keys.TAB)
                .sendKeys("5555555555").perform();
        ortakPages.wellnessDropdownMenu.click();
        ReusableMethods.bekle(2);
        ReusableMethods.clickElementByText(ortakPages.vaccinations,"Vaccinations");
        ReusableMethods.bekle(2);
        ortakPages.doctordropdownmenu.click();
        ReusableMethods.bekle(2);
        ReusableMethods.clickElementByText(ortakPages.doctorsName,"Dr. Alejandro Martinez");
        ReusableMethods.bekle(2);
        actions.sendKeys(Keys.TAB)
                .sendKeys(Keys.TAB)
                .sendKeys("köpeğim klinik ortamda biraz gergin oluyor")
                .sendKeys(Keys.TAB)
                .sendKeys(Keys.ENTER)
                .perform();
        ReusableMethods.bekle(2);
        String expektedrandevuolusturuldumesaji = "Congratulations on your well-deserved success.";
        String actualrandevuolusturuldumesaji = adminPages.allertMessage.getText();
        Assert.assertEquals(expektedrandevuolusturuldumesaji,actualrandevuolusturuldumesaji);
        System.out.println("Kayıt Mesajı: " + actualrandevuolusturuldumesaji);













    }


}
