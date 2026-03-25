package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

public class BedManagersPage {
    public BedManagersPage() {
        PageFactory.initElements(Driver.getDriver(), this);
    }


    @FindBy(xpath ="//input[@class='form-control ']" )
    public WebElement bedManagersTitle;
    @FindBy(xpath="//div[@class='note-editable']")
    public WebElement bedManagersContent;
    @FindBy(xpath = "//button[@type='submit']")
    public WebElement bedManagersSaveButton;

    @FindBy(xpath = "(//select[@class='full-width select2-hidden-accessible'])[1]")
    public WebElement bedManagersDropdown;
    @FindBy(xpath = "(//select[@class='full-width select2-hidden-accessible'])[2]")
    public WebElement createdDoctorDropdown;
    @FindBy(xpath = "(//select[@class='full-width select2-hidden-accessible'])[3]")
    public WebElement createdMedicinesDropdown;
    @FindBy(xpath ="//input[@placeholder='Bed managers Price']" )
    public WebElement bedManagersPriceField;

    @FindBy(xpath = "//span[@class='switchery switchery-default']")
    public WebElement availabilityToggle;

    @FindBy(xpath = "(//*[@id='dropzone'])[1]")
    public WebElement bedImageDropzone;

    @FindBy(xpath = "(//input[@type='file'])[2]")
    public WebElement bedImageFileInput;

    @FindBy(xpath = "(//*[@id='dropzone'])[2]")
    public WebElement consultationDropzone;

    @FindBy(xpath = "(//input[@type='file'])[3]")
    public WebElement bedConsultationFileInput;

    @FindBy(xpath = "//h3[.=' Create Bed managers ']")
    public WebElement createBedManagersTitle;

}
