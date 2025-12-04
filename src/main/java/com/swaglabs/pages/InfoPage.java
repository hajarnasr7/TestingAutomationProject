package com.swaglabs.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.swaglabs.utilts.elementActons;

public class InfoPage {
    private final By fristName = By.id("first-name");
    private final By lastName = By.id("last-name");
    private final By postalCode = By.id("postal-code");
    private final By continueButton = By.id("continue");

    private WebDriver driver;

    public InfoPage(WebDriver driver){
        this.driver = driver;
    }

    public  InfoPage fillInformationFrom(String fristName, String lastName, String postalCode){
        elementActons.sendData(driver,this.fristName,fristName);
        elementActons.sendData(driver,this.lastName,lastName);
        elementActons.sendData(driver,this.postalCode,postalCode);
        return this;
    }

    public OverviewPaage clickOontinueButton() {
        elementActons.clickElement(driver, continueButton);
        return new OverviewPaage(driver);
    }

    public void assertInformationPage(String fristName, String lastName, String postalCode){
        if (!elementActons.getTextFromInput(driver, this.fristName).equals(fristName) ||
                !elementActons.getTextFromInput(driver, this.lastName).equals(lastName)   ||
                !elementActons.getTextFromInput(driver, this.postalCode).equals(postalCode)) {

            System.out.println("Data mismatch");

        } else {
            System.out.println("Data match");
        }

    }
}
