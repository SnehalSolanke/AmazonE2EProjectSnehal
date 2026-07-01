package smokeSuite.AmazonE2E;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SerachResult 
{
	 WebDriver driver;
	 WebDriverWait wait = new WebDriverWait(driver,Duration.ofMinutes(10));
	 @FindBy(xpath="//a[@class='a-link-normal s-no-outline']")
	   private List <WebElement> product ;
	     
	    public void ClickOnFirstProduct() throws InterruptedException
	    {
	    	wait.until(ExpectedConditions.visibilityOfAllElements(product));
	    	product.get(0).click();
	    }
	    
	  
	    public SerachResult(WebDriver driver)
	    {
	    	PageFactory.initElements(driver,this);
	    }
		

}
