package com.swaglabs.pages;

import com.swaglabs.utilts.BrowserActions;
import org.openqa.selenium.Beta;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.locators.RelativeLocator;
import com.swaglabs.utilts.elementActons;

public class HomePage {

    private WebDriver driver;

    public HomePage(WebDriver driver){
        this.driver = driver;
    }

    private final By cartIcon = By.cssSelector("[data-test= 'shopping-cart-link']");

    public HomePage navigateToHomePage (){
        BrowserActions.NavigateToUrl(driver,"https://www.saucedemo.com/inventory.html");
        return this;
    }

    public HomePage addItemoCart(String productName){
        By addToCartButton = RelativeLocator.with(By.tagName("button")).below(By.xpath("//div[.='" + productName+ "']"));
        elementActons.clickElement(driver, addToCartButton);
        return this;
    }

    public HomePage assertAddToCart (String productName){
        By addToCartButton = RelativeLocator.with(By.tagName("button")).below(By.xpath("//div[.='" + productName+ "']"));
        String actualValue = elementActons.getText(driver, addToCartButton);
        if (!actualValue.equals("Remove")) {
            System.out.println("Item not added");
        } else {
            System.out.println("Item added successfully");
        }
        return this;
    }

    public CartPage clickCartItem() {
        elementActons.clickElement(driver,cartIcon);
        return new CartPage(driver);
    }

}
