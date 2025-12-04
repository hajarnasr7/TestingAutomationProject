package com.swaglabs.pages;

import com.swaglabs.utilts.BrowserActions;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.WebDriver;
import com.swaglabs.utilts.elementActons;
import org.testng.Assert;
import com.swaglabs.utilts.elementActons;

import javax.print.DocFlavor;


public class LoginPage {
    private final WebDriver driver;
    private final By username = By.id("user-name");
    private final By password = By.id("password");
    private final By loginbutton = By.id("login-button");

    public LoginPage(WebDriver driver) {

        this.driver = driver;
    }

    public String getErrorMassage () {
        return elementActons.getText(driver,By.cssSelector("[data-test='error']"));
    }

    public void navigateToLoginPage (){
        BrowserActions.NavigateToUrl(driver,"https://www.saucedemo.com/");
    }

    public LoginPage AssertSuccessForLogin () {
        Assert.assertEquals(driver.getCurrentUrl(),"https://www.saucedemo.com/inventory.html");
        return this;
    }

    public LoginPage AssertUnsuccessForLogin () {
        Assert.assertEquals(getErrorMassage(),"Epic sadface: Username and password do not match any user in this service");
        return this;
    }



        public LoginPage enterUserName (String username){

       elementActons.sendData(driver,this.username,username);
       return this;
    }
    public LoginPage enterPassword (String password){

        elementActons.sendData(driver,this.password,password);
        return this;
    }
    public LoginPage clickButton (){

        elementActons.clickElement(driver,loginbutton);
        return this;
    }

}
