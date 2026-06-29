

/*هاد شغل الداتا بيز ل تسجيل  حساب ضل ادخال قيم وعمليت الخروج والدخل 

lisson12/11
*/

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterTest;


import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;



import java.sql.SQLException;
import java.sql.Statement;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;





public class Aseel {

Connection con;
Statement stmt ;
ResultSet rs;
	String username ;
	String lastname;
	String password ;
	String email ;
	String phonenumber;
	String city;
	String country;
	String address;
	Random rand=new Random();
	WebDriver driver=new ChromeDriver();
String myweb="https://automationteststore.com/";
	
	@BeforeTest
	public void setup() throws SQLException {
	
		driver.get(myweb);
		driver.manage().window().maximize();
	con=DriverManager.getConnection("jdbc:mysql://localhost:3306/classicmodels","root","2002");
}
     @Test(priority=1,enabled=false)
   public void inseart() throws SQLException {
    	 
    	 
    	 Statement stmt = con.createStatement();

    	 String query =
    	 "INSERT INTO customers (customerNumber, customerName, contactLastName, contactFirstName, phone, addressLine1, addressLine2, city, state, postalCode, country, salesRepEmployeeNumber, creditLimit) "
    	 + "VALUES (555, 'Ali', 'AliLast', 'AliFirst', '0790000000', 'Street', NULL, 'Amman', NULL, '11111', 'Jordan', 1370, 5000)";

    	 stmt.executeUpdate(query);
    	 
     }

     
     @Test(priority=2,enabled=true)
     public void read() throws SQLException {
    	 String query = "SELECT * FROM customers ORDER BY RAND() LIMIT 1";
    	 stmt=con.createStatement();
    	 rs=stmt.executeQuery(query);
    	 while(rs.next()) {
    		 
    		 username = rs.getString("contactFirstName");
    		 lastname=rs.getString("contactlastName");
    		 password=rs.getString("contactFirstName")+ rs.getString("contactlastName");
    		 email=rs.getString("contactFirstName")+ rs.getString("contactlastName")+rs.getString("customernumber")+"@gmail.com";
    		 phonenumber=rs.getString("phone");
    		 city=rs.getString("city");
    		 country=rs.getString("country");
    		 address=rs.getString("addressLine1");

    		 
    	 }
    	 
    	 
     }
     
     
     
     
     @Test(priority=3)
     public void singup() throws InterruptedException {
    	 
    	 
    	 
    	 
    	 driver.navigate().to("https://automationteststore.com/index.php?rt=account/create")   ;
    	 driver.findElement(By.name("firstname")).sendKeys(username);
    	 driver.findElement(By.name("lastname")).sendKeys(lastname);
    	 
    	 driver.findElement(By.name("email")).sendKeys(email);
    	 driver.findElement(By.name("telephone")).sendKeys(phonenumber);
    	 driver.findElement(By.name("fax")).sendKeys("000");

    	 driver.findElement(By.name("address_1")).sendKeys(country);
    	 driver.findElement(By.name("address_2")).sendKeys(country);
    	 driver.findElement(By.name("city")).sendKeys(city);

    	 
    	 driver.findElement(By.name("loginname")).sendKeys(username);
    	 driver.findElement(By.name("password")).sendKeys(password);
    	 driver.findElement(By.name("confirm")).sendKeys(password);

    	 driver.findElement(By.name("company")).sendKeys("NON");
    	 driver.findElement(By.name("postcode")).sendKeys("000");
    	 
    	 int asee= rand.nextInt(15);

    	  WebElement selectcountry = driver.findElement(By.id("AccountFrm_country_id"));
    	  Select selcou=new Select(selectcountry);
    	  selcou.selectByValue(String.valueOf(asee));
 Thread.sleep(2000);

    	 
    	 
    	WebElement selectstate= driver.findElement(By.id("AccountFrm_zone_id"));
    	Select myselect=new Select(selectstate);
    	myselect.selectByIndex(1);

    	 
         driver.findElement(By.id("AccountFrm_newsletter1")).click();
         driver.findElement(By.id("AccountFrm_agree")).click();
         
         
         
 Thread.sleep(2000);


         driver.findElement(By.cssSelector(".btn.btn-orange.pull-right.lock-on-click")).click();

    	 
    	 
    	 
     }

    @AfterTest
   public void AFTERup() {}
}


