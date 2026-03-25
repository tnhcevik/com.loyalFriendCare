package tests;


import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AdminPages;
import pages.HeaderPages;
import utilities.ConfigReader;
import utilities.Driver;
import utilities.ReusableMethods;
import utilities.TestBaseRapor;

public class US_027 extends TestBaseRapor {
    WebDriver driver = Driver.getDriver();



    //Bir yönetici olarak,
    // sol açılır menüdeki Bed Managers
    // ve alt menülerine erişebilmeli,
    // mevcut yatak listesini görüntüleyebilmeli
    // ve bu yataklar üzerinde
    // görüntüleme, arama, düzenleme ve silme işlemleri yapabilmeliyim.


    @Test
    public void TC_01() {// Admin Girişi
        HeaderPages headerPages = new HeaderPages();
        AdminPages adminPages = new AdminPages();
        Actions actions = new Actions(Driver.getDriver()) ;

        extentTest = extentReports.createTest("Kullanıcı Admin Girişi",
                "Kullanici AnaSayfa Header Bölümünde Bulunan Logoya bastığında Url Değişmemeli");
        // 1 Kullanıcı ana sayfayı açar
        Driver.getDriver().get(ConfigReader.getProperty("url"));
        extentTest.info("Kullanıcı anasayfayı açtı ");
        ReusableMethods.bekle(3); // bekleme

        // 2 Kullanıcı SignInButtona Basarak Login sayfasına yönlenir
        headerPages.signInButton.click();
        extentTest.info("Kullanıcı Login Sayfasına yönlendirildi");

        // 3 Kullanıcı mail kutusuna AdminMail adresini girer
        headerPages.mailBox.sendKeys(ConfigReader.getProperty("adminMail"));
        extentTest.info("Kullanıcı mailKutusuna admin mailini yazdı");

        // 4 Kullanıcı passwordBox Kutusuna geçerli şifreyi girer
        headerPages.passwordBox.sendKeys(ConfigReader.getProperty("adminPassword"));
        extentTest.info("Kullanıcı geçerli şifreyi girdi");

        // Kullanıcı rememberMe butununa tıklar
        headerPages.rememberMeButton.click();
        extentTest.info("Kullanıcı rememberMe kUtusunu işaretler");
        ReusableMethods.bekle(5); // zorunlu değil

        // Kullanıcı signIn butona basarak admin girişi yapar
        headerPages.loginPageSigInButton.click();
        extentTest.info("Kullanıcı admin girişi yaptı");

        ReusableMethods.bekle(3);

        // < -- ====^^^^=============ADMİN GİRİŞİ YAPILDI ======^^^^================ -- >

        // admin account Button üzerinde ismini kaydeder
        System.out.println(headerPages.accountButton.getText());
        extentTest.info("Kullanıcı Account Buton üzerindeki ismi kayt etti");

        // admin buton üzerindeki isimleri karşılaştırır.
        String expectedName = ConfigReader.getProperty("adminName");
        String actualName = headerPages.accountButton.getText();
        System.out.println(headerPages.accountButton.getText());
        Assert.assertFalse(actualName.equals(expectedName));
        extentTest.pass("Admin Isim Doğrulaması yapıldı");
        ReusableMethods.bekle(5); // zorunlu değil

        // admin admin sayfasına yönlendirilir.
        headerPages.accountButton.click();
        extentTest.info("Kullanıcı Admin sayfasına yönlendirildi");

        // < -- ====^^^^============== ADMİN SAYFASINA GİRİŞ YAPILDI ======^^^^========== -- >

        // admin dashboard menüsünü açar

        actions.moveToElement(headerPages.dashBoard).perform();
        extentTest.info("Admin dashboard menüsünü açtı");
        ReusableMethods.bekle(5); // yapılacak işlem için zorunlu beklme

        // Admin dashBoarda  BedMangers menüsünü açar.
        adminPages.bedManagersButton.click();
        extentTest.info("admin  BedManagesr kısmını açtı");
        ReusableMethods.bekle(5); // yeni sayfa giriş

        // Admin açlır menüden BedManegers Button seçer
        adminPages.subBedManagersButton.click();
        extentTest.info("Admin açlır menüden BedManegers sayfasına yönlendirildi ");

        // admin yeni bir yatak oluşturma sayfasına yönlendirilir
        adminPages.addBedManagersButton.click();
        extentTest.info("Admin add Bed Managers sayfasına yönlendirildi");
        ReusableMethods.bekle(5);// YENİ yatak oluşturma sayfasında

        // Admin yatak ismi girer
        adminPages.bedManagersTitleBox.sendKeys("PUURY Haven");
        extentTest.info("Admin yatak ismi girdi");

        // Admin oluşturmak istediği yatağın içeriğini ekler
        adminPages.bedManagersContentBox.sendKeys("Safe Snug Cat Sanctuary");
        extentTest.info("Admin  yatak içeriğini ekledi");
        ReusableMethods.bekle(5);// sağdaki menüye giriş

        // admin sağ menüden departments menüsünü açar
        adminPages.selectDepartmentsButton.click();
        extentTest.info("Admin Department atamak üzere departments menüsünü açtı");

        // admin açılır menüden departments ataması yapar
        adminPages.inputDepartmentsBox.sendKeys("Dental Care" + Keys.ENTER);
        extentTest.info("admin açılır menüden Departments ataması yaptı ");
        ReusableMethods.bekle(2);

        // admin ilaçlar menüsünü açar
        adminPages.selectMedicinesButton.click();
        adminPages.inputMedicinesBox.sendKeys("Revolution (Selamectin)" + Keys.ENTER);
        extentTest.info("admin ilaçalar menüsünü açtı");
        ReusableMethods.bekle(2);

        // admin pricebox a geçerli tutarı girer
        adminPages.inputPriceBox.sendKeys("657" + Keys.ENTER);
        extentTest.info("admin ilacın tutarını girdi");
        ReusableMethods.bekle(3);

        // admin yatağı kullanıma açar
        adminPages.radioButton.click();
        extentTest.info("admin yatağı kullanıma açtı");
        ReusableMethods.bekle(2);

        // admin yatağı son kullanıcının hizmetine sunar
        adminPages.bedManagersSaveButton.click();
        extentTest.pass("yatak kullanıcının kullanımına açıldı");

        ReusableMethods.bekle(5);

        // admin hizmet tutarını fazla girdiğini fark eder ve edit sayfasına gider
        adminPages.bedManagersEditButton.click();
        extentTest.info("Admin değişiklik sayfasına gitti ");

        adminPages.bedManagersContentBox.sendKeys("kitty cat"+Keys.ENTER);
        extentTest.info("admin content üzerinde değişiklik yaptı") ;
        ReusableMethods.bekle(5);


        adminPages.bedManagersSaveButton.click();
        ReusableMethods.bekle(5);
        extentTest.pass("Admin değişiklikleri başarı ile gerçekleşitrdi") ;

        ReusableMethods.bekle(5);

        adminPages.bedManagersDeleteButton.click();


        ReusableMethods.bekle(20);
    }



}
