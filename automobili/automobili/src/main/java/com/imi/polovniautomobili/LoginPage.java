package com.imi.polovniautomobili;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.Color;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import javax.naming.Name;
import java.time.Duration;
import java.time.temporal.ChronoUnit;

public class LoginPage extends BasePage {

    WebDriverWait wait;

    WebElement user;
    WebElement pass;
    WebElement submit;
    WebElement msg;


    public LoginPage(WebDriver driver)
    {
        super(driver);
         wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }


    public void init()
    {
        user = driver.findElement(By.name("korisnicko"));
        pass = driver.findElement(By.name("lozinka"));
        submit = driver.findElement(By.name("prijava"));

    }


    public HomePage successLogin(String u, String p)
    {
        user.sendKeys(u);
        pass.sendKeys(p);
        submit.click();

        return new HomePage(driver);
    }

    public LoginPage invalidLogin(String u, String p)
    {
        user.sendKeys(u);
        pass.sendKeys(p);
        submit.click();

        return this;

    }

    public boolean isLoaded()
    {
        user = driver.findElement(By.name("korisnicko"));
        return user.isDisplayed();
    }


    public String errorMessage()
    {
        WebElement msg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[2]/p")));


        return Color.fromString(msg.getCssValue("color")).asHex();
    }

}
