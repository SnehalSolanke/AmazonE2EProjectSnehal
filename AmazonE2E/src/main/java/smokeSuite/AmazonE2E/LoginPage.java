package smokeSuite.AmazonE2E;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage 
{
    @FindBy(name="email")
   private WebElement username;
    
    @FindBy(id="continue")
    private WebElement continueButton;
    
    @FindBy(name="password")
    private WebElement password;
    
    @FindBy(id="signInSubmit")
    private WebElement signin;
    
    @FindBy(xpath="//div[@id='claim-collection-container']/h1")
    private WebElement textOnSigninPage;
    
    public void enterusername()
    {
    	username.sendKeys("snehalsolanke27@gmail.com");
    }
    
    public void clickOnContinue()
    {
    	continueButton.click();
    }
    public void enterPassword()
    {
    	password.sendKeys("Blessed#789");
    }
    public void clickOnSignin()
    {
    	signin.click();
    }
    
    public LoginPage(WebDriver driver)
    {
    	PageFactory.initElements(driver,this);
    }
	public String VerifytheTextInLoginPage()
	{
		String actualBehaviour=textOnSigninPage.getText();
		return actualBehaviour;
		
	}
}
