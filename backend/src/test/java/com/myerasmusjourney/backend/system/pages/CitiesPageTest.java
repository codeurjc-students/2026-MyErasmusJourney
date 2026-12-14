package com.myerasmusjourney.backend.system.pages;


import com.myerasmusjourney.backend.system.BaseSeleniumTest;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Tag("system")
public class CitiesPageTest extends BaseSeleniumTest {

    @Test
    void testCitiesMap(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));

        WebElement linkToCitiesPage = driver.findElement(By.linkText("Cities"));

        linkToCitiesPage.click();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.cssSelector("[role='status']")
        ));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("/html/body/div/div/div/aside")
        ));

        assertTrue(
                driver.findElement(By.xpath("/html/body/div/div/div/main/h3")).isDisplayed()
                &&
                driver.findElement(By.xpath("/html/body/div/div/div/main/div/div[1]/canvas")).isDisplayed()
        );
    }

    @Test
    void testRankingCities(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));

        WebElement linkToCitiesPage = driver.findElement(By.linkText("Cities"));

        linkToCitiesPage.click();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.cssSelector("[role='status']")
        ));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("/html/body/div/div/div/aside/div/div[1]/h5[1]")
        ));

        assertTrue(
                driver.findElement(By.xpath("/html/body/div/div/div/aside/div/div[2]")).isDisplayed()
                &&
                driver.findElement(By.xpath("/html/body/div/div/div/aside/div/div[3]")).isDisplayed()
        );
    }

    @Test
    void testTrendingCities(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));

        WebElement linkToCitiesPage = driver.findElement(By.linkText("Cities"));

        linkToCitiesPage.click();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.cssSelector("[role='status']")
        ));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("/html/body/div/div/div/aside/div/div[1]/h5[2]")
        ));

        driver.findElement(By.xpath("/html/body/div/div/div/aside/div/div[1]/h5[2]")).click();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.cssSelector("[role='status']")
        ));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("/html/body/div/div/div/aside/div/div[1]")
        ));

        assertTrue(
                driver.findElement(By.xpath("/html/body/div/div/div/aside/div/div[2]")).isDisplayed()
                &&
                driver.findElement(By.xpath("/html/body/div/div/div/aside/div/div[3]")).isDisplayed()
        );
    }

}