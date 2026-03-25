package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

import java.util.List;

public class OrtakPages {
    public OrtakPages() {
        PageFactory.initElements(Driver.getDriver(), this);

    }
    //Nesim 15-40




    //ramazan41-70
    @FindBy(xpath = "(//a[.='Home'])[2]")
    public WebElement homeMenu;

    @FindBy(xpath = "(//a[.='About Us'])[2]")
    public WebElement aboutUsMenu;

    @FindBy(xpath = "(//a[.='Departments '])[3]")
   public WebElement departmentsMenu;

    @FindBy(xpath = "(//a[.='Doctors'])[4]")
   public WebElement doctorsMenu;

    @FindBy(xpath = "(//a[.='Medicines'])[3]")
    public WebElement medicinesMenu;

    @FindBy(xpath = "(//a[.='Vaccinations'])[4]")
  public WebElement vaccinationsMenu;

    @FindBy(xpath = "//*[.=' user.ramazan']")
    public WebElement userNameButton;
    @FindBy(xpath = "(//*[.=' Ramazan Karahan'])[1]")
    public WebElement adminNameButton;
  
    @FindBy(xpath = "//nav[@class='page-sidebar']")
    public WebElement sidebar;








  



    //senem 71-100
    @FindBy(xpath = "//a[text()='Departments']") public WebElement departmentsLink;

    @FindBy(xpath = "//a[@class='grid_item small']") public List<WebElement> departmentCards;

    @FindBy(xpath = "//div[@class='box_detail booking']") public WebElement appointmentBookingForm;

    @FindBy(xpath = "//input[@id='Date']") public WebElement dateInput;

    @FindBy(xpath = "//input[@id='serial']") public WebElement phoneNumberInput;

    @FindBy(xpath = "//div[@class='nice-select wide']") public WebElement departmentBox;

    @FindBy(xpath = "//select[@name='doctor_id']") public WebElement doctorDropdown;

    @FindBy(xpath = "(//div[@class='nice-select wide'])[2]") public WebElement doctorBox;

    @FindBy(xpath = "//textarea[@name='problem']") public WebElement messageTextarea;

    @FindBy(xpath = "//input[@id='submit-contact-detail']") public WebElement submitAppointmentButton;

    @FindBy(xpath = "//div[@class='alert alert-success']")  public WebElement successAlert;

    @FindBy(xpath = "//div[@class='wrapper']//h3/a") public List<WebElement> searchResults;

    //onur 101-130

    //@FindBy(xpath = "//div[@class='alert alert-success']")
    //public WebElement successAlert;
 
    @FindBy(xpath = "//h2[normalize-space()='Departments']")
    public WebElement departmansTitles;

    @FindBy(xpath = "//h2[normalize-space()='Popular Doctors']")
    public WebElement populerDoctorsTitles;

    @FindBy(xpath = "//h2[normalize-space()='Vaccinations for Pets']")
    public WebElement petsAsiTitles;

    @FindBy(xpath = "(//div[@class='row add_bottom_30'])[1]//h3")
    public List<WebElement> departmanList;

    @FindBy(xpath = "//h5[@class='d-inline']")
    public WebElement randevuPageTitle;

    @FindBy(xpath = "(//div[@class='row add_bottom_30'])[2]//h3")
    public List<WebElement> populerDoctorsList;

    @FindBy(xpath = "//div[@class='row']//a//h3")
    public List<WebElement> VaccinationsforPetsList;

    @FindBy(xpath = "//strong[normalize-space()='These credentials do not match our records.']")
    public WebElement loginErrorMessage;

    @FindBy(xpath = "//img[@class='logo_normal']")
    public WebElement Logo;

    @FindBy(xpath = "//img[@alt='Dr. Sophia Kim']")
    public WebElement drSophia;






    //tunahan 131-160
    @FindBy(xpath = "//div[@class='wrapper']//a[normalize-space()='Rabies Vaccine']") public WebElement kuduzasisielementi;
    @FindBy(xpath = "//input[@id='Date']") public WebElement tarihkutusu;
    @FindBy(xpath = "//input[@id='serial']") public  WebElement telefonKutusu;
    @FindBy(xpath ="//div[@class='box_detail booking']//div[3]//div[1]//div[1]") public WebElement wellnessDropdownMenu;
    @FindBy(xpath ="(//ul[@class='list'])[1]//li") public List<WebElement> vaccinations;
    @FindBy(xpath = "//div[@class='box_detail booking']//div[4]") public WebElement doctordropdownmenu;
    @FindBy(xpath ="(//ul[@class='list'])[2]//li") public List<WebElement> doctorsName ;
    @FindBy(xpath = "//a[contains(text(),'Tunahan ÇEVİK')]") public WebElement adminSıngınButton;
    @FindBy(xpath = "//div[@class='sidebar-header']") public WebElement sliderBarMenu;
    @FindBy(xpath = "//span[normalize-space()='Roles']") public WebElement rolesbuton;
    @FindBy(xpath = "//a[normalize-space()='Create Role']") public WebElement Createrole;
    @FindBy(xpath = "//input[@id='name']") public WebElement CreateName;
    @FindBy(xpath = "//input[@id='guard_name']") public WebElement CreateDısplayName;
    @FindBy(xpath = "//button[@type='submit']") public WebElement SaveButton;
    @FindBy(xpath = "//p[normalize-space()='halil']") public WebElement Randevuhalil;
    @FindBy(xpath = "//tbody/tr[4]/td[4]/form[1]/button[1]") public WebElement Randevuolusumunusilmebutonu;


    //Avsar 161-190



























  
  
  
  
  
  
  
  
  
  
  
  

//Ahmet 202
}
