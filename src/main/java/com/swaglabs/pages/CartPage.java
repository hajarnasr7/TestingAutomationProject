package com.swaglabs.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.swaglabs.utilts.elementActons;

public class CartPage {
    private final By productName = By.cssSelector(".inventory_item_name");
    private final By productPrice = By.cssSelector(".inventory_item_price");
    private final By checkoutButton = By.cssSelector(".checkout_button");

    private WebDriver driver;

    public CartPage(WebDriver driver){
        this.driver = driver;
    }

    public String getproductName () {
        return elementActons.getText(driver, productName);
    }

    public String getproductPrice () {
        return elementActons.getText(driver, productPrice);
    }

    public InfoPage ClickCheckoutButton () {
        elementActons.clickElement(driver, checkoutButton);
        return new InfoPage(driver);
    }

    public CartPage assertProductDetails(String productName, String productPrice) {
        String actualProductName = getproductName();
        String actualProductPrice = getproductPrice();
        if (!actualProductName.equals(productName) ||
                !actualProductPrice.equals("productPrice")) {

            System.out.println("product mismatch");

        } else {

            System.out.println("product match");
        }
        return this;

    }

}

