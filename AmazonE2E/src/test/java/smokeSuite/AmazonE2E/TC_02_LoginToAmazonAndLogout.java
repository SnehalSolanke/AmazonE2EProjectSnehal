package smokeSuite.AmazonE2E;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Utility.BaseTest;
import Utility.ListenerLogic;
import Utility.RetryLogic;
@Listeners(ListenerLogic.class)
public class TC_02_LoginToAmazonAndLogout extends BaseTest
{
      @Test(retryAnalyzer=RetryLogic.class)
      public void loginAndLogout() throws InterruptedException
      {
    	  HomePage h1 = new HomePage(driver);
 		 h1.HoveroverAccountAndList(driver);
 		 h1.ClickOnsignin();
 		 
 		 
 		 LoginPage loginpage = new LoginPage(driver);
 		 loginpage.enterusername();
 		 loginpage.clickOnContinue();
 		 loginpage.enterPassword();
 		 loginpage.clickOnSignin();
 		
 		h1.signoutAmazon(driver);
 		Reporter.log("SignOut done sucessfully");
 		 
 		Assert.assertEquals(loginpage.VerifytheTextInLoginPage(), "Sign in or create account");
 		Reporter.log("Test Case2 is Passed");
      }
	
}
