package com.swaglabs.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.swaglabs.utilts.elementActons;

public class ConfirmationPage {
    private final By confirmationMassage = By.cssSelector(".complete-header");

   private WebDriver driver;

   public ConfirmationPage(WebDriver driver){
       this.driver = driver;
   }

   public String getConfirmationMassage() {
       return elementActons.getText(driver, confirmationMassage);
   }

   public void assertConfirmationMassage(String expextedMassage){
       String actualMassage = getConfirmationMassage();
       if (!expextedMassage.equals(actualMassage)) {
           System.out.println("Mismatch: expected \"" + expextedMassage + "\", but got \"" + actualMassage + "\"");
       } else {
           System.out.println("Match: confirmation message is correct!");
       }
       }
   }

