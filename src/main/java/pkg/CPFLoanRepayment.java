package pkg;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CPFLoanRepayment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "c:\\bin\\chromedriver.exe");
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--ignore-ssl-errors=yes");
		options.addArguments("--ignore-certificate-errors");
		options.addArguments("--allow-insecure-localhost");
		options.addArguments("--allow-running-insecure-content");
		options.addArguments("--start-maximized");
		
		WebDriver driver= new ChromeDriver(options);
		
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(20));
		
		driver.get("https://www.cpf.gov.sg/member/tools-and-services/calculators/education-loan-repayment-calculator");

		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		List<WebElement> allchk = driver.findElements(By.id("coverCheckbox"));
		
		for (int i =0; i<allchk.size(); i++)
		{
			if (allchk.get(i).getAttribute("id").equals("coverCheckbox"))
			{
				js.executeScript("arguments[0].click();", allchk.get(i));
			}
		}
		
		WebElement coverStartBtn = driver.findElement(By.name("coverStartBtn"));
		
		coverStartBtn.click();
		
		WebElement Amt = driver.findElement(By.name("guideContainer-rootPanel-progressPanel-step1-guidenumericbox___jqName"));
		
		Amt.sendKeys("10000");

		//Revise this part
		WebElement dropdownOption = driver.findElement(By.cssSelector("div.list-item-content[value='Monthly instalment payable']"));
		js.executeScript("arguments[0].click();", dropdownOption);
		
		WebElement Years = driver.findElement(By.name("guideContainer-rootPanel-progressPanel-step1-guidenumericbox_copy_1618927976___jqName"));
		
		Years.sendKeys("5");
		
		//To click off the input box if needed
		Years.sendKeys(Keys.TAB);
		
		WebElement Submit = driver.findElement(By.name("guideContainer-rootPanel-progressPanel-toolbar-submit___jqName"));

		Submit.click();
		
		
	}

}
