package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.FooterPages;
import pages.OrtakPages;
import utilities.ConfigReader;
import utilities.Driver;

public class US_006 {
    @Test
    public void TC_001_verifyFooterTextsVisibleAndReadable() {
        //1. Kullanıcı ana sayfaya gider
        //2. Sayfanın en altına scroll yapar
        //3. Footer içindeki tüm text elementlerini bulur
        //4. Her bir text için isDisplayed() kontrolü yapar
        //5. Textlerin bozuk/kırık görünmediğini doğrular
    }
    @Test
    public void TC_002_verifyFooterLinksAreClickable() {
        //1. Kullanıcı ana sayfaya gider
        //2. Footer bölümünü görüntüler
        //3. Footer’daki her bir link elementini bulur
        //4. Her link için isEnabled() ve isDisplayed() kontrollerini yapar
        //5. Linklerin click action ile çalıştığını doğrular
    }
    @Test
    public void TC_003_verifyFooterButtonsNavigateToCorrectPages() {
        //1. Kullanıcı ana sayfaya gider
        //2. Footer bölümünü görüntüler
        //3. Belirli butona (örn: “Contact Us”) tıklar
        //4. Açılan sayfanın URL’sinin beklenen URL olduğunu doğrular
        //5. Geri ana sayfaya döner ve diğer butonlar için aynı kontrolü yapar
    }
    @Test
    public void TC_004_verifyFooterSocialMediaIconsAreWorking() {
        //1. Kullanıcı ana sayfaya gider
        //2. Footer bölümünü görüntüler
        //3. Sosyal medya ikonlarını (Facebook, Twitter, LinkedIn vb.) bulur
        //4. Her ikonun isDisplayed() olduğunu doğrular
        //5. İkona tıklandığında yeni sekmede ilgili sosyal medya sayfasının açıldığını doğrular
    }

}
