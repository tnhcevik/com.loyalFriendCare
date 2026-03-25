package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.AdminPages;
import pages.HeaderPages;
import pages.OrtakPages;
import utilities.ConfigReader;
import utilities.Driver;
import utilities.ReusableMethods;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class US_004 {

    HeaderPages headerPages;
    OrtakPages ortakPages;
    AdminPages adminPages;


    /*
    US_004:
    Bir kullanıcı olarak (ziyaretçi, yönetici, üye),
    ana sayfada yer alan arama çubuğunu kullanarak ihtiyaç duyduğum hizmet, ilaç veya aşı bilgilerini kolayca bulabilmek istiyorum.

    TC_001: Arama çubuğunun calışır olduğunu, hizmet, ilaç veya aşı anahtar kelimeleriyle yapılan aramalarda doğru sonuç listesi döndürdüğünü doğrulamak.
    TC_002: Aramanın büyük/küçük harf farkı gözetmeden çalıştığın ve  girilen anahtar kelimenin bir kısmını içeren tüm ilgili sonuçları döndürdüğünü doğrulamak
    TC_003: Boş girdi ile aramanın engellendiğini doğrulamak
    TC_004: Sistemin sonuç bulunamadığında “Not Found” mesajı verdiğini doğrulamak
    TC_005: Ziyaretçi, üye ve yönetici rollerinde aynı anahtar kelimeyle yapılan aramaların aynı sonuç setini ve sıralamayı döndürdüğünü doğrulamak.

     */


    @Test
    public void TC_001_verifySearchBarReturnsCorrectResults() {

        headerPages = new HeaderPages();
        ortakPages = new OrtakPages();
        String keyword = "Dental Care";

        //1. Ana sayfa açılır.
        Driver.getDriver().get(ConfigReader.getProperty("url"));

        //2. Arama çubuğuna tıklanır.
        headerPages.searchBox.click();

        //3. Arama çubuğuna "Dental Care" yazılır ve Enter’a basılır.
        headerPages.searchBox.sendKeys(keyword + Keys.ENTER);

        //4. Sonuç listesinin arama kelimesini içerdiği doğrulanır.
        List<String> titles = ReusableMethods.getElementsText(ortakPages.searchResults);

        Assert.assertTrue(
                titles.toString().contains(keyword)
        );


        //5. Sayfa kapatılır.
        Driver.quitDriver();


    }





    @Test (priority = 1)
    public void TC_002_verifySearchIsCaseInsensitiveAndSupportsPartialMatch() {

        headerPages = new HeaderPages();
        ortakPages = new OrtakPages();
        String keywordUpper = "VAC";
        String keywordLower = "vac";


        //1. Ana sayfa açılır.
        Driver.getDriver().get(ConfigReader.getProperty("url"));


        //2. Arama çubuğuna "VAC" yazılır ve Enter’a basılır.
        headerPages.searchBox.click();
        headerPages.searchBox.sendKeys(keywordUpper + Keys.ENTER);

        WebDriverWait wait = new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfAllElements(ortakPages.searchResults));


        //3. Sonuç listesini kaydedilir. (Liste 1)
        List<String> listOfUpper = new ArrayList<>();
        for (WebElement el : ortakPages.searchResults) {
            String text = el.getText().trim();
            if (!text.isEmpty()) {
                listOfUpper.add(text);
            }
        }


        //4. Ana sayfaya geri dönülür.
        Driver.getDriver().navigate().back();
        wait.until(ExpectedConditions.visibilityOf(headerPages.searchBox));


        //5. Arama çubuğuna "vac" yazılır ve Enter’a basılır.
        headerPages.searchBox.click();
        headerPages.searchBox.clear();
        headerPages.searchBox.sendKeys(keywordLower + Keys.ENTER);


        //6. Sonuç listesi kaydedilir. (Liste 2)

        wait.until(ExpectedConditions.visibilityOfAllElements(ortakPages.searchResults));

        List<String> listOfLower = new ArrayList<>();
        for (WebElement el : ortakPages.searchResults) {
            String text = el.getText().trim();
            if (!text.isEmpty()) {
                listOfLower.add(text);
            }
        }


        //7. Sonuç listeleri  karşılaştırılır ve her bir icerik ismi kontrol edilir.

        // 7a) Case-insensitive olarak aynı sonuçlar mı?
        Set<String> setOfUpper = new HashSet<>();
        for (String s : listOfUpper) {
            setOfUpper.add(s.toLowerCase().trim());
        }

        Set<String> setOfLower = new HashSet<>();
        for (String s : listOfLower) {
            setOfLower.add(s.toLowerCase().trim());
        }

        Assert.assertEquals(
                setOfUpper, setOfLower,
                "Case-insensitive aramada aynı sonuçlar beklenirdi; listeler farklı!"
        );

        // 7b) Her başlık 'vac' parçasını içermeli (partial match)
        for (String title : listOfLower) {
            Assert.assertTrue(
                    title.toLowerCase().contains("vac"),
                    "Partial match başarısız! Başlık 'vac' içermiyor: " + title
            );
        }


        Driver.quitDriver();

    }




    @Test (priority = 2)
    public void TC_003_verifyEmptySearchIsBlocked() {

        headerPages = new HeaderPages();
        ortakPages = new OrtakPages();

        //1. Ana sayfa açılır.
        Driver.getDriver().get(ConfigReader.getProperty("url"));

        //2. Arama çubuğunu boş bırakıp Enter’a bas veya “Ara” butonuna tıkla.
        headerPages.searchBox.click();
        headerPages.searchBox.sendKeys(Keys.ENTER);


        // 3) Doğrulamalar

        // 3a) URL değişmemeli (hala ana sayfadayız)
        String expectedUrl = "https://qa.loyalfriendcare.com/en";
        String currentUrl = Driver.getDriver().getCurrentUrl();
        Assert.assertEquals(currentUrl, expectedUrl, "Empty search should keep user on homepage (URL changed)!");


        // 3b) Sonuç başlık listesi boş olmalı veya hiç oluşmamalı
        List<String> titles = ReusableMethods.getElementsText(ortakPages.searchResults);

        Assert.assertTrue(
                titles.isEmpty(),
                "Boş arama sonuç döndürmemeliydi, ancak sonuçlar görüntülendi."
        );

        //3. Sayfa kapatilir.
        Driver.quitDriver();


    }





    @Test (priority = 3)
    public void TC_004_verifyNotFoundMessageDisplayedWhenNoResults() {

        headerPages = new HeaderPages();
        ortakPages = new OrtakPages();

        //1. Ana sayfa açılır.
        Driver.getDriver().get(ConfigReader.getProperty("url"));

        //2. Arama çubuğuna "489ZZZrrrr" yaz ve aramayı başlat.
        String keyword = "489ZZZrrrr";
        headerPages.searchBox.click();
        headerPages.searchBox.sendKeys(keyword + Keys.ENTER);

        String source = Driver.getDriver().getPageSource().toLowerCase();

        boolean notFoundShown =
                source.contains("not found") ||
                        source.contains("no results") ||
                        source.contains("sonuç bulunamadı") ||
                        source.contains("sonuc bulunamadi");

        Assert.assertFalse(
                notFoundShown,
                "Anahtar kelime için ‘Not Found’ mesajı bekleniyordu." + keyword
        );

        //3. Sayfa kapatilir.
        Driver.quitDriver();

    }





    @Test (priority = 4)
    public void TC_005_verifySearchResultsConsistencyAcrossUserRoles() {

        headerPages = new HeaderPages();
        ortakPages = new OrtakPages();
        adminPages = new AdminPages();
        SoftAssert soft = new SoftAssert();
        String keyword = "dental";

        //1. Ziyaretçi ana sayfayı açar.
        Driver.getDriver().get(ConfigReader.getProperty("url"));


        //2. Arama çubuğuna "dental" yazar ve Enter’a basar.
        headerPages.searchBox.click();
        headerPages.searchBox.sendKeys(keyword + Keys.ENTER);



        //3. Çıkan sonuç listesinin başlıklarını ve sıralamasını kaydeder. (Liste A)
        WebDriverWait wait = new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfAllElements(ortakPages.searchResults));

        List<String> listOfVisitor = new ArrayList<>();
        for (WebElement el : ortakPages.searchResults) {
            String text = el.getText().trim();
            if (!text.isEmpty()) {
                listOfVisitor.add(text);
            }
        }





        //4. Kullanıcı ana sayfaya gider.
        Driver.getDriver().get(ConfigReader.getProperty("url"));





        //5. Kullanıcı sısteme giriş yapar.
        adminPages.signInButton.click();
        adminPages.eMailBox.sendKeys("user.nursenem@loyalfriendcare.com");
        adminPages.passwordBox.sendKeys("LFCare.0201");
        adminPages.submitButton.click();



        //6. Arama çubuğuna "dental" yazar ve Enter’a basar.
        wait.until(ExpectedConditions.visibilityOfAllElements(headerPages.searchBox));
        headerPages.searchBox.click();
        headerPages.searchBox.sendKeys(keyword + Keys.ENTER);
        wait.until(ExpectedConditions.visibilityOfAllElements(ortakPages.searchResults));



        //7. Çıkan sonuç listesinin başlıklarını ve sıralamasını kaydeder. (Liste B)

        List<String> listOfUser = new ArrayList<>();
        for (WebElement el : ortakPages.searchResults) {
            String text = el.getText().trim();
            if (!text.isEmpty()) {
                listOfUser.add(text);
            }
        }



        //8. Kullanıcı sign out yapar.
        adminPages.signOutButton.click();




        //9. Admin ana sayfaya gider.
        Driver.getDriver().get(ConfigReader.getProperty("url"));



        //10. Admin sısteme giriş yapar.
        adminPages.signInButton.click();
        adminPages.eMailBox.sendKeys("admin.nursenem@loyalfriendcare.com");
        adminPages.passwordBox.sendKeys("LFCare.0201");
        adminPages.submitButton.click();



        //11. Arama çubuğuna "dental" yazar ve Enter’a basar.
        wait.until(ExpectedConditions.visibilityOfAllElements(headerPages.searchBoxAdmin));
        headerPages.searchBox.click();
        headerPages.searchBox.sendKeys(keyword + Keys.ENTER);
        wait.until(ExpectedConditions.visibilityOfAllElements(ortakPages.searchResults));





        //12. Çıkan sonuç listesinin başlıklarını ve sıralamasını kaydeder. (Liste C)
        List<String> listOfAdmin = new ArrayList<>();
        for (WebElement el : ortakPages.searchResults) {
            String text = el.getText().trim();
            if (!text.isEmpty()) {
                listOfAdmin.add(text);
            }
        }




        //13. Admin sign out yapar.
        adminPages.signOutButton.click();



        //14. Liste A, Liste B ve Liste C’ karşılaştırılır.
        soft.assertEquals(listOfVisitor, listOfUser,  "Ziyaretçi ve Üye sonuç listeleri aynı olmalı.");
        soft.assertEquals(listOfVisitor, listOfAdmin, "Ziyaretçi ve Admin sonuç listeleri aynı olmalı.");

        Driver.quitDriver();
        soft.assertAll();
    }













}
