 package fbpkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class logpage {
   WebDriver driver;
   
   @FindBy(xpath="//*[@id=\"ulogin\"]")
   WebElement user;
   
   @FindBy(xpath="//*[@id=\"upass\"]")
   WebElement pass;
   
   @FindBy(xpath="//*[@id=\"sub_logbtn\"]")
   WebElement log;
   
   public logpage(WebDriver driver) {
	   this.driver=driver;
	   PageFactory.initElements(driver,this);
   }
   public void login(String un, String pswd) {
	   user.sendKeys(un);
	   pass.sendKeys(pswd);
	   log.click();
   }
   public String urlmthd() {
	   return driver.getCurrentUrl();
   }
   
   
}
