package com.swaglabs.utilts;

import com.swaglabs.utilts.scrolling;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class elementActons {
    private elementActons() {
    }
    public static void sendData(WebDriver driver, By locator, String data){
        waits.waitForElementvisable(driver, locator);
        scrolling.scrollToElement(driver, locator);
        driver.findElement(locator).sendKeys(data);
    }

    public static void clickElement(WebDriver driver, By locator){
        waits.waitForElementclickable(driver, locator);
        scrolling.scrollToElement(driver, locator);
        driver.findElement(locator).click();
    }

    public static String getText(WebDriver driver, By locator){
        waits.waitForElementvisable(driver,locator);
        scrolling.scrollToElement(driver,locator);
        return driver.findElement(locator).getText();
    }

    public static WebElement findElement(WebDriver driver, By locator) {
        return driver.findElement(locator);
    }

    public static String getTextFromInput(WebDriver driver,By locator){
        waits.waitForElementvisable(driver,locator);
        scrolling.scrollToElement(driver,locator);
        return findElement(driver,locator).getDomAttribute("value");
    }
}

