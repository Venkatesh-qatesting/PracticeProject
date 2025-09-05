package qspy.crm.OMSB.GenricLibrary;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.google.common.io.Files;

/**
 * This Class is created to use all the Selenium WebDriver Methods
 * @author venkatesh
 */
public class SeleniumUtility {
	/**
	 * this method is created to maximize the browser
	 * @param driver
	 */
	public void maximiseBrowser(WebDriver driver) {
		driver.manage().window().maximize();
	}
	
	/**
	 * this method is created to minimize the browser
	 * @param driver
	 */
	public void minimiseBrowser(WebDriver driver) {
		driver.manage().window().minimize();
	}
	
	/**
	 * this methos is created for implicit wait
	 * @param driver
	 */
	public void implicitWait(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	/**
	 * this explicit wait method is created to wait for element to be clickable
	 * @param driver
	 * @param locator
	 */
	public void explicitWaitElementToClick(WebDriver driver, WebElement locator) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(locator));
	}
	
	/**
	 * this explicit wait method is created to wait for Alert to be displayed
	 * @param driver
	 * @param locator
	 */
	public void explicitWaitAlert(WebDriver driver) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.alertIsPresent());
	}
	
	/**
	 * this explicit wait method is created to wait for frame to be available and switchtoit
	 * @param driver
	 * @param locator
	 */
	public void explicitWaitSwitchFrameByElement(WebDriver driver, WebElement locatorRef) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(locatorRef));
	}
	/**
	 * this explicit wait method is created to wait for frame to be available and wsitch to it by index
	 * @param driver
	 * @param frameNo
	 */
	public void explicitWaitSwitchFrameByIndex(WebDriver driver, int frameNo) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameNo));
	}
	
	/**
	 * this method is created to perform mouse hover action
	 * @param driver
	 * @param element
	 */
	public void mouseHoverAction(WebDriver driver, WebElement element) {
		Actions action = new Actions(driver);
		action.moveToElement(element).perform();
	}

	/**
	 * this method is created to perform doucl click action
	 * @param driver
	 * @param Element
	 */
	public void doubleClick(WebDriver driver, WebElement Element) {
		Actions action = new Actions(driver);
		action.doubleClick(Element).perform();
	}

	/**
	 * this method is created to perform right click action
	 * @param driver
	 * @param Element
	 */
	public void rightClick(WebDriver driver, WebElement Element) {
		Actions action = new Actions(driver);
		action.contextClick(Element).perform();
	}
	
	/**
	 * this method is created to perform drag and drop action
	 * @param driver
	 * @param sourceElement
	 * @param targetLocation
	 */
	public void dragAndDrop(WebDriver driver, WebElement sourceElement, WebElement targetLocation) {
		Actions action = new Actions(driver);
		action.dragAndDrop(sourceElement, targetLocation).perform();
	}
	
	/**
	 * this method is created to Close the Browser
	 * @param driver
	 */
	public void closeBrowser(WebDriver driver) {
		driver.quit();
	}
	
	/**
	 * this method is created to take the screenshot of web page
	 * @param driver
	 * @param name
	 * @throws IOException
	 */
	public void takeScreenshot(WebDriver driver, String name) throws IOException {
		Javautility jutil = new Javautility();
		String dateAndTime = jutil.dateAndTime();
		TakesScreenshot ts = (TakesScreenshot) driver;
		File screenshotSrc = ts.getScreenshotAs(OutputType.FILE);
		File ScreenshotDest= new File("./Screenshots/"+name+"-"+dateAndTime+".png");
		Files.copy(screenshotSrc, ScreenshotDest);
	}
	
	/**
	 * this method is created to scroll the page in y axis
	 * @param driver
	 * @param Element
	 */
	public void scrollPageToElementY(WebDriver driver, WebElement Element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0,"+Element+")");
	}
	
	/**
	 * this method is created to scroll the page in x axis
	 * @param driver
	 * @param Element
	 */
	public void scrollPageToElementX(WebDriver driver, WebElement Element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo("+Element+"0)");
	}
	
	/**
	 * this method is created to select the dropdown value by value method
	 * @param element
	 * @param value
	 */
	public void dropdownSelectByValue(WebElement element, String value) {
	Select select = new Select(element);
	select.selectByValue(value);
	}
	
	/**
	 * this method is created to select the dropdown value by Index method
	 * @param element
	 * @param value
	 */
	public void dropdownSelectByIndex(WebElement element, int value) {
	Select select = new Select(element);
	select.selectByIndex(value);
	}

	/**
	 * this method is created to select the dropdown value by VisibleText method
	 * @param driver
	 * @param element
	 * @param value
	 */
	public void dropdownSelectByVisibleText(WebElement element, String value) {
	Select select = new Select(element);
	select.selectByVisibleText(value);
	}
		
}