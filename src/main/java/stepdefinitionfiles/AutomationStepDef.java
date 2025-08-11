package stepdefinitionfiles;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class AutomationStepDef {

    public static WebDriver driver;

    @And("^I launched chrome browser$")
    public void setUp() {
        System.out.println("Launching browser");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @And("^I quit opened chrome browser$")
    public void tearDown() {
        System.out.println("closing all opened browser");
        driver.quit();
    }
    @Given("^I navigate to \"([^\"]*)\" application$")
    public void openOrangeHrm(String application) {
        System.out.println("launching "+application+" application");
        driver.get("https://"+application+".com/automation-practice-form");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    }

    @And("^I enter my name in toolsqa field$")
    public void enterMyName() {
        System.out.println("I enter the My name ");
        driver.findElement(By.id("firstName")).sendKeys("Vishnu");
    }

    @And("^I enter my lastanme in field$")
    public void enterMyLastanme() {
        System.out.println("I enter the My Lastname ");
        driver.findElement(By.id("lastName")).sendKeys("Rathod");
    }

    @And("^I enter my email id in section$")
    public void enterMyEmailId() {
        System.out.println("I enter the My EmailId ");
        driver.findElement(By.id("userEmail")).sendKeys("vishnurathod749915@gmail.com");
    }

    @And("^I select gender name is male$")
    public void Selectgender() {
        System.out.println("I enter the gender name is male ");
        driver.findElement(By.xpath("//label[text()='Male']")).click();
    }

    @And("^I enter the mobile number in the field$")
    public void entermobileNumber() {
        System.out.println("I enter the mobile number");
        driver.findElement(By.id("userNumber")).sendKeys("8459898764");
    }

    @And("^I enter the date of birth in the section$")
    public void enterdateOfBirth() {
        System.out.println("I enter the date of birth");
        driver.findElement(By.id("dateOfBirthInput")).sendKeys("15 Jan 1999");
    }

//    @And("^I enter the subject of the field$")
//    public void entertheSubject() {
//        System.out.println("I enter the subject");
//        driver.findElement(By.id("subjectsContainer")).sendKeys("SoftwareEngineer");
//    }

}
