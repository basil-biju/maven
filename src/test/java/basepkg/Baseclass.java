package basepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import fbpkg.logpage;

public class Baseclass {
    public static WebDriver driver;
    public logpage obj;
    
    @BeforeTest
    public void setup(){
    	driver=new ChromeDriver();
    	driver.get("https://keralaproperty.in/member/login/");
        driver.manage().window().maximize();
    }
    @BeforeMethod
    public void mthd() {
    	obj = new logpage(driver);
    }
}
