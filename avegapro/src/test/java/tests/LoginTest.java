package tests;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.DashboardPage;
import pages.LoginPage;
import pages.OTPPage;
import utils.TestConfig;
import utils.TOTPUtil;

public class LoginTest extends BaseTest {

    @Test
    public void loginTest() {
        String username = TestConfig.get("app.username");
        String password = TestConfig.get("app.password");
        String secretKey = TestConfig.get("totp.secret");

        Assert.assertNotNull(username, "app.username is required.");
        Assert.assertNotNull(password, "app.password is required.");
        Assert.assertNotNull(secretKey, "totp.secret is required.");
        Assert.assertFalse(secretKey.isBlank(), "totp.secret must not be blank.");

        LoginPage loginPage = new LoginPage(driver);
        Assert.assertTrue(loginPage.isLoaded(), "Login page did not load correctly.");
        loginPage.login(username, password);

        OTPPage otpPage = new OTPPage(driver);
        Assert.assertTrue(otpPage.isLoaded(), "OTP page did not load after submitting credentials.");

        String otp = new TOTPUtil().getOTP(secretKey);
        otpPage.enterOTP(otp);
        otpPage.submitOTP();

        DashboardPage dashboardPage = new DashboardPage(driver);
        Assert.assertTrue(dashboardPage.isDisplayed(), "Dashboard was not displayed after OTP submission.");

        saveScreenshot("dashboard-after-login.png");
    }

    private void saveScreenshot(String filename) {
        try {
            File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Path targetDir = Path.of(System.getProperty("user.dir"), "target", "surefire-reports");
            Files.createDirectories(targetDir);
            Files.copy(screenshot.toPath(), targetDir.resolve(filename), StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Saved screenshot: " + targetDir.resolve(filename));
        } catch (IOException e) {
            System.out.println("Unable to save screenshot: " + e.getMessage());
        }
    }
}
