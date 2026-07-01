package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    By username = By.name("username");
    By password = By.name("password");
    By loginBtn = By.id("loginButton");

    public void login(String user, String pass) {

        driver.findElement(username).sendKeys("TA0169");
        driver.findElement(password).sendKeys("Tiger@2022");
        driver.findElement(loginBtn).click();
    }
}