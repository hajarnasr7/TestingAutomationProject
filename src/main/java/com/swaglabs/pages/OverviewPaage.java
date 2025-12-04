package com.swaglabs.pages;

import com.swaglabs.utilts.elementActons;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OverviewPaage {

    private WebDriver driver;

    private final By finishButton = By.id("finish");

    public OverviewPaage(WebDriver driver){
        this.driver = driver;
    }

    public ConfirmationPage ClickOnFinishButton(){
        elementActons.clickElement(driver, finishButton);
        return new ConfirmationPage(driver);
    }


}
