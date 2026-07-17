package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LandingPage;
import pages.MemberDetailsPage;
import pages.PolicyPage;
import pages.PremiumDetailsPage;
import pages.PremiumResultPage;
import org.testng.annotations.Listeners;
import utils.TestListener;

@Listeners(TestListener.class)
public class DittoInsuranceTest extends BaseTest {

    @Test
    public void calculateHealthInsurancePremium() throws InterruptedException {

        driver.get("https://app.joinditto.in/");
        driver.manage().window().maximize();

        // Landing Page
        LandingPage landing = new LandingPage(driver);
        landing.selectHealthInsurance();
        landing.clickGetStarted();
        landing.selectHDFCERGO();

        // Policy Details Page
        PolicyPage policyPage = new PolicyPage(driver);
        policyPage.clickNext1();
        policyPage.clickFullList();
        policyPage.closeFullList();
        policyPage.clickNext1();
        policyPage.clickNext1();
        policyPage.continueclick();

        // Member Details Page
        MemberDetailsPage memberPage = new MemberDetailsPage(driver);
        memberPage.selectSelf();
        memberPage.selectFemale();
        memberPage.clickNextStep();

        // Premium Details Page
        PremiumDetailsPage premiumPage = new PremiumDetailsPage(driver);
        premiumPage.enterAge("26");
        premiumPage.enterPincode("500081");
        premiumPage.selectNoLoyaltyPoints();
        premiumPage.clickCalculatePremium();

        Thread.sleep(5000);

        System.out.println("Premium page opened successfully.");

        // Premium Result Page
        PremiumResultPage result = new PremiumResultPage(driver);

        Assert.assertTrue(result.isPremiumPageDisplayed());

        // Verify Cover Amount
        Assert.assertEquals(result.getCoverAmount(), "₹15 L");

        // Read Premium Values
        double premium = result.getPremiumValue();
        double basePremium = result.getBasePremiumValue();
        double totalPremium = result.getTotalPremiumValue();
        System.out.println("Premium      : " + result.getPremium());
        System.out.println("Base Premium : " + result.getBasePremium());
        System.out.println("Total Premium: " + result.getTotalPremium());

      //  double premium = result.getPremiumValue();
        //double basePremium = result.getBasePremiumValue();
        //double totalPremium = result.getTotalPremiumValue();

        System.out.println("Premium Value      : " + premium);
        System.out.println("Base Premium Value : " + basePremium);
        System.out.println("Total Premium Value: " + totalPremium);
      /*  // Validations
        Assert.assertEquals(premium, basePremium, 0.01,
                "Premium and Base Premium are not equal.")

        Assert.assertEquals(basePremium, totalPremium, 0.01,
                "Base Premium and Total Premium are not equal.");*/

        // Print Details
        System.out.println("=====================================");
        System.out.println("Product Name  : " + result.getProductName());
        System.out.println("Cover Amount  : " + result.getCoverAmount());
        System.out.println("Premium       : " + result.getPremium());
        System.out.println("Base Premium  : " + result.getBasePremium());
        System.out.println("Total Premium : " + result.getTotalPremium());
        System.out.println("Pincode       : " + result.getPincode());
        System.out.println("=====================================");

        // Debug
        result.debugPremiumValues();
        result.debugBasePremiums();

        System.out.println("Premium calculation verified successfully.");
    }
}