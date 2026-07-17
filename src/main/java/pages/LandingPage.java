package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BasePage;

public class LandingPage extends BasePage {

    public LandingPage(WebDriver driver) {
        super(driver);
    }

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

    // Health Insurance tab
    private By healthInsurance =
            By.xpath("//span[text()='Health insurance']");

    // Get Started button
    private By getStarted =
            By.xpath("//span[text()='Get started']");

    // HDFC ERGO card
    private By hdfcErgo = By.xpath("//span[text()='HDFCERGO']/ancestor::div[contains(@class,'mantine-Paper-root')]");

    public void selectHealthInsurance() {

        wait.until(ExpectedConditions.elementToBeClickable(healthInsurance)).click();

        System.out.println("Health Insurance selected");
    }

    public void clickGetStarted() {

        wait.until(ExpectedConditions.elementToBeClickable(getStarted)).click();

        System.out.println("Clicked Get Started");
    }

    public void selectHDFCERGO() {

        wait.until(ExpectedConditions.elementToBeClickable(hdfcErgo)).click();

        System.out.println("HDFC ERGO selected");
    }

}