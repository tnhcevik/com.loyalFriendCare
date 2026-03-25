package tests;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.AdminPages;
import pages.HeaderPages;
import utilities.ConfigReader;
import utilities.Driver;
import utilities.ReusableMethods;
import utilities.TestBaseRapor;


import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class US_002 extends TestBaseRapor {




    @Test
    public void TC_01() {//
        HeaderPages headerPages = new HeaderPages();//push


        // LOGO BUTONU İŞLEVSELLİK TESTİ
        extentTest = extentReports.createTest("Logo İşlevsellik Testi",
                "Kullanici AnaSayfa Header Bölümünde Bulunan Logoya bastığında Url Değişmemeli");

        // 1 Kullanıcı Ana sayfaya gider
        Driver.getDriver().get(ConfigReader.getProperty("url"));
        extentTest.info("Kullanıcı Anasayfayı açtı");

        // 2 Logo butonun görünür olduğunu doğrular
        Assert.assertTrue(headerPages.logoButton.isDisplayed(), "Logo butonu görüntülenemiyor");
        extentTest.pass("LogoButtonun görünürlüğü doğrulandı");

        // 3 Logo Butonunun tıklanabilir olduğunu kontrol eder
        Assert.assertTrue(headerPages.logoButton.isEnabled(), "Logo butonu tıklanabilir değil");
        extentTest.pass("LogoButtonun tıklanabilir olduğunu doğruladı");

        // 4 Logo butonuna tıkla ve URL’in değişmediğini kontrol et
        String expectedUrl = "https://qa.loyalfriendcare.com/en";
        headerPages.logoButton.click();
        String actualUrl = Driver.getDriver().getCurrentUrl();
        Assert.assertEquals(actualUrl, expectedUrl, "Beklenen Url anaSayfa url ile aynı değil");
        extentTest.pass("LogoButtona tıklandığında url değişmediği doğrulandı");

        // 5 Logo Metin yazısını kontrol eder (alt attribute)
        String expectedLogoText = "LoyalFriendCare";
        String logoAltText = headerPages.logoButton.getAttribute("alt");
        System.out.println(logoAltText);
        Assert.assertEquals(logoAltText, expectedLogoText, "Logo img alt metni beklenen ile uyuşmuyor!");
        extentTest.pass("Logo img alt metni test edildi");

        extentTest.info("Logo butonu işlevselliği başarılı bir şekilde test edildi.");


    }

    @Test
    public void TC_02(){

        AdminPages adminPages = new AdminPages();

        extentTest = extentReports.createTest("SignIn Buton Testi",
                "Sign In Butonu Login Sayfasına Yönlendirmeli");

        // 1 Kullanıcı Anasayfaya gider
        Driver.getDriver().get(ConfigReader.getProperty("url"));

        // 2 signInButton görünürlüğünü test eder
        Assert.assertTrue(adminPages.signInButton.isDisplayed(), "signInButton görünür değil");
        extentTest.pass("SignIn Buttonun görünürlüğü doğrulandı");

        // 3 SignIn Buttonunun tıklanabilirliğini test eder
        Assert.assertTrue(adminPages.signInButton.isEnabled(), "signInButton tıklanabilir değil");
        extentTest.info("SignIn button tıklanabilir olduğu test edildi");

        // 4 signInButton üzerindeki Text doğrulanır
        String expectedButtonText = "Sign In";
        String actualButtonText = adminPages.signInButton.getText();
        Assert.assertTrue(actualButtonText.equals(expectedButtonText),
                expectedButtonText + " üzerindeki Text " + actualButtonText + " ile aynı değil ");
        extentTest.pass("signInButton üzerindeki yazı doğrulandı.");

        // 5 signInButton "Login" sayfasına yönlendirdiğini test edin
        adminPages.signInButton.click();
        extentTest.info("Kullanıcı Login Sayfasına yönlendirildi");

        // Login Sayfasında URL doğrulaması
        String expectedUrlIcerik = "login";
        String actualUrlIcerik = Driver.getDriver().getCurrentUrl();
        Assert.assertTrue(actualUrlIcerik.contains(expectedUrlIcerik),
                "SignInButton tıklandığında " + expectedUrlIcerik + " sayfasına yönlenmiyor");
        extentTest.info("SignInButton " + expectedUrlIcerik + " sayfasına yönlendirdiği test edildi");

        extentTest.info("SignIn buttonu testleri başarı ile geçti");


    }

    @Test
    public void TC_03() {

        AdminPages adminPages = new AdminPages();

        extentTest = extentReports.createTest("SignUp Buton Testi",
                "SignUp butonu register sayfasına yönlendirmeli");

        // 1 Kullanıcı Anasayfaya gider
        Driver.getDriver().get(ConfigReader.getProperty("url"));

        // 2 Kullanıcı signUpButton görünürlüğünü test eder
        Assert.assertTrue(adminPages.signUpButton.isDisplayed(), "signUpButton görünür değil");
        extentTest.info("SignUp button görünürlüğü ve tıklanabilirliği test edildi");

        // 3 Kullanıcı signUpButton tıklanabilirliğini test eder
        Assert.assertTrue(adminPages.signUpButton.isEnabled(), "SignUp Buttonu tıklanabilir değil");
        extentTest.info("SignUp Buttonun tıklanabilirliği test edildi");

        // 4 signUpButton üzerindeki yazısının görünürlüğünü test edin
        String expectedButtonText = "Sign Up";
        String actualButtonText = adminPages.signUpButton.getText();
        Assert.assertTrue(actualButtonText.equals(expectedButtonText),
                expectedButtonText + " üzerindeki Text " + actualButtonText + " ile aynı değil ");
        extentTest.info("signUpButton üzerindeki yazının görünürlüğünü test edildi.");

        // 5 signUpButton "Register" sayfasına yönlendirdiğini test edin
        adminPages.signUpButton.click();
        extentTest.info("Kullanıcı register sayfasına yönlendirildi");

        // 6 Kullanıcı sayfa uzantısının "register" içerdiğini test eder
        String expectedUrlIcerik = "register";
        String actualUrlIcerik = Driver.getDriver().getCurrentUrl();
        Assert.assertTrue(actualUrlIcerik.contains(expectedUrlIcerik),
                "SignUpButton tıklandığında " + expectedUrlIcerik + " sayfasına yönlendirilmedi");
        extentTest.info("signUpButton " + expectedUrlIcerik + " sayfasına yönlendirdiği test edildi");

        extentTest.info("SignUp Buttonu testi başarı ile sonuçlandırıldı");


    }













    /* // < -- ===== BURADAN AŞAĞISINI SİLME ===== -- >

    @Test
    public void TC_04(){
        // Logo görünürlük Testi
        extentTest = extentReports.createTest("LOGO BUTONU görünürlük testi ",
                "Logo Butonu sayfada net bir şekilde görülebilmeli ");
        // Kullanıcı ana sayfya gider
        Driver.getDriver().get("https://qa.loyalfriendcare.com");
        extentTest.info("Kullanıcı AnaSayfayı başarı ile yükledi");
        // Kullanıcı logo butonunun ekran görüntüsünü alır
        Map<String, By> elementsToHighlight = new HashMap<>();
        elementsToHighlight.put("logoButton", By.xpath("//*[@class='logo_normal']"));
        //elementsToHighlight.put("signInButton", By.xpath("(//a[@class='btn_add'])[1]"));
        // elementsToHighlight.put("signUpButton", By.xpath("(//a[@class='btn_add'])[2]"));
        PageElementHighlighter.highlightAndCaptureElements(
                Driver.getDriver(),
                elementsToHighlight,
                "homepage_elements"
        );
        extentTest.info("Kullanıcı Logo Butonunun ekran görüntüsünü başarılı bir şekilde aldı");
        extentTest.info("LOGO GÖRÜNÜRLÜK TESTİ BAŞARI İLE GERÇEKLEŞTİRİLDİ - PASS") ;

    }


     */

    /*

    public void TC_05(){
        // Sign In görünürlük Testi
        extentTest = extentReports.createTest("Sign In BUTONU görünürlük testi ",
                "Sign In  Butonu sayfada net bir şekilde görülebilmeli ");
        // Kullanıcı ana sayfya gider
        Driver.getDriver().get("https://qa.loyalfriendcare.com");
        extentTest.info("Kullanıcı AnaSayfayı başarı ile yükledi");
        // Kullanıcı Sign In butonunun ekran görüntüsünü alır
        Map<String, By> elementsToHighlight = new HashMap<>();
        //elementsToHighlight.put("logoButton", By.xpath("//*[@class='logo_normal']"));
        elementsToHighlight.put("signInButton", By.xpath("(//a[@class='btn_add'])[1]"));
        // elementsToHighlight.put("signUpButton", By.xpath("(//a[@class='btn_add'])[2]"));
        PageElementHighlighter.highlightAndCaptureElements(
                Driver.getDriver(),
                elementsToHighlight,
                "homepage_elements"
        );
        extentTest.info("Kullanıcı Sign In  Butonunun ekran görüntüsünü başarılı bir şekilde aldı");
        extentTest.info("Sign In Butonu  GÖRÜNÜRLÜK TESTİ BAŞARI İLE GERÇEKLEŞTİRİLDİ - PASS") ;

    }
    public void TC_06(){
        // Sign Up görünürlük Testi
        extentTest = extentReports.createTest("Sign Up  BUTONU görünürlük testi ",
                "Sign Up  Butonu sayfada net bir şekilde görülebilmeli ");
        // Kullanıcı ana sayfya gider
        Driver.getDriver().get("https://qa.loyalfriendcare.com");
        extentTest.info("Kullanıcı AnaSayfayı başarı ile yükledi");

        // Kullanıcı Sign Up butonunun ekran görüntüsünü alır
        Map<String, By> elementsToHighlight = new HashMap<>();
        //elementsToHighlight.put("logoButton", By.xpath("//*[@class='logo_normal']"));
        elementsToHighlight.put("signInButton", By.xpath("(//a[@class='btn_add'])[1]"));
        // elementsToHighlight.put("signUpButton", By.xpath("(//a[@class='btn_add'])[2]"));
        PageElementHighlighter.highlightAndCaptureElements(
                Driver.getDriver(),
                elementsToHighlight,
                "homepage_elements"
        );
        extentTest.info("Kullanıcı Sig Up  Butonunun ekran görüntüsünü başarılı bir şekilde aldı");
        extentTest.info("Sign Up Butonu  GÖRÜNÜRLÜK TESTİ BAŞARI İLE GERÇEKLEŞTİRİLDİ - PASS") ;

    }


     */  //<--====================-->

    /*
     @Test
    public void TC_07(){
        // MultiFunctionalScreenShotsMethod Kullanım Orneği
        // Tam olarak POM modele uygun.
        // Bu method Sayfada var olan elementler için
        // istediğin elementleri(çoğul seçim) kırmızı çerçeveye alır ve Not Yazar
        // istedeğin elementleri (çoğul seçim) yeşil çerçeveye alır ve Not yazar
        // en sonunda bulunduğun sayfanın Url ini KareKod Olarak verir.
        AdminPages adminPages = new AdminPages();
        HeaderPages headerPages = new HeaderPages();

        extentTest = extentReports.createTest("İstenilen Butonların  görünürlük testi ",
                "İstenen   Butonlar  sayfada net bir şekilde görülebilmeli ");


       // Kullanıcı AnaSayfaya gider
        Driver.getDriver().get(ConfigReader.getProperty("url"));
        extentTest.info("Anasayfa başarılı bir şekilde yüklendi ");

        // Kullanıcı birden Çok elementin ekran görüntüsünü alır
        // bulundukları sayfanın Url ini sayfada yazdırır.
        MultiScreenShootsMethods.capturePageWithAnnotations(
                Driver.getDriver(),
                ConfigReader.getProperty("url"),
                new Object[][]{
                        {headerPages.logoButton, "LogoButton"} ,
                        {adminPages.signInButton, "SignIn Button"}
                },
                new Object[][]{
                        {adminPages.signUpButton,"SignUpButton"} ,
                        {headerPages.aboutUsButton,"aboutUsButton"} // bu satır sadece örnek olması için konuldu
                }
        );

        extentTest.info("BAŞARI: Kullanıcı istedeiği butonların görüntüsünü başarılı bir şekilde aldı") ;

    }


     */












  // < -- ==== SİLME SİLME SİLME SİLME ===== -->
   /*   KALDIRMA BAĞI  169- 197

    @Test
    public void TC_04() { // LogoButonu Görünürlük testi
        PageElementHighlighter pageElementHighlighter = new PageElementHighlighter();

        WebDriver driver = Driver.getDriver();
        HeaderPages headerPages = new HeaderPages() ;

        Driver.getDriver().get(ConfigReader.getProperty("url"));

        Map<String, By> elementsToHighlight = new HashMap<>();
        elementsToHighlight.put("logo", By.xpath("//*[@class='logo_normal']"));
        elementsToHighlight.put("home", By.xpath("(//a[@href='https://qa.loyalfriendcare.com'])[5]"));
        elementsToHighlight.put("signIn", By.xpath("(//a[@class='btn_add'])[1]"));

        PageElementHighlighter.highlightAndCaptureElements(
                Driver.getDriver(),
                elementsToHighlight,
                "homepage_buttons"
        );
        elementsToHighlight.put("logoButton", By.xpath("//*[@class='logo_normal']"));
        elementsToHighlight.put("homeButton", By.xpath("(//a[@href='https://qa.loyalfriendcare.com'])[5]"));

    }

    }

    */


    // < -- ===== SİLME   SİLME SİLME SİLME ===== -- >



 /*  KALDIRMA BAĞI 204


    public class PageElementHighlighter {
        // Proje kökünde loyalfriendcare klasörü
        private static final String SCREENSHOT_DIR = System.getProperty("user.dir") + File.separator + "loyalfriendcare" + File.separator; // satır 206

        /**
         * Elementleri highlight edip ekran görüntüsünü loyalfriendcare klasörüne kaydeder.
         * @param driver WebDriver örneği
         * @param elementsToHighlight Map<String, By> şeklinde: anahtar=isim, değer=locator
         * @param screenshotName Kaydedilecek dosya adı (uzantı eklemeyin)
         */

        /*  KALDIRMA BAĞI 218 267

        public static void highlightAndCaptureElements(WebDriver driver, Map<String, By> elementsToHighlight, String screenshotName) {
            try {
                // Sayfa tamamen yüklensin
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                wait.until(new ExpectedCondition<Boolean>() {
                    public Boolean apply(WebDriver webDriver) {
                        return ((JavascriptExecutor) webDriver)
                                .executeScript("return document.readyState").equals("complete");
                    }
                });

                JavascriptExecutor js = (JavascriptExecutor) driver;
                Map<WebElement, String> highlightedElements = new HashMap<>();

                for (Map.Entry<String, By> entry : elementsToHighlight.entrySet()) {
                    String elementName = entry.getKey();
                    By locator = entry.getValue();

                    try {
                        WebElement element = driver.findElement(locator);
                        if (element.isDisplayed()) {
                            String originalStyle = element.getAttribute("style");
                            js.executeScript("arguments[0].setAttribute('data-original-style', arguments[1]);", element, originalStyle);

                            // Basit kırmızı çerçeve
                            js.executeScript("arguments[0].style.border='3px solid red';", element);
                            highlightedElements.put(element, elementName);
                        }
                    } catch (Exception e) {
                        System.out.println("Element bulunamadı: " + elementName + " - " + e.getMessage());
                    }
                }

                Thread.sleep(1000); // render için bekleme
                takeScreenshot(driver, screenshotName, highlightedElements);

                // Temizleme
                for (WebElement element : highlightedElements.keySet()) {
                    js.executeScript("arguments[0].style = arguments[0].getAttribute('data-original-style') || '';", element);
                    js.executeScript("arguments[0].removeAttribute('data-original-style');", element);
                }

            } catch (Exception e) {
                System.out.println("Hata: " + e.getMessage());
            }
        }  //////-

         */
        // Ekran görüntüsünü loyalfriendcare klasörüne kaydeder

    /* KALDIRMA BAĞI 270 304


        private static void takeScreenshot(WebDriver driver, String fileName, Map<WebElement, String> elements) {
            try {
                driver.manage().window().maximize();
                File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                BufferedImage image = ImageIO.read(screenshot);

                Graphics2D g2d = image.createGraphics();
                g2d.setColor(Color.RED);
                g2d.setStroke(new BasicStroke(3));

                for (WebElement element : elements.keySet()) {
                    Point location = element.getLocation();
                    Dimension size = element.getSize();
                    g2d.drawRect(location.getX(), location.getY(), size.getWidth(), size.getHeight());
                }

                g2d.dispose();

                File outputDir = new File(System.getProperty("user.dir") + File.separator + "loyalfriendcare");
                if (!outputDir.exists()) outputDir.mkdirs();

                File outputFile = new File(outputDir, fileName + "_highlighted.png");
                ImageIO.write(image, "png", outputFile);

                System.out.println("Screenshot kaydedildi: " + outputFile.getAbsolutePath());

            } catch (Exception e) {
                System.out.println("Screenshot alınamadı: " + e.getMessage());
            }
        }

     */


    }



