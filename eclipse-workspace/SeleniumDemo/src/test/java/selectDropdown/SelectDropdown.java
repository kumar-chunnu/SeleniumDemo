package selectDropdown;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SelectDropdown {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
	    
	    driver.get("https://testautomationpractice.blogspot.com/");
	    driver.manage().window().maximize();
	    
 // SELECT class Dropdown option, in html select tag is there means
//        it is select dropdown
    	 
//    	WebElement dropDown=driver.findElement(By.xpath("//select[@id='country']"));
//    	Select countryOption=new Select(dropDown);
    	
//select option from the dropdown
    	
//    	countryOption.selectByVisibleText("India");
//    	countryOption.selectByValue("india");
//    	countryOption.selectByIndex(2);
    	
//capture option from the dropdown
//    	getOptions,getText,get(i)
    	
//    	List<WebElement>dropDownList=countryOption.getOptions();
//    	System.out.println(dropDownList.size());
    	
//printing the option
    	
    	/*
    	  for(int i=0;i<dropDownList.size();i++) 
    	{
    		System.out.println(dropDownList.get(i).getText());
    	}
    	*/
    	//enhanced for loop
    	
    	/*
    	  for(WebElement op:dropDownList) 
    	{
    		System.out.println(op.getText());
    	}
    	*/
	}
}
