package tests;

import org.testng.annotations.Test;

public class US_029 {

    /*
    US_029 :
    Bir yönetici olarak,
    sol açılır menüdeki Departments ve alt menülerine erişebilmeli,
    mevcut departman listesini görüntüleyebilmeli ve
    bu departmanlar üzerinde görüntüleme, arama, düzenleme ve silme işlemleri yapabilmeliyim.

    TC_001: Admin panelindeki sol menüde Departments menüsü ve alt menülerinin (Departments, Create Departments) görüntülenmesi testi.
    TC_002: Admin panelindeki sol menüdeki Departments alt menüsünden departman listesinin görüntülenmesi testi.
    TC_003: Departments sayfasındaki Table Departments tablosunun görüntülenmesi testi.
    TC_004: Departments sayfasındaki arama kutusunun aktifliğinin doğrulanması.
    TC_005: Departments sayfasındaki arama kutusunun filtreleme yapabilme özelliğinin doğrulanması.
    TC_006: Mevcut departmanların düzenlenmesi testi.
    TC_007: Mevcut departmanların silinmesi testi.

     */

    @Test(priority = 1)
    public void TC_001_verifyDepartmentsMenuAndSubmenusVisibility() {

        // 1. Admin ana sayfaya gider.
        // 2. Geçerli e-posta ve şifre ile giriş yapar.
        // 3. Admin paneline gider.
        // 4. Departments menüsünün sol menüde görüntülendiğini doğrular.
        // 5. Departments menüsünden “Departments” alt menüsüne tıklar.
        // 6. Departments menüsünden “Create Departments” alt menüsüne tıklar.
        // 7. Admin profil simgesine tıklar.
        // 8. Logout butonuna tıklar.
        // 9.  Sign out butonuna tıklar.


    }

    @Test(priority = 2)
    public void TC_002_verifyDepartmentsListIsDisplayedFromSubmenu() {

        // 1. Admin ana sayfaya gider.
        // 2. Geçerli e-posta ve şifre ile giriş yapar.
        // 3. Admin paneline gider.
        // 4. Departments alt menüsüne tıklar
        // 5. “Table Departments” yazısının göründüğünü doğrular.
        // 6. Departman listesinin göründüğünü doğrular.
        // 7. Admin profil simgesine tıklar.
        // 8. Logout butonuna tıklar.
        // 9.  Sign out butonuna tıklar.

    }

    @Test(priority = 3)
    public void TC_003_verifyDepartmentsTableIsDisplayed() {

        // 1. Admin ana sayfaya gider.
        // 2. Geçerli e-posta ve şifre ile giriş yapar.
        // 3. Admin paneline gider.
        // 4. Departments alt menüsüne tıklar
        // 5. Açılan sayfada image butonunun göründüğünü doğrular.
        // 6. Açılan sayfada order butonunun göründüğünü doğrular.
        // 7. Açılan sayfada colors butonunun göründüğünü doğrular.
        // 8. Açılan sayfada edit butonunun göründüğünü doğrular.
        // 9. Açılan sayfada action butonunun göründüğünü doğrular.
        // 10. Açılan sayfada search kutusunun göründüğünü doğrular.
        // 11. Admin profil simgesine tıklar.
        // 12. Logout butonuna tıklar.
        // 13. Sign out butonuna tıklar.

    }

    @Test(priority = 4)
    public void TC_004_verifyDepartmentsSearchBoxIsActive() {

        // 1. Admin ana sayfaya gider.
        // 2. Geçerli e-posta ve şifre ile giriş yapar.
        // 3. Admin paneline gider.
        // 4. Departments alt menüsüne tıklar.
        // 5. Arama kutusuna metin girer.
        // 6. Admin profil simgesine tıklar.
        // 7. Logout butonuna tıklar.
        // 8. Sign out butonuna tıklar.
    }

    @Test(priority = 5)
    public void TC_005_verifyDepartmentsSearchBoxFilteringFunctionality() {

        // 1. Admin ana sayfaya gider.
        // 2. Geçerli e-posta ve şifre ile giriş yapar.
        // 3. Admin paneline gider.
        // 4. Departments alt menüsüne tıklar.
        // 5. Arama kutusuna filtrelenecek kelimeyi girer.
        // 6. Filtrelemenin yapıldığını doğrular.
        // 7. Admin profil simgesine tıklar.
        // 8. Logout butonuna tıklar.
        // 9. Sign out butonuna tıklar.

    }

    @Test(priority = 6)
    public void TC_006_verifyEditExistingDepartments() {

        // 1. Admin ana sayfaya gider.
        // 2. Geçerli e-posta ve şifre ile giriş yapar.
        // 3. Admin paneline gider.
        // 4. Departments alt menüsüne tıklar.
        // 5. Düzenlenecek departman satırındaki edit butonuna tıklar.
        // 6. Gerekli düzenlemeleri yapar.
        // 7. Save butonuna tıklar.
        // 8. Admin profil simgesine tıklar.
        // 9. Logout butonuna tıklar.
        // 10. Sign out butonuna tıklar.

    }

    @Test(priority = 7)
    public void TC_007_verifyDeleteExistingDepartments() {

        // 1. Admin ana sayfaya gider.
        // 2. Geçerli e-posta ve şifre ile giriş yapar.
        // 3. Admin paneline gider.
        // 4. Departments alt menüsüne tıklar.
        // 5. Silinecek departman satırındaki delete butonuna tıklar.
        // 6. Silme işleminin tamamlandığını doğrular.
        // 7. Admin profil simgesine tıklar.
        // 8. Logout butonuna tıklar.
        // 9. Sign out butonuna tıklar.

    }





}
