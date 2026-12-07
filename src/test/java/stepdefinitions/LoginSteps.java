package stepdefinitions;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
public class LoginSteps {
	WebDriver driver;
	@Given("User is on login page")
	public void user_is_on_login_page() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/login");}
	@When("User enters valid username")
	public void user_enters_valid_username() {
		driver.findElement(By.id("username")).sendKeys("tomsmith");	}

	@And("User enters valid password")
	public void user_enters_valid_password() {

		driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
	}

	@And("User clicks on login button")
	public void user_clicks_on_login_button() {

		driver.findElement(By.cssSelector("button[type='submit']")).click();
	}

	@Then("User should see successful login message")
	public void user_should_see_successful_login_message() {

		String message = driver.findElement(By.id("flash")).getText();

		Assert.assertTrue("Login was unsuccessful", message.contains("You logged into "
				+ "a secure area!"));

		System.out.println("Login Successful!");

		driver.quit();
	}
}
