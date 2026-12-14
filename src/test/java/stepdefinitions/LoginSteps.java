package stepdefinitions;

import java.util.Map;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import hooks.Hooks;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {

    WebDriver driver = Hooks.driver;

    @Given("user is on the insurance login page")
    public void userIsOnTheInsuranceLoginPage() {
        driver.get("https://the-internet.herokuapp.com/login");
    }

    @When("user enters username {string}")
    public void userEntersUsername(String username) {
        driver.findElement(By.id("username")).clear();
        driver.findElement(By.id("username")).sendKeys(username);
    }

    @When("user enters password {string}")
    public void userEntersPassword(String password) {
        driver.findElement(By.id("password")).clear();
        driver.findElement(By.id("password")).sendKeys(password);
    }

    @When("user enters the following details")
    public void userEntersTheFollowingDetails(DataTable dataTable) {
        Map<String, String> userDetails = dataTable.asMap(String.class, String.class);
        driver.findElement(By.id("username")).clear();
        driver.findElement(By.id("username")).sendKeys(userDetails.get("Username"));
        driver.findElement(By.id("password")).clear();
        driver.findElement(By.id("password")).sendKeys(userDetails.get("Password"));
    }

    @When("user clicks the Login button")
    public void userClicksTheLoginButton() {
        driver.findElement(By.cssSelector("button[type='submit']")).click();
    }

    @Then("user should see the Dashboard")
    public void userShouldSeeTheDashboard() {
    	String bannerText = driver.findElement(By.id("flash")).getText();
        Assert.assertTrue("Dashboard login success message was not displayed!",
                bannerText.contains("Welcome to Insurance Dashboard"));
        Assert.assertTrue("Logout button should be visible on Dashboard!",
                driver.findElement(By.cssSelector("a[href='/logout']")).isDisplayed());
    }
    
//    @Then("user should see the Dashboard")
//    public void userShouldSeeTheDashboard() {
//        String bannerText = driver.findElement(By.id("flash")).getText();
//        Assert.assertTrue("Dashboard login success message was not displayed!",
//                bannerText.contains("You logged into a secure area!"));
//    }

    @Then("user should see an invalid login error message")
    public void userShouldSeeAnInvalidLoginErrorMessage() {
        String bannerText = driver.findElement(By.id("flash")).getText();
        Assert.assertTrue("Invalid login error message was not displayed!",
                bannerText.contains("Your username is invalid!"));
    }

    @Then("login result should display {string}")
    public void loginResultShouldDisplay(String expectedMessage) {
        String bannerText = driver.findElement(By.id("flash")).getText();
        Assert.assertTrue("Expected message '" + expectedMessage + "' was not displayed!",
                bannerText.contains(expectedMessage));
    }
}