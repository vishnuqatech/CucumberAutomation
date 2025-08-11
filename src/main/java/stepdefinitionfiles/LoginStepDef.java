package stepdefinitionfiles;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class LoginStepDef {
    public static WebDriver driver;
    @When("^I enter username as \"([^\"]*)\" in username field$")
    public void username(String username) {
        driver.findElement(By.name("username")).sendKeys(username);
    }

    @And("^I enter password as \"([^\"]*)\" in password field$")
    public void password(String password) {
        driver.findElement(By.name("password")).sendKeys(password);
    }

    @And("^I click on login button field$")
    public void loginButton() {
        System.out.println("clicking on orange hrm login button");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
    }

    @Then("^I verify title as \"([^\"]*)\" of orange hrm home page$")
    public void orangeHrmTitle(String title) {
        String hrmTitle = driver.getTitle();
        System.out.println("Actual Orange HRM title is : "+ hrmTitle);
        System.out.println("expected Orange HRM title is : "+ title);
        if(hrmTitle.equals(title)){
            System.out.println("Hrm title matched");
        }else{
            System.out.println("Hrm title is not matched");
        }
    }

}
