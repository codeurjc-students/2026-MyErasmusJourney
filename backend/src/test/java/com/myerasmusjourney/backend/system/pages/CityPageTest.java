package com.myerasmusjourney.backend.system.pages;

import com.myerasmusjourney.backend.system.BaseSeleniumTest;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

@Tag("system")
public class CityPageTest extends BaseSeleniumTest {

    @Test
    void testGetCity(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));

        WebElement linkToCitiesPage = driver.findElement(By.linkText("Cities"));

        linkToCitiesPage.click();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.cssSelector("[role='status']")
        ));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("/html/body/div/div/div/main/div/div[1]/canvas")
        ));
        
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("/html/body/div/div/div/main/div/div[1]/div[7]")
        ));


        WebElement pinpointedCity = driver.findElement(By.xpath("/html/body/div/div/div/main/div/div[1]/div[7]"));

        pinpointedCity.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.linkText("Explore it →")
        ));

        driver.findElement(By.linkText("Explore it →")).click();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.cssSelector("[role='status']")
        ));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("/html/body/div/div/div/main/h3")
        ));
    }

    @Test
    void testGetCityExperience(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));

        WebElement linkToCitiesPage = driver.findElement(By.linkText("Cities"));

        linkToCitiesPage.click();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.cssSelector("[role='status']")
        ));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("/html/body/div/div/div/main/div/div[1]/canvas")
        ));
        
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("/html/body/div/div/div/main/div/div[1]/div[7]")
        ));


        WebElement pinpointedCity = driver.findElement(By.xpath("/html/body/div/div/div/main/div/div[1]/div[7]"));

        pinpointedCity.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.linkText("Explore it →")
        ));

        driver.findElement(By.linkText("Explore it →")).click();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.cssSelector("[role='status']")
        ));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("/html/body/div/div/div/main/h3")
        ));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("/html/body/div/div/div/main/div/div/div[1]/canvas")
        ));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("/html/body/div/div/div/main/div/div/div[1]/div[1]")
        ));

        WebElement pinpointedExperience = driver.findElement(By.xpath("/html/body/div/div/div/main/div/div/div[1]/div[1]"));

        pinpointedExperience.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.linkText("Explore it →")
        ));

        driver.findElement(By.linkText("Explore it →")).click();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.cssSelector("[role='status']")
        ));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("/html/body/div/div/div/main/div/div[2]/h3")
        ));
    }
}
