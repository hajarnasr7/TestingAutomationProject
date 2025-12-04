package com.swaglabs.Driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverManger {
    public static WebDriver getbrowser(String browserName){
        switch (browserName.toLowerCase()){
            case "chrome":
                return new ChromeDriver();
            case "firefox":
                return new FirefoxDriver();
            default:
                return new EdgeDriver();
        }
    }
}
