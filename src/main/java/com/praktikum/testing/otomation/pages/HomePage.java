package com.praktikum.testing.otomation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class HomePage {
    private WebDriver driver;
    private WebDriverWait wait;

    // --- Locators ---
    // Link produk "Samsung galaxy s6" (Bisa diganti produk lain)
    private By productLink = By.linkText("Samsung galaxy s6");
    // Tombol "Add to cart" di halaman detail produk
    private By addToCartBtn = By.xpath("//a[normalize-space()='Add to cart']");
    // Menu Cart di navbar
    private By cartMenu = By.id("cartur");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // --- Actions ---

    // 1. Pilih Produk
    public void clickProduct() {
        wait.until(ExpectedConditions.elementToBeClickable(productLink));
        driver.findElement(productLink).click();
    }

    // 2. Klik Add to Cart
    public void clickAddToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn));
        driver.findElement(addToCartBtn).click();
    }

    // 3. Handle Browser Alert ("Product added")
    public void acceptAlert() {
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();
    }

    // 4. Masuk ke Menu Cart
    public void goToCart() {
        driver.findElement(cartMenu).click();
    }
}