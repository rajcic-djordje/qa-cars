package com.imi.polovniautomobili;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class HomePage extends BasePage{

    WebDriverWait wait;




    public HomePage(WebDriver driver)
    {
        super(driver);
        wait = new WebDriverWait(this.driver, Duration.ofSeconds(10));
    }

    @FindBy(id="svi_automobili")
    WebElement table;

    @FindBy(linkText="LOG OUT")
    WebElement logout;


    public boolean is100()
    {
        List<WebElement> chosen = driver.findElements(By.className("izdvojeni-automobil"));
        if(chosen.isEmpty()) return false;
        for (WebElement c : chosen) {
            if(!(c.findElement(By.tagName("img"))).getAttribute("width").equals("100%"))
                return false;
    }

        return true;

    }

    public void searchByModel(String n)
    {
        driver.findElement(By.name("search_model")).sendKeys(n);
        driver.findElement(By.className("btn-primary")).click();

    }

    public void searchByYear(String n)
    {
        driver.findElement(By.name("search_godina_od")).sendKeys(n);
        driver.findElement(By.className("btn-primary")).click();
    }

    public void sort(String option)
    {

        Select s = new Select(driver.findElement(By.name("sort")));
        s.selectByVisibleText(option);
        driver.findElement(By.className("btn-primary")).click();
    }

    public boolean getSearchByModelResult(String n)
    {
        boolean valid = false;
        this.searchByModel(n);
        wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.id("obrisi-pretragu"))));
        WebElement tabela = driver.findElement(By.id("svi_automobili"));
        List<WebElement> cars = tabela.findElements(By.tagName("tr"));

        for(WebElement c : cars)
        {
            List<WebElement> td = c.findElements(By.tagName("td"));

            if(td.size()>=3)
                valid =true;

            if(td.isEmpty())
                continue;

            if(!td.get(2).getText().trim().equals(n))
                return false;

        }
        return valid;
    }

    public boolean manufacturingYear(int year)
    {
        boolean valid = false;
        this.searchByYear(Integer.toString(year));
        wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.id("obrisi-pretragu"))));
        WebElement tabela = driver.findElement(By.id("svi_automobili"));
        List<WebElement> cars = tabela.findElements(By.tagName("tr"));

        for(WebElement c : cars)
        {
            List<WebElement> td = c.findElements(By.tagName("td"));

            if(td.size()>=3)
                valid =true;

            if(td.isEmpty())
                continue;

            if(Integer.parseInt(td.get(3).getText().trim())<year)
                return false;

        }
        return valid;
    }

    public boolean chooseChecking(String option)
    {
        this.sort(option);
        return switch (option) {
            case "Bez sortianja" -> true;
            case "cena rastuce" -> this.sortCheckingDown(option);
            case "cena opadajuce" -> this.sortCheckingUp(option);
            default -> false;
        };
    }

    public boolean sortCheckingDown(String option)
    {

        boolean valid = false;
        int val=Integer.MAX_VALUE;


        wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.id("obrisi-pretragu"))));
        WebElement tabela = driver.findElement(By.id("svi_automobili"));
        List<WebElement> cars = tabela.findElements(By.tagName("tr"));

        for(WebElement c : cars)
        {
            List<WebElement> td = c.findElements(By.tagName("td"));

            if(td.size()>=3)
                valid =true;

            if(td.isEmpty())
                continue;

            if(Integer.parseInt(td.get(4).getText())<=val)
                val=Integer.parseInt(td.get(4).getText());
            else return false;

        }
        return valid;
    }

    public boolean sortCheckingUp(String option)
    {

        boolean valid = false;
        int val=Integer.MIN_VALUE;


        wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.id("obrisi-pretragu"))));
        WebElement tabela = driver.findElement(By.id("svi_automobili"));
        List<WebElement> cars = tabela.findElements(By.tagName("tr"));

        for(WebElement c : cars)
        {
            List<WebElement> td = c.findElements(By.tagName("td"));

            if(td.size()>=3)
                valid =true;

            if(td.isEmpty())
                continue;

            if(Integer.parseInt(td.get(4).getText())>=val)
                val=Integer.parseInt(td.get(4).getText());
            else return false;

        }
        return valid;
    }

    public boolean selectCar(String id)
    {
        List<WebElement> cars = table.findElements(By.tagName("tr"));

        for(WebElement c: cars)
        {
            List<WebElement> td = c.findElements(By.tagName("td"));

            if(!td.isEmpty() && ((td.get(0).findElement(By.tagName("a"))).getAttribute("href")).endsWith(id))
            {
                return td.get(1).getText().equals("Mercedes") && td.get(1).getCssValue("font-style").equals("italic");
            }
        }
        return false;
    }

    //MOJ TEST ZA SCROLLINTOVIEW
    public void scroll()
    {
        JavascriptExecutor ex = (JavascriptExecutor) driver;
        ex.executeScript("arguments[0].scrollIntoView(true);", logout);

        wait.until(ExpectedConditions.elementToBeClickable(logout));
        logout.click();
    }

    public boolean isLoaded()
    {
        WebElement logout = driver.findElement(By.linkText("LOG OUT"));
        return logout.isDisplayed();

    }



}
