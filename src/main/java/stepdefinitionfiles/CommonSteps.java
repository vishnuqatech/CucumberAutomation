package stepdefinitionfiles;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class CommonSteps {

    public static WebDriver driver;

    @And("^I launched browser$")
    public void setUp() {
        System.out.println("Launching browser");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @And("^I quit opened browser$")
    public void tearDown() {
        System.out.println("closing all opened browser");
        driver.quit();
    }


    @Given("^I navigate to orange hrm login page$")
    public void openOrangeHrm() {
        System.out.println("launching orange hrm application");
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @When("^I login into OrangHrm application$")
    public void OrangHrmLogin() {
        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        if (driver.getTitle().trim().equals("OrangeHRM")) {
            System.out.println("User login into OrangeHRM successfully");
        } else {
            System.out.println("Hrm title is not matched");
        }
    }

    @Then("^I verify \"([^\"]*)\" text is present on orange home page$")
    public void verifyDashboardText(String arg1) {
        String dashboardText = driver.findElement(By.xpath("//h6[text()='Dashboard']")).getText();
        if (dashboardText.equals(arg1)) {
            System.out.println("Dashboard text is present on hrm home page");
        } else {
            System.out.println("Dashboard text is not present on hrm home page");
        }
    }

    @Then("^I verify the Admin Button in OrangeHRM  page$")
    public void verifyAdminButton() {

        WebElement element = driver.findElement(By.xpath("//span[text()='Admin']"));

        if (element.isDisplayed()) {
            System.out.println("the admin Button In OrangeHRm is Displayed");
        } else {

            System.out.println("the admin Button In OrangeHRm is Not Displayed");

        }
    }

    @Then("^I verify the User Management button in   page$")
    public void verifyUserManagementButton() {

        WebElement element = driver.findElement(By.xpath("//*[contains(text(),'User Management')]"));

        if (element.isDisplayed()) {
            System.out.println("the UsermanagementButton In OrangeHRm is Displayed");
        } else {

            System.out.println("the usermanagement  Button In OrangeHRm is Not Displayed");

        }
    }


    @And("^I enter the username of system field$")
    public void enterUserName() {
        WebElement element = driver.findElement(By.xpath("(//div[2]//input)[2]"));
        element.clear();
        element.sendKeys("Admin");

    }

//    @Then("^I verify the username entered or not in the field$")
//    public void verifyUserNamefield() {
//
//        WebElement element= driver.findElement(By.xpath("//label[text()='Username']"));
//
//        String elementAttribute = element.getAttribute("useranme");
//
//
//        if(!elementAttribute.isEmpty()){
//            System.out.println(" userName is entered "+elementAttribute);
//        }else{
//            System.out.println("username is not entered");
//
//        }
//    }

    @And("^I click link on Admin section$")
    public void loginButton() {
        System.out.println("clicking link on admin section");
        driver.findElement(By.linkText("Admin")).click();
    }

    @And("^I click on  select element on OrangeHRM home page$")
    public void userRoleModule() {
        System.out.println("clicking userRoleModule as select element");
        driver.findElement(By.xpath("(//div[contains(text(),'Select')])[1]")).click();
    }

    @And("^I click on admin field$")
    public void clickOnAdminField() {
        System.out.println("clicking on select admin field");
        driver.findElement(By.xpath("(//div[contains(text(),'Admin')])[1]")).click();

    }


    @And("^I click on PIM Section$")
    public void clickOnPIMSection() {
        System.out.println("clicking on PIM Section");
        driver.findElement(By.xpath("//span[text()='PIM']")).click();

    }

    @And("^I  click on enter Username In PIM Employee Information section and fill it$")
    public void enterUserNamePIM() {
        System.out.println("I click and Enter username in PIM Employee Information Section");
        WebElement element = driver.findElement(By.xpath("//label[contains(text(),'Employee Name')]"));
        element.click();
        element.clear();
        element.sendKeys("Ali Elsheikh");
    }


    @And("^I enter a Employee Id Number In field$")
    public void enterEmployeeIdNumber() {
        System.out.println("I  Enter employee Id number in PIM Employee Information Section");
        WebElement element = driver.findElement(By.xpath("//label[contains(text(),'Employee Id')]"));
        element.click();
        element.clear();
        element.sendKeys("111");
    }

//    @And("^I click on Employee Status$")
//    public void clickOnEmployeestatus() {
//        System.out.println("I  Enter employee Id number in PIM Employee Information Section");
//        WebElement element = driver.findElement(By.xpath("//label[contains(text(),'Employee Id')]"));
//        element.click();
//
//    }

//    @And("^I click on select field On page$")
//    public void ClickONSelectFieldOnapage() {
//        System.out.println("I  Enter employee Id number in PIM Employee Information Section");
//        WebElement element = driver.findElement(By.xpath("//label[contains(text(),'Employee Id')]"));
//        element.click();
//
//    }

    @And("^I click on include field$")
    public void clickOnIncludeField() {
      System.out.println("click on include fields");
      driver.findElement(By.xpath("I click on include field")).click();
    }

    @And("^I click On Employee Field In Include section")
    public void clickOnfieldInInclude() {
        System.out.println("i click on employee field");

        driver.findElement(By.xpath("//div[contains(text(),'Current Employees Only')]")).click();
    }







}
