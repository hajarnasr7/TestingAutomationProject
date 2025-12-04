package com.swaglabs.tests;

import com.swaglabs.Driver.DriverManger;

import com.swaglabs.pages.CartPage;
import com.swaglabs.pages.HomePage;
import com.swaglabs.pages.InfoPage;
import com.swaglabs.pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

public class E2ETest {
    private WebDriver driver;

    @Test
    private void successfullogin (){
        new LoginPage(driver).enterUserName("standard_user")
                .enterPassword("secret_sauce")
                .clickButton()
                .AssertSuccessForLogin();
    }

    @Test(dependsOnMethods = "successfullogin")
    private void addingProducrToCart(){
        new HomePage(driver).addItemoCart("Sauce Labs Backpack")
                .assertAddToCart("Sauce Labs Backpack");

    }


    @Test(dependsOnMethods = "addingProducrToCart")
    public void checkoutProduct() {
        new HomePage(driver).clickCartItem()
                .assertProductDetails("Sauce Labs Backpack", "$29.99");
    }

    @Test(dependsOnMethods = "checkoutProduct" )
    public void fillInformationForm(){
        new CartPage(driver).ClickCheckoutButton()
                .fillInformationFrom("Hajar","Nasr","1234")
                .assertInformationPage("Hajar","Nasr","1234");
        }

    @Test(dependsOnMethods = "fillInformationForm")
    public void finishCheckout() {
        new InfoPage(driver)
                .clickOontinueButton()
                .ClickOnFinishButton()
                .assertConfirmationMassage("Thank you for your order!");
    }


    @BeforeClass
    public void SetUp() {
        driver = DriverManger.getbrowser("chrome");
        new LoginPage(driver).navigateToLoginPage();
    }

    @AfterClass
    public void tearDown (){
        driver.quit();
    }
}
