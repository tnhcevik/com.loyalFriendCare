package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

import java.util.List;

public class DoctorsPages {
    public DoctorsPages() {
        PageFactory.initElements(Driver.getDriver(), this);
    }

    @FindBy(xpath = "(//img[@class='logo_sticky'])[2]")
    public WebElement logoButton;























    //nesimi 40-80
    @FindBy(xpath = "//*[.=' Doctors']") public WebElement doktorBasligi;
    @FindBy(xpath = "//*[@*='strip grid']") public List<WebElement> doktorElementListesi;
}
