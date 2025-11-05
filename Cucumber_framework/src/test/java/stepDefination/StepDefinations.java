package stepDefination;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class StepDefinations {
	WebDriver driver;
	String Exp_data="";

@Given("i want to launch url {string} in a browser")
public void i_want_to_launch_url_in_a_browser(String url) {
    driver = new ChromeDriver();
    driver.manage().window().maximize();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
    driver.get(url);
}

@When("i enter user as {string}")
public void i_enter_user_as(String username) {
    driver.findElement(By.name("txtUsername")).sendKeys(username);
}

@When("i enter password as {string}")
public void i_enter_password_as(String password) {
    driver.findElement(By.name("txtPassword")).sendKeys(password);
}

@When("i click login button")
public void i_click_login_button() throws Throwable {
    driver.findElement(By.name("Submit")).click();
    Thread.sleep(2000);
}

@Then("i verify login succcess")
public void i_verify_login_succcess() {
    String Expected ="dashboard";
    String Actual = driver.getCurrentUrl();
    if(Actual.contains(Expected))
    {
    	System.out.println("Login Success");
    }
    else
    {
    	System.out.println("Login UnSuccess");
    }
}

@When("i close browser")
public void i_close_browser() {
    driver.quit();
}

@When("user navigate to add employee page")
public void user_navigate_to_add_employee_page() throws Throwable {
   driver.findElement(By.xpath("//b[normalize-space()='PIM']")).click();
   driver.findElement(By.xpath("//input[@id='btnAdd']")).click();
   Thread.sleep(2000);
}

@When("user enter fname as {string}")
public void user_enter_fname_as(String fname) {
    driver.findElement(By.name("firstName")).sendKeys(fname);
}

@When("user enter mname as {string}")
public void user_enter_mname_as(String mname) {
   driver.findElement(By.name("middleName")).sendKeys(mname);
}

@When("user enter lname as {string}")
public void user_enter_lname_as(String lname) {
    driver.findElement(By.name("lastName")).sendKeys(lname);
}

@When("capture Employee id")
public void capture_Employee_id() {
     Exp_data = driver.findElement(By.name("employeeId")).getAttribute("value");
}

@When("user clicm save button")
public void user_clicm_save_button() throws Throwable {
    driver.findElement(By.id("btnSave")).click();
    Thread.sleep(2000);
}

@Then("verify employee id in table")
public void verify_employee_id_in_table() throws Throwable {
   driver.findElement(By.xpath("//a[@id='menu_pim_viewEmployeeList']")).click();
   Thread.sleep(2000);
   driver.findElement(By.name("empsearch[id]")).sendKeys(Exp_data);
   driver.findElement(By.id("searchBtn")).click();
   Thread.sleep(2000);
   WebElement webtable = driver.findElement(By.id("resultTable"));
   List<WebElement> rows = webtable.findElements(By.tagName("tr"));
   boolean flag =false;
   for(int i=1;i<rows.size();i++)
   {
	   List<WebElement> cols = rows.get(i).findElements(By.tagName("td"));
	   if(cols.get(1).getText().equals(Exp_data))
	   {
		   flag=true;
		   break;
	   }
   }
   if(flag)
   {
	   System.out.println("Employee Id Found in table   "+"Test Pass");
   }
   else
   {
	   System.out.println("Employee Id Not Found in table   "+"Test Fail");
   }
   
}

}
