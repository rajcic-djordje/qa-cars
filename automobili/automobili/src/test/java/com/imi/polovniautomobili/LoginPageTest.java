package com.imi.polovniautomobili;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class LoginPageTest {

    WebDriver driver;
    LoginPage login;
    @BeforeSuite
    public void setup()
    {
        WebDriverManager.firefoxdriver().setup();
        driver = new FirefoxDriver();

        driver.manage().window().maximize();
    }

    @BeforeMethod
    public void beforeMethod()
    {
        driver.get("http://localhost:80/PolovniAutomobili2025/login.php");
        login = new LoginPage(driver);
        login.init();
    }


    @Test
    public void validLogin(){
        //arrange

        //act
        HomePage h = login.successLogin("branko.arsic","pmf#imi");
        //assert
        Assert.assertTrue(h.isLoaded());
    }

    @Test
    public void invalidLogin()
    {
        //arrange

        //act
        LoginPage h = login.invalidLogin("branko.arsic","pmf?imi");
        //assert
        Assert.assertTrue(h.isLoaded());
        Assert.assertEquals(h.errorMessage(),"#ff0000");
    }
}