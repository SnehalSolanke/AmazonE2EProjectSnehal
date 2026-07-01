package smokeSuite.AmazonE2E;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage
{
	   WebDriver driver;
	   WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
       @FindBy(xpath="//span[@class='nav-line-2 ']")
      private WebElement AccountAndList;
       
       @FindBy(xpath="//span[@class='nav-action-inner']")
        private WebElement signin;
       
       @FindBy(xpath="//a[@id='nav-item-signout']")
      private WebElement signout;
       
       @FindBy(id="twotabsearchtextbox")
      private WebElement search;
       
       public void searchProduct(WebDriver driver) throws InterruptedException
       {
    	   wait.until(ExpectedConditions.visibilityOf(search));
    	   search.sendKeys("watch"+Keys.ENTER);
       }
       
       public void signoutAmazon(WebDriver driver) throws InterruptedException
       {
    	   wait.until(ExpectedConditions.visibilityOf(AccountAndList));
    	   Actions a2= new Actions(driver);
    	   a2.moveToElement(AccountAndList).perform();
    	   signout.click();
       }
       
       
       public void HoveroverAccountAndList(WebDriver driver) throws InterruptedException
       {
    	   wait.until(ExpectedConditions.visibilityOf(AccountAndList));
    	   Actions a1= new Actions(driver);
    	   a1.moveToElement(AccountAndList).perform();
       }
       
       public void ClickOnsignin()
       {
    	   wait.until(ExpectedConditions.elementToBeClickable(signin));
    	   signin.click();
       }
       
       public HomePage(WebDriver driver)
       {
    	   PageFactory.initElements(driver,this);
       }

	   //public void searchProduct() {
		// TODO Auto-generated method stub
		
	   }

	   
       
       
       

