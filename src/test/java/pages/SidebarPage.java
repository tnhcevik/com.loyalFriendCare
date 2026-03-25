package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

public class SidebarPage {
    public SidebarPage() {
        PageFactory.initElements(Driver.getDriver(), this);
    }

    @FindBy(xpath = "//span[.='Bed managers']")
    public WebElement bedManagersLink;

    @FindBy(xpath = "//a[.='Create Bed managers']")
    public WebElement createBedManagersLink;


}
