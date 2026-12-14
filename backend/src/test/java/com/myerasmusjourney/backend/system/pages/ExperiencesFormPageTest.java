package com.myerasmusjourney.backend.system.pages;

import com.myerasmusjourney.backend.system.AuthenticatedSeleniumTest;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.URISyntaxException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.*;

@Tag("system")
public class ExperiencesFormPageTest extends AuthenticatedSeleniumTest {

    private void renderExperienceForm(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.cssSelector("[role='status']")
        ));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("profileTitle")
        ));

        WebElement buttonToAddExperience = driver.findElement(By.xpath("/html/body/div/div/div[1]/div[1]/div[2]/button[3]"));

        buttonToAddExperience.click();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.cssSelector("[role='status']")
        ));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("experienceFormTitle")
        ));
    }

    @Test
    void testPostingExperience() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        renderExperienceForm();

        WebElement title = driver.findElement(By.id("title"));
        WebElement description = driver.findElement(By.id("description"));
        WebElement rating = driver.findElement(By.id("rating"));
        WebElement date = driver.findElement(By.id("date"));
        WebElement location = driver.findElement(By.id("address"));
        WebElement city = driver.findElement(By.id("city"));
        WebElement country = driver.findElement(By.id("country"));

        WebElement documentation = driver.findElement(By.xpath("/html/body/div/div/form/div[1]/div[3]/div/label[3]"));
        WebElement submit = driver.findElement(By.xpath("/html/body/div/div/form/div[1]/div[7]/button"));

        title.sendKeys("Selenium test");
        description.sendKeys("This is an experience created by a Selenium test");
        date.sendKeys("01/13/2023");
        rating.sendKeys("5.3");
        location.sendKeys("Plaza de España, Moncloa-Aravaca, Madrid, Community of Madrid, Spain");
        city.sendKeys("Madrid");
        country.sendKeys("Spain");
        documentation.click();

        submit.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("/html/body/div/div/div/main/div/div[2]/h3")
        ));

        WebElement experienceTitle = driver.findElement(By.xpath("/html/body/div/div/div/main/div/div[2]/h3"));
        assertEquals("Selenium test", experienceTitle.getText());
    }

    @Test
    void testPostingExperienceWithMultimediaAndAutofill() throws URISyntaxException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        renderExperienceForm();

        WebElement title = driver.findElement(By.id("title"));
        WebElement description = driver.findElement(By.id("description"));
        WebElement rating = driver.findElement(By.id("rating"));
        WebElement date = driver.findElement(By.id("date"));
        WebElement location = driver.findElement(By.id("address"));
        WebElement documentation = driver.findElement(By.xpath("/html/body/div/div/form/div[1]/div[3]/div/label[3]"));
        WebElement multimedia = driver.findElement(By.id("multimedia"));
        WebElement submit = driver.findElement(By.xpath("/html/body/div/div/form/div[1]/div[7]/button"));
        Path imagePath = Paths.get(Objects.requireNonNull(getClass().getResource("/public/experienceExampleImage.jpg")).toURI());
        
        title.sendKeys("Selenium test");
        description.sendKeys("This is an experience created by a Selenium test");
        date.sendKeys("01/13/2023");
        rating.sendKeys("5.3");
        documentation.click();
        location.sendKeys("Calle de la Princesa");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("/html/body/div/div/form/div[1]/div[4]/div/ul/li[2]/button")
        ));
        driver.findElement(By.xpath("/html/body/div/div/form/div[1]/div[4]/div/ul/li[2]/button")).click();

        multimedia.sendKeys(imagePath.toAbsolutePath().toString());
        submit.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("/html/body/div/div/div/main/div/div[2]/h3")
        ));

        WebElement experienceTitle = driver.findElement(By.xpath("/html/body/div/div/div/main/div/div[2]/h3"));
        assertEquals("Selenium test", experienceTitle.getText());
    }
}
