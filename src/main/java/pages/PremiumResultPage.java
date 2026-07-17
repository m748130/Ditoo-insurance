package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BasePage;

public class PremiumResultPage extends BasePage {

    private WebDriverWait wait;

    public PremiumResultPage(WebDriver driver) {
        super(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    // Product Name
    private By productName =
            By.xpath("//span[contains(text(),'Optima Secure')]");

    // Cover Amount
    private By coverAmount =
            By.xpath("//div[contains(@class,'coverChangeBox')]//span[contains(text(),'₹')]");

    // Premium
    private By premium =
            By.xpath("//span[normalize-space()='Premium']/following-sibling::span");

    // Temporary - same as Premium until Base Premium HTML is confirmed
    private By basePremium =
            By.xpath("//span[normalize-space()='Premium']/following-sibling::span");

    // Total Premium
    private By totalPremium =
            By.xpath("//span[contains(normalize-space(),'Total Premium')]/following-sibling::span");

    // Pin Code
    private By pinCode =
            By.xpath("//span[normalize-space()='Pin code']/following-sibling::span");

    private String getText(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator))
                .getText()
                .trim();
    }

    public boolean isPremiumPageDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productName))
                .isDisplayed();
    }

    public String getProductName() {
        return getText(productName);
    }

    public String getCoverAmount() {
        return getText(coverAmount);
    }

    public String getPremium() {
        return getText(premium);
    }

    public String getBasePremium() {
        return getText(basePremium);
    }

    public String getTotalPremium() {
        return getText(totalPremium);
    }

    public String getPincode() {
        return getText(pinCode);
    }

    private double extractAmount(String text) {

        text = text.replace("₹", "")
                .replace(",", "")
                .replace("/", "")
                .replace("1 Year", "")
                .replace("yr", "")
                .replace("/year", "")
                .replace("/1 Year", "")
                .trim();

        return Double.parseDouble(text);
    }

    public double getPremiumValue() {
        return extractAmount(getPremium());
    }

    public double getBasePremiumValue() {
        return extractAmount(getBasePremium());
    }

    public double getTotalPremiumValue() {
        return extractAmount(getTotalPremium());
    }

    public void debugPremiumValues() {

        List<WebElement> premiums = driver.findElements(
                By.xpath("//span[normalize-space()='Premium']/following-sibling::span"));

        System.out.println("Premium Values Found : " + premiums.size());

        for (int i = 0; i < premiums.size(); i++) {
            System.out.println("Premium " + (i + 1) + " : " + premiums.get(i).getText());
        }
    }

    public void debugBasePremiums() {

        List<WebElement> labels = driver.findElements(
                By.xpath("//span[normalize-space()='Premium']"));

        System.out.println("Premium Labels Found : " + labels.size());

        for (int i = 0; i < labels.size(); i++) {
            System.out.println("---------------------------");
            System.out.println("Occurrence : " + (i + 1));

            try {
                WebElement value = labels.get(i)
                        .findElement(By.xpath("./following-sibling::span"));

                System.out.println("Premium : " + value.getText());

            } catch (Exception e) {
                System.out.println("Unable to read premium value.");
            }
        }
    }
}	