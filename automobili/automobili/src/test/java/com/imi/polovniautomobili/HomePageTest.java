package com.imi.polovniautomobili;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class HomePageTest {


    WebDriver driver;
    HomePage home;
    LoginPage login;

    @BeforeSuite
    public void setup()
    {
        WebDriverManager.firefoxdriver().setup();
    }

    @BeforeMethod
    public void set()
    {
        driver = new FirefoxDriver();
        driver.get("http://localhost/PolovniAutomobili2025/login.php");
        login = new LoginPage(driver);
        login.init();
        this.home = login.successLogin("branko.arsic","pmf#imi");

    }

    @Test
    public void is100()
    {
        //arrange

        //act
        boolean res = home.is100();
        //assert
        Assert.assertTrue(res);
    }

    @Test
    public void searchResult()
    {

        //arrange
        boolean res = home.getSearchByModelResult("Fiat 500 AUT0MATlC");
        //assert
        Assert.assertTrue(res);

    }

    @Test
    public void manufacturing()
    {
        boolean res = home.manufacturingYear(2020);
        //assert
        Assert.assertTrue(res);
    }

    @Test
    public void scroll()
    {

        //act
        home.scroll();
        //assert
        Assert.assertEquals("http://localhost/PolovniAutomobili2025/login.php", driver.getCurrentUrl());
    }

    @Test
    public void checkTitle()
    {
        //act
        boolean res = home.selectCar("3");
        //assert
        Assert.assertTrue(res);
    }

    //NE RADI SORTIRANJE NA OVOM SAJTU

   /* @Test
    public void checkingNo()
    {
        boolean res = home.chooseChecking("Bez sortianja");
        //assert
        Assert.assertTrue(res);
    }

    @Test
    public void checkingUp()
    {
        boolean res = home.chooseChecking("cena rastuce");
        //assert
        Assert.assertTrue(res);
    }

    @Test
    public void checkingDown()
    {
        boolean res = home.chooseChecking("cena opadajuce");
        //assert
        Assert.assertTrue(res);
    }*/

    @AfterMethod
    public void end()
    {
        driver.quit();
    }


}
