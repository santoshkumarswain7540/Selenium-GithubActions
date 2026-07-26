package utils;
 
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
 
import java.time.Duration;
import java.util.Set;
 
public class WebDriverHelper {
    public static final int EXPLICIT_WAIT_TIME = 20;
    private WebDriver driver;
 
    public WebDriverHelper(WebDriver driver) {
        this.driver = driver;
    }
    public  WebElement waitForElementToBeVisible(By element, int timeoutInSeconds) {
    	return new WebDriverWait(driver, Duration.ofSeconds(EXPLICIT_WAIT_TIME)).ignoring(StaleElementReferenceException.class)
        .until(ExpectedConditions.visibilityOfElementLocated(element));
    }
 
    public void clickOnElement(By element) {
            WebElement webElement = driver.findElement(element);
            String elementName = webElement.getText();
            webElement.click();
    }
 
    public void sendKeys(By element, String data) {
            WebElement webElement = driver.findElement(element);
            webElement.sendKeys(data);
    }
 
    public String getText(By element) {
            WebElement webElement = driver.findElement(element);
            return webElement.getText();
    }
 
    public void jsClick(By locator) {
            WebElement element = driver.findElement(locator);
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].setAttribute('style', 'background: lightskyblue; border: 2px solid red;');", element);
            js.executeScript("arguments[0].setAttribute('style', arguments[1]);", element, "");
            js.executeScript("arguments[0].click();", element);
    }
 
    public void javascriptScroll(By locator) {
            WebElement element = driver.findElement(locator);
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].setAttribute('style', 'background: lightskyblue; border: 2px solid red;');", element);
            js.executeScript("arguments[0].setAttribute('style', arguments[1]);", element, "");
            js.executeScript("arguments[0].scrollIntoView();", element);
    }
 
    public void switchToNewWindow() {
            Set<String> windowHandles = driver.getWindowHandles();
            for (String windowHandle : windowHandles) {
                if (!windowHandle.isEmpty()) {
                    driver.switchTo().window(windowHandle);
                }
            }
    }
 
    public void enterAction(By element) {
            WebElement webElement = driver.findElement(element);
            webElement.sendKeys(Keys.ENTER);
    }
 
    public void hoverOverElement(By element) {
            WebElement webElement = driver.findElement(element);
            Actions actions = new Actions(driver);
            actions.moveToElement(webElement).perform();
    }
    public void clickAction(By element) {
    	Actions action = new Actions(driver);
    	action.moveToElement(driver.findElement(element)).click().perform();
    }
}
 