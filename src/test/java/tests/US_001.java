package tests;

import org.openqa.selenium.Keys;
import org.testng.annotations.Test;
import pages.AdminPages;
import pages.HeaderPages;
import utilities.ConfigReader;
import utilities.Driver;
import utilities.ReusableMethods;

public class US_001 {
    AdminPages adminPages = new AdminPages() ;
    HeaderPages headerPages = new HeaderPages() ;


    @Test
    public void TC_01(){

        // LOGİN PAGE BUTTON TESTLERİ

        Driver.getDriver().get(ConfigReader.getProperty("url"));


        adminPages.signInButton.click();
        adminPages.eMailBox.sendKeys("alilkemal2211@gmail.com");
        adminPages.passwordBox.sendKeys("qwerty123456789Aa.");
        adminPages.rememberMeButton.click();
        //adminPages.forgotPasswordButton.click();
        adminPages.submitButton.click();
        ReusableMethods.bekle(1);
        System.out.println(adminPages.accountButton.getText());
        adminPages.signOutButton.click();
    }

    @Test
    public void TC_02(){

        // Register sayfası Button testleri
        Driver.getDriver().get(ConfigReader.getProperty("url"));
        adminPages.signUpButton.click();
        adminPages.userNameBox.sendKeys("alikemal211");
        adminPages.eMailBox.sendKeys("alilkemal211@gmail.com");
        adminPages.passwordBox.sendKeys("qwerty123456789Aa.");
        adminPages.confirmPasswordBox.sendKeys("qwerty123456789Aa.");
        adminPages.submitButton.click();
        adminPages.accountButton.click();
        adminPages.signOutButton.click();

    }
    @Test
    public void TC_03(){
        // HEADER BÖLÜMÜ LOCATER TESTİ

        Driver.getDriver().get(ConfigReader.getProperty("url"));

        // logoButton
        headerPages.logoButton.isDisplayed();
        headerPages.logoButton.isEnabled();


        System.out.println("=========================");
        System.out.println(headerPages.homeButton.getText());

    }
    @Test
    public void TC_04(){
        Driver.getDriver().get(ConfigReader.getProperty("url"));

        //
        headerPages.departmentsButton.click();
        ReusableMethods.bekle(2);
        Driver.getDriver().navigate().back();
        ReusableMethods.bekle(1);

        headerPages.doctorsButton.click();
        ReusableMethods.bekle(2);
        Driver.getDriver().navigate().back();
        ReusableMethods.bekle(1);

        headerPages.medicinesButton.click();
        ReusableMethods.bekle(2);
        Driver.getDriver().navigate().back();
        ReusableMethods.bekle(1);


        headerPages.vaccinationsButton.click();
        ReusableMethods.bekle(2);
        Driver.getDriver().navigate().back();
        ReusableMethods.bekle(1);






    }
    @Test
    public void TC_05(){
        //serachBox testi
        Driver.getDriver().get(ConfigReader.getProperty("url"));
        headerPages.searchBox.sendKeys("Vaccinations"+Keys.ENTER);



    }
    


}
