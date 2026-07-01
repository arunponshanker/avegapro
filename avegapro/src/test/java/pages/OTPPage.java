package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OTPPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By otpField = By.cssSelector("input[formcontrolname='totp'], input[name='totp'], input[id='totp'], input[autocomplete='one-time-code'], input[placeholder*='otp' i], input[placeholder*='code' i]");
    private final By submitButton = By.xpath("//button[@type='submit' and (contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'),'verify') or contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'),'submit') or contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'),'continue') or contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'),'next') or contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'),'confirm'))]");
    private final By submitButtonFallback = By.xpath("//button[(contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'),'verify') or contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'),'submit') or contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'),'continue') or contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'),'next') or contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'),'confirm')) and not(@type='hidden')]");
    private final By anySubmitButton = By.xpath("//button[not(@disabled) and normalize-space(string(.))!=''] | //input[@type='submit' and not(@disabled)]");

    public OTPPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(30));
    }

    public void enterOTP(String otp) {
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(otpField));
        input.clear();
        input.sendKeys(otp);
    }

    public void submitOTP() {
        WebElement otpInput = wait.until(ExpectedConditions.elementToBeClickable(otpField));
        otpInput.sendKeys(Keys.ENTER);

        if (!isOtpPageVisible()) {
            return;
        }

        clickSubmitButtonOrFallback();

        if (!isOtpPageVisible()) {
            return;
        }

        clickAnyButtonOrEnter();
    }

    private boolean isOtpPageVisible() {
        return !driver.findElements(otpField).isEmpty() && driver.findElement(otpField).isDisplayed();
    }

    private void clickSubmitButtonOrFallback() {
        try {
            WebElement button = wait.until(ExpectedConditions.elementToBeClickable(submitButton));
            button.click();
            return;
        } catch (Exception ignored) {
        }

        try {
            WebElement fallback = wait.until(ExpectedConditions.elementToBeClickable(submitButtonFallback));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true); arguments[0].click();", fallback);
        } catch (Exception ignored) {
        }
    }

    private void clickAnyButtonOrEnter() {
        try {
            WebElement anyButton = wait.until(ExpectedConditions.elementToBeClickable(anySubmitButton));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true); arguments[0].click();", anyButton);
        } catch (Exception ignored) {
            WebElement input = wait.until(ExpectedConditions.elementToBeClickable(otpField));
            input.sendKeys(Keys.ENTER);
        }
    }

    public boolean isLoaded() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(otpField)).isDisplayed();
    }
}
