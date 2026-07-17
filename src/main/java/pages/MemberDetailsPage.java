package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BasePage;

public class MemberDetailsPage extends BasePage {

    public MemberDetailsPage(WebDriver driver) {
        super(driver);
    }

    private By self =
            By.xpath("//*[normalize-space()='Self']");

    private By female =
            By.xpath("//label[.//*[normalize-space()='Self']]//*[normalize-space()='Female']");

    private By nextStep =
            By.xpath("//button[@type='button'][.//span[normalize-space()='Next Step']]");

    public void selectSelf() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        WebElement selfMember = wait.until(
                ExpectedConditions.elementToBeClickable(self));

        ((JavascriptExecutor)driver)
                .executeScript("arguments[0].click();", selfMember);

        System.out.println("Clicked Self");
    }

    public void selectFemale() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        WebElement femaleMember = wait.until(
                ExpectedConditions.elementToBeClickable(female));

        ((JavascriptExecutor)driver)
                .executeScript("arguments[0].click();", femaleMember);

        System.out.println("Clicked Female");
    }

    public void clickNextStep() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        // Wait for footer to appear
        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("footer")));

        // Find the button fresh after page updates
        WebElement nextButton = driver.findElement(
                By.xpath("//footer//button"));

        // Scroll into view
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", nextButton);

        // Small pause for React animation
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Click using JavaScript
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", nextButton);

        System.out.println("Clicked Next Step");
    }
}