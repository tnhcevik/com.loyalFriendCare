package tests;

import org.testng.annotations.Test;

public class US_024 {
    @Test
    public void TC_001_verifyAdminCanCreateNewRole() {
        // 1. Yönetici, admin paneline giriş yapar
        // 2. "Yeni Rol Oluştur" butonuna tıklar
        // 3. Rol adı, açıklama gibi gerekli bilgileri girer
        // 4. "Kaydet" butonuna tıklar
        // 5. Yeni rol, başarılı bir şekilde oluşturulur ve "Roller Listesi"ne eklenir
        // 6. "Roller Listesi"nde yeni oluşturulan rolün bulunduğunu doğrular
    }

    @Test
    public void TC_002_verifyNewRoleIsVisibleInRolesList() {
        // 1. Yönetici, admin paneline giriş yapar
        // 2. "Roller Listesi" sayfasına gider
        // 3. Yeni oluşturulan rolün listede görünmesini doğrular
        // 4. Rolün adı, açıklaması ve diğer detaylarının doğru şekilde listelendiğini kontrol eder
    }

    @Test
    public void TC_003_verifyAdminCannotCreateRoleWithDuplicateName() {
        // 1. Yönetici, admin paneline giriş yapar
        // 2. Aynı isimle bir rol oluşturmayı dener
        // 3. "Bu isimde bir rol zaten var" hatasının görüntülendiğini doğrular
    }

    @Test
    public void TC_004_verifyAdminCanEditExistingRole() {
        // 1. Yönetici, admin paneline giriş yapar
        // 2. "Roller Listesi" sayfasına gider
        // 3. Mevcut bir rolü seçer
        // 4. Rol detaylarını günceller (örneğin: rol adı veya açıklama)
        // 5. "Kaydet" butonuna tıklar
        // 6. Güncellenen rolün doğru şekilde kaydedildiğini ve listede görüntülendiğini doğrular
    }

    @Test
    public void TC_005_verifyAdminCanDeleteRole() {
        // 1. Yönetici, admin paneline giriş yapar
        // 2. "Roller Listesi" sayfasına gider
        // 3. Silmek istediği rolü seçer
        // 4. "Sil" butonuna tıklar
        // 5. Silme işleminin başarılı olduğunu ve rolün listeden kaybolduğunu doğrular
    }

}
