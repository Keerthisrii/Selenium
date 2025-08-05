package elements;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginElements {
	WebDriver driver;
	@FindBy(id="user-name")
	WebElement username;
	@FindBy(id="password")
	WebElement password;
	@FindBy(id="login-button")
	WebElement loginbutton;

	public void setUsername(String username1) {
		getUserName().sendKeys(username1);
	}
	public WebElement getUserName() {
		return username;
	}
	public void setPassword(String passcode) {
		getPassword().sendKeys(passcode);
	}
	public WebElement getPassword() {
		return password;
	}
	public void setLoginButton() {
		getLoginButton().click();
	}
	public WebElement getLoginButton() {
		return loginbutton;
	}


}