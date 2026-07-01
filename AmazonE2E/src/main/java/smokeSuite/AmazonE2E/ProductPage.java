package smokeSuite.AmazonE2E;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class ProductPage 

{
	WebDriver driver;
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofMinutes(10));
	@FindBy(xpath="//input[@title='Add to Wish List']")
	private WebElement wishlist;
	
	@FindBy(xpath="//i[@class='a-icon a-icon-close']")
	private WebElement closeicon;
	
	@FindBy(xpath="//span[@id='freshAddToCartButton']")
	private WebElement AddtoCart;
	
	public void WishList(WebDriver driver) throws InterruptedException
	{
		wait.until(ExpectedConditions.elementToBeClickable(wishlist));
		Set<String>pcid=driver.getWindowHandles();
		Iterator <String>p=pcid.iterator();
		String parentid=p.next();
		String childid=p.next();
		driver.switchTo().window(childid);
		wishlist.click();
	}
	public void closeicon() throws InterruptedException
	{
		wait.until(ExpectedConditions.visibilityOf(closeicon));
		closeicon.click();
	}
	public void Cart() throws InterruptedException
	{
		wait.until(ExpectedConditions.elementToBeClickable(AddtoCart));
		AddtoCart.click();
	}
	
	public ProductPage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}

}
