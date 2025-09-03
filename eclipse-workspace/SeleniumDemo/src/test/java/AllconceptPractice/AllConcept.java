	package AllconceptPractice;
	
	import java.time.Duration;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	
	public class AllConcept {
	
		public static void main(String[] args) throws InterruptedException {
	
			WebDriver driver=new ChromeDriver();
		    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		    
		    driver.get("https://testautomationpractice.blogspot.com/");
		    driver.manage().window().maximize();
		    
//		    driver.findElement(By.cssSelector("input.wikipedia-search-input")).sendKeys("java");
//		    driver.findElement(By.xpath("//input[@type='submit']")).click();
		    
		    
//		    driver.findElement(By.xpath("//a[text()='Java']")).click();
//		    driver.findElement(By.partialLinkText("av")).click();
		    
//		    driver.findElement(By.xpath("//a[normalize-space()='Java (programming language)']")).click();
//		    driver.findElement(By.linkText("Java (programming language)")).click();
//		    driver.findElement(By.linkText("JavaScript")).click();
//		    driver.findElement(By.linkText("Java version history")).click();
//		    driver.findElement(By.linkText("Javanese language")).click();
//		    driver.findElement(By.linkText("More »")).click();
		    
		   //getting title
		   // Set<String>windowIDs=driver.getWindowHandles();
		    
		   // for(String winID:windowIDs) {
		    	//String title=driver.switchTo().window(winID).getTitle();
		    	//System.out.println(title);
		    	
//		   	driver.findElement(By.id("name")).sendKeys("rohit");
//		   	driver.findElement(By.id("email")).sendKeys("abc@gmail.com");
//		   	driver.findElement(By.id("phone")).sendKeys("875638398");
//		   	driver.findElement(By.id("textarea")).sendKeys("astalaxmi layout");
//		   	driver.findElement(By.id("male")).click();
		    	
		//select all checkboxes
		   	/*
	  	  List<WebElement> chkboxes=driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
		    	
//		   	1.approach
		    	
		   	 for(int i=0;i<chkboxes.size();i++) 
		    	{
		    		chkboxes.get(i).click();
		    	}
		    	*/
		   	
//		    2.enhanced for loop
		   	
		    	/*
		    	  for(WebElement chkbox:chkboxes) {
		    		chkbox.click();
		    	}
		    	*/
		   	
//		    3.select last 3 chkboxes
		    	
		    	/*
		    	  for(int i=4;i<chkboxes.size();i++) 
		    	{
		    		chkboxes.get(i).click();
		    	}
		    	*/
		    	
//		    4.unselect if they are selected
		   		/*
		   		  for(int i=4;i<chkboxes.size();i++)
		   		   {
		    		chkboxes.get(i).click();	
		    		}
		    		Thread.sleep(5000);
		    		for(int i=4;i<chkboxes.size();i++) 
			    	{
		    			if(chkboxes.get(i).isSelected()) 
		    			{
			    		chkboxes.get(i).click();
		    			}
		   		*/
	
	   //SELECT class Dropdown option, in html select tag is there means
//		        it is select dropdown
		    	 
//		    	WebElement dropDown=driver.findElement(By.xpath("//select[@id='country']"));
//		    	Select countryOption=new Select(dropDown);
		    	
    	//select option from the dropdown
		    	
//		    	countryOption.selectByVisibleText("India");
//		    	countryOption.selectByValue("india");
//		    	countryOption.selectByIndex(2);
		    	
		//capture option from the dropdown
//		    	getOptions,getText,get(i)
		    	
//		    	List<WebElement>dropDownList=countryOption.getOptions();
//		    	System.out.println(dropDownList.size());
		    	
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
		    	
		    	
		    	}}
			
		
	
	
