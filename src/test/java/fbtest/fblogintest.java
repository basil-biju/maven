package fbtest;

import org.testng.annotations.Test;

import basepkg.Baseclass;

public class fblogintest extends Baseclass {
  @Test(priority=1)
  public void login() {
	  obj.login("xyz@gmail.com","1234");
  }
  
  @Test(priority=2)
  
  public void validation() {
	 String expurl="https://keralaproperty.in/member/login/";
	 String acturl=obj.urlmthd();
	 
	 if (expurl.equals(acturl)) {
		 System.out.println("Failed");
	 }else {
		 System.out.println("Successfull");
	 }
  }
}
