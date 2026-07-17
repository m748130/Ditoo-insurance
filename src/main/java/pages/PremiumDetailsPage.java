package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BasePage;

public class PremiumDetailsPage extends BasePage {

    public PremiumDetailsPage(WebDriver driver) {
        super(driver);
    }

    private By age =
            By.xpath("//input[@placeholder='Your age']");

    private By pincode =
            By.xpath("//input[@placeholder='Enter your pin code']");
    private By noLoyaltyPoints =
            By.xpath("//*[normalize-space()='No']");
    private By calculatePremium =
            By.xpath("//button[contains(.,'Calculate Premium')]");
  
    

    public void enterAge(String userAge) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        WebElement ageBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(age));

        ageBox.clear();
        ageBox.sendKeys(userAge);

        System.out.println("Age Entered");
    }

    public void enterPincode(String pin) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        WebElement pinBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(pincode));

        pinBox.clear();
        pinBox.sendKeys(pin);

        System.out.println("Pincode Entered");
    }

    public void selectNoLoyaltyPoints() throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        WebElement noButton = wait.until(
                ExpectedConditions.visibilityOfElementLocated(noLoyaltyPoints));

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", noButton);

        Thread.sleep(1500);

        noButton.click();

        Thread.sleep(3000);

        System.out.println("No displayed : " + noButton.isDisplayed());
        System.out.println("No enabled   : " + noButton.isEnabled());
        System.out.println("No selected  : " + noButton.isSelected());

        System.out.println("Selected No for Loyalty Points");
    }public void clickCalculatePremium() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        WebElement button = wait.until(
                ExpectedConditions.elementToBeClickable(calculatePremium));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", button);

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", button);

        System.out.println("Clicked Calculate Premium");

        wait.until(ExpectedConditions.stalenessOf(button));
    }
    }
   /* public boolean isPremiumPageDisplayed() throws InterruptedException {
    	Thread.sleep(5000);

        System.out.println("Current URL: " + driver.getCurrentUrl());
        System.out.println("Title: " + driver.getTitle());

        System.out.println("Contains Premium : " + driver.getPageSource().contains("Premium"));
        System.out.println("Contains ₹ : " + driver.getPageSource().contains("₹"));

        java.util.List<WebElement> list =
                driver.findElements(By.xpath("//*[contains(text(),'₹')]"));

        System.out.println("Found ₹ elements : " + list.size());

        for (WebElement e : list) {
            try {
            } catch (Exception ex) {
                // Ignore
            }
        }*///

       // return true;
    
//}