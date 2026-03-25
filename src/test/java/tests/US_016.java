package tests;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.AdminPages;
import pages.DoctorsPages;
import pages.OrtakPages;
import utilities.ConfigReader;
import utilities.Driver;
import utilities.ReusableMethods;


//TC03 Randevu talebi formunun doldurulabilir olduğunu ve
// talep gönderildikten sonra kullanıcıya başarı mesajı gösterildiğini test etmek
/*
1. Kayıtlı kullanıcı hesabıyla ana sayfayı açar.
2. Doctors sayfasına yönlendiren link veya butonu görür ve tıklar.
3. Randevu alanında bir tarih ve saat seçer.
4. (Opsiyonel) Not alanını doldurur.
5. Randevu al butonuna tıklar.
6. Kullanıcı başarı mesajını görür.
*/

//TC04 Randevu talebi formunu alanları boş bırakıldıktan sonra göndere basıldığında hata verdiğini test etmek
/*
1. Kayıtlı kullanıcı hesabıyla ana sayfayı açar.
2. Doctors sayfasına yönlendiren link veya butonu görür ve tıklar.
3. Randevu alanında randevu gününü boş geçerek Randevu al butonuna tıklar.
4. Kullanıcı hata mesajı görür.
*/

//TC05 Randevu talebi formunu alanları boş bırakıldıktan sonra göndere basıldığında hata verdiğini test etmek
/*
1. Kayıtlı kullanıcı hesabıyla ana sayfayı açar.
2. Doctors sayfasına yönlendiren link veya butonu görür ve tıklar.
3. Randevu alanında randevu günü için geçmiş bir tarih seçerek Randevu al butonuna tıklar.
4. Kullanıcı hata mesajı görür.
*/

public class US_016 {

    //USER STORY - Bir kayıtlı kullanıcı olarak, Home Page sayfasından Doctors sayfasına erişebilmeli,
    //Doctors sayfasındaki doktor bilgilerini inceleyebilmeli ve
    // seçtiğim doktorun sayfasına erişerek o doktora randevu talebi oluşturabilmeliyim

    AdminPages adminPages = new AdminPages();
    OrtakPages ortakPages = new OrtakPages();
    DoctorsPages doctorPages = new DoctorsPages();

    @BeforeMethod
    public void setup() {
        Driver.getDriver().get(ConfigReader.getProperty("url"));
    }

    @AfterMethod
    public void teardown() {
        Driver.quitDriver();
    }

    @Test(priority = -1, description = "TC01-Doctors bağlantısına tıklandığında doğru sayfaya yönlendirme yapılmasını test etmek")
    public void doktorAnasayfaErisimi() {

        //1. Ziyaretçi tarayıcı üzerinden ana sayfayı açar. BeforeMethod annotation' da girildi.
        //2. Doctors sayfasına yönlendiren link veya butonu görür ve tıklar.
        ortakPages.doctorsMenu.click();
        ReusableMethods.bekle(1);
        //3. Açılan sayfada doktor listesi geldiğini
        Assert.assertTrue(doctorPages.doktorElementListesi.size() > 0);
        //3. URL
        Assert.assertTrue(Driver.getDriver().getCurrentUrl().toLowerCase().contains("doctor"));
        //3. başlık metnini görüntüler
        Assert.assertEquals(doctorPages.doktorBasligi.getText(), "Doctors");
    }


    @Test(priority = 0, description = "TC02-Doctors sayfasında doktorlara ait bilgilerin listelenmesini ve ilgili doktor butonuna tıklanarak detay sayfasına yönlendirme yapıldığını test etmek.")
    public void doktorSayfasiErisimKayitliKullanici() {

        //1. Ziyaretçi tarayıcı üzerinden ana sayfayı açar. BeforeMethod annotation' da girildi.
        //2. Kayıtlı kullanıcı hesabıyla giriş yapar.
        adminPages.signInButton
                .click();
        adminPages.eMailBox
                .sendKeys(ConfigReader.getProperty("kullanicinesimi"));
        adminPages.passwordBox
                .sendKeys(ConfigReader.getProperty("sifrenesimi"));
        adminPages.submitButton
                .click();

        //3. Doctors sayfasına yönlendiren link veya butonu görür ve tıklar.
        ortakPages.doctorsMenu
                .click();
        // Açılan sayfada doktor listesi geldiğini ve içeriklerinin doğru geldiğini görür.
        Assert.assertTrue(doctorPages.doktorElementListesi.size() > 0);
        // URL
        Assert.assertTrue(Driver.getDriver().getCurrentUrl().toLowerCase().contains("doctor"));
        // başlık metnini görüntüler
        Assert.assertEquals(doctorPages.doktorBasligi.getText(), "Doctors");
        ReusableMethods.bekle(1);
        //4. İlk doktor öğelerine tıklar, sayfaların açıldığını görür, doktor öğelerinin URL
        doctorPages.doktorElementListesi
                .get(3)
                .click();

        //!!!!!!!!!!!!!!! IYILESTIRME GEREKIYOR
    }

}