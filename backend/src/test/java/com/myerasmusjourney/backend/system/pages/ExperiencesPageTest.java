package com.myerasmusjourney.backend.system.pages;

import com.myerasmusjourney.backend.system.BaseSeleniumTest;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Tag("system")
public class ExperiencesPageTest extends BaseSeleniumTest {

    @Test
    void testRendersData(){

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.linkText("Experiences")
        ));

        WebElement linkToExperience = driver.findElement(By.linkText("Experiences"));

        linkToExperience.click();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.cssSelector("[role='status']")
        ));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("experience-1")
        ));

        assertTrue(driver.findElement(By.id("experience-1")).isDisplayed());
        assertTrue(driver.findElement(By.id("experience-2")).isDisplayed());
        assertTrue(driver.findElement(By.id("experience-3")).isDisplayed());
        assertTrue(driver.findElement(By.id("experience-4")).isDisplayed());
        assertTrue(driver.findElement(By.id("experience-5")).isDisplayed());
    }

    @Test
    void testFilterExperiences(){

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.linkText("Experiences")
        ));

        WebElement linkToExperience = driver.findElement(By.linkText("Experiences"));

        linkToExperience.click();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.cssSelector("[role='status']")
        ));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("/html/body/div/div/div/div/form/div[4]/div/label[7]/input")
        ));

        WebElement studies = driver.findElement(By.xpath("/html/body/div/div/div/div/form/div[4]/div/label[7]/input"));

        studies.click();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.cssSelector("[role='status']")
        ));

        List<WebElement> experiences = driver.findElements(By.cssSelector("[id^='experience-']"));

        for (WebElement experienceDiv: experiences){
            experienceDiv.getText().contains("Studies");
        }
    }


}
