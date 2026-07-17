package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BasePage;

public class PolicyPage extends BasePage {

    public PolicyPage(WebDriver driver) {
        super(driver);
    }

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

    // Full List button
    private By fullListButton =
            By.xpath("//button[contains(.,'Full list')]");
    private By closeButton =
            By.xpath("//button[.//span[text()='Close']]");
    // Next button
    private By nextButton =
            By.xpath("//button[.//span[contains(text(),'Next')]]");
    private By continueclick =
            By.xpath("//span[text()='Continue']");
    public void clickNext1() {

        wait.until(ExpectedConditions.elementToBeClickable(nextButton)).click();

        System.out.println("Clicked Next");

    }

    public void clickFullList() {

    	 WebElement page = wait.until(ExpectedConditions.elementToBeClickable(fullListButton));
    	 page.click();

        System.out.println("Clicked Full List");
        

        
    }
    public void closeFullList() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        WebElement close = wait.until(
                ExpectedConditions.elementToBeClickable(closeButton));

        close.click();

        System.out.println("Closed Full List");
    }
    public void continueclick() 
    {

		wait.until(ExpectedConditions.elementToBeClickable(continueclick)).click();

		System.out.println("Clicked Continue");

	}
    public void clickNext() {

        wait.until(ExpectedConditions.elementToBeClickable(nextButton)).click();

        System.out.println("Clicked Next");

    }

}