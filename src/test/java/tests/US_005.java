package tests;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.OrtakPages;
import utilities.ConfigReader;
import utilities.Driver;
import java.util.List;
import static utilities.Driver.driver;
import static utilities.ReusableMethods.highLightToElement;


public class US_005 {

    OrtakPages ortakPages;

    @BeforeMethod
    public void setUp() {
        Driver.getDriver().get(ConfigReader.getProperty("url"));}

    @AfterMethod
    public void tearDown() {
        Driver.quitDriver();
    }










    @Test
     /*
    TC01= Ziyaretciler başlıkları Ana sayfa  body bölümünden  görebilirler.

           1-Anasayfa https://qa.loyalfriendcare.com/en  body bölümünü görüntüler
            2-Body bölümündeki başlıkları görüntüler
    */
    public void TC01() {
    ortakPages = new OrtakPages();


        Assert.assertTrue(ortakPages.departmansTitles.isDisplayed());
        Assert.assertTrue(ortakPages.populerDoctorsTitles.isDisplayed());
        Assert.assertTrue(ortakPages.petsAsiTitles.isDisplayed());
    }





    @Test
    /* TC02= Ziyaretçiler Ana Sayfa body bölümündeki Departmanlar başlığı altında
              hizmetleri görüntüleyebilir ve erişebilirler
           1-Ziyaretçi Web tarayıcıyı kullanarak ilgili  ' Url  ' gider
           2-Anasayfa body bölümündeki Departments başlıgını görüntüler
           3-Departmans altındaki tüm hizmetleri görüntüler ve erişir
           4-Appointment Booking sayfasını görüntüler  */
    public void TC02() throws InterruptedException {
        ortakPages = new OrtakPages();

        Assert.assertTrue(highLightToElement(ortakPages.departmansTitles).isDisplayed());

        List<WebElement> departmanlar = ortakPages.departmanList;
        Assert.assertTrue(departmanlar.size() > 0, "Hiç departman bulunamadı!");

        for (int i = 0; i < departmanlar.size(); i++) {
            departmanlar = ortakPages.departmanList;
            WebElement departman = departmanlar.get(i);
            String ad = departman.getText().trim();

            highLightToElement(departman);
            System.out.println("Departman: " + ad);
            Assert.assertTrue(departman.isDisplayed(), "Departman görünmüyor: " + ad);

            departman.click();
            Thread.sleep(1000);

            try {
                WebElement baslik = ortakPages.randevuPageTitle;
                highLightToElement(baslik);
            } catch (Exception e) {
                System.out.println("Element Bulunamadı.");
            }

            driver.navigate().back();
            Thread.sleep(1000);

            if (ad.equalsIgnoreCase("Boarding")) {
                break;
            }
        }


    }



    @Test
    /* TC03= ziyaretçiler Ana sayfa body bölümündeki Popüler Doktorlar başlığı altında
    hizmetleri görüntüleyebilir ve erişebilirler
           1-Ziyaretçi Web tarayıcıyı kullanarak ilgili  ' Url  ' gider
           2-Anasayfa body bölümündeki Popular Doctors başlıgını görüntüler
           3-Popular Doctors altındaki tüm hizmetleri görüntüler ve erişir */
    public void TC03() throws InterruptedException {
        ortakPages = new OrtakPages();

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

            doktor.click();
            Thread.sleep(1000);

            try {
                WebElement baslik = ortakPages.randevuPageTitle;
                highLightToElement(baslik);
            } catch (Exception e) {
                System.out.println("Element Bulunamadı.");
            }

            driver.navigate().back();
            Thread.sleep(1000);

            if (ad.equalsIgnoreCase("Dr. Sophia Kim")) {
                break;
            }
        }


    }



    @Test
    /*TC04= Ziyaretçiler Ana Sayfa body bölümündeki Evcil Hayvanlar İçin Aşılama başlığı
    altında hizmetlere erişebilir ve bunları görüntüleyebilir.
            1-Anasayfa body bölümündeki Vaccinations for Pets başlıgını görüntüler
           2-Vaccinations for Pets altındaki tüm hizmetleri görüntüler ve erişir
           3-Appointment Booking bolümünü görüntüler */
    public void TC04() throws InterruptedException {
        ortakPages = new OrtakPages();

        Assert.assertTrue(highLightToElement(ortakPages.petsAsiTitles).isDisplayed());

        List<WebElement> vaccinations = ortakPages.VaccinationsforPetsList;
        Assert.assertTrue(vaccinations.size() > 0, "Hiç hizmet bulunamadı!");

        for (int i = 0; i < vaccinations.size(); i++) {
            vaccinations = ortakPages.VaccinationsforPetsList;
            WebElement hizmet = vaccinations.get(i);
            String ad = hizmet.getText().trim();

            highLightToElement(hizmet);
            System.out.println("VaccinationsforPets: " + ad);
            Assert.assertTrue(hizmet.isDisplayed(), "Evcil hayvanlar görünmüyor: " + ad);

            hizmet.click();
            Thread.sleep(1000);

            try {
                WebElement baslik = ortakPages.randevuPageTitle;
                highLightToElement(baslik);
            } catch (Exception e) {
                System.out.println("Element Bulunamadı.");
            }

            driver.navigate().back();
            Thread.sleep(1000);

            if (ad.equalsIgnoreCase("Surgical Procedure: Spaying (Ovariohysterectomy)")) {
                break;
            }
        }


    }

}


