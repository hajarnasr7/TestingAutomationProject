package com.swaglabs.utilts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class waits {
    // wait for element to be present - visable - clickable
    private waits() {

    }
    // present
    public static WebElement waitForElementPresent(WebDriver driver, By locator) {
       return new WebDriverWait(driver, Duration.ofSeconds(10)).
                until(driver1 -> driver1.findElement(locator));

    }

    // visable
    public static WebElement waitForElementvisable(WebDriver driver, By locator) {
        return new WebDriverWait(driver,Duration.ofSeconds(10)).
                until(driver1 ->
                {
                    WebElement element = waitForElementPresent(driver, locator);
                    return element.isDisplayed() ? element : null;
                }
                );
    }
     // clickable
     public static WebElement waitForElementclickable(WebDriver driver, By locator) {
        return new WebDriverWait(driver,Duration.ofSeconds(10)).
                until(driver1 ->
                {
                    WebElement element = waitForElementvisable(driver, locator);
                    return element.isEnabled() ? element : null;
                }
                );
     }

     }
