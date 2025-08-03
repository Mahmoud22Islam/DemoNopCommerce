package Utilities;

import io.qameta.allure.Allure;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;

public class Utility {
    private static final String SCREENSHOTS_PATH = "test-outputs/screenshots/";
    /**
     * Utility function for finding, clicking on element after waiting to be clickable
     * @param driver
     * @param locator
     */


    public static void clickOnButton(WebDriver driver, By locator){
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(locator));
        driver.findElement(locator).click();
    }
    public static void fillData(WebDriver driver, By locator, String text){
       new WebDriverWait(driver, Duration.ofSeconds(5))
               .until(ExpectedConditions.visibilityOfElementLocated(locator));
        driver.findElement(locator).sendKeys(text);
    }

    //function to scroll to an element using js
    /*public void scrollToElementJS(By locator) {
        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript(""" 
                        arguments[0].scrollIntoView({behaviour:"auto",block:"center",inline:"center"});""", findElement(locator));
    }*/

    public static void takeScreenshot(WebDriver driver, String screenshotName) throws IOException {
        File screenSrc = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        File screenDest = new File(SCREENSHOTS_PATH+screenshotName+".Png");
        FileUtils.copyFile(screenSrc, screenDest);
        Allure.addAttachment(screenshotName, Files.newInputStream(Path.of(screenDest.getPath())));
    }
}
