package com.praktikum.testing.otomation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CheckoutPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // --- Locators (Modal Place Order) ---
    private By placeOrderBtn = By.xpath("//button[text()='Place Order']"); // Tombol di halaman Cart

    // Field Input Form
    private By nameField = By.id("name");
    private By countryField = By.id("country");
    private By cityField = By.id("city");
    private By cardField = By.id("card");
    private By monthField = By.id("month");
    private By yearField = By.id("year");

    // Tombol Purchase & Alert Sukses
    private By purchaseBtn = By.xpath("//button[text()='Purchase']");
    private By successMessage = By.xpath("//h2[contains(text(),'Thank you for your purchase!')]");
    private By okButton = By.xpath("//button[text()='OK']");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // --- Actions ---

    // 1. Klik tombol "Place Order" di halaman Cart
    public void clickPlaceOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(placeOrderBtn));
        driver.findElement(placeOrderBtn).click();
    }

    // 2. Mengisi Formulir Checkout Lengkap
    public void fillCheckoutForm(String name, String country, String city, String card, String month, String year) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameField)); // Tunggu modal muncul

        driver.findElement(nameField).sendKeys(name);
        driver.findElement(countryField).sendKeys(country);
        driver.findElement(cityField).sendKeys(city);
        driver.findElement(cardField).sendKeys(card);
        driver.findElement(monthField).sendKeys(month);
        driver.findElement(yearField).sendKeys(year);
    }

    // 3. Klik tombol Purchase
    public void clickPurchase() {
        driver.findElement(purchaseBtn).click();
    }

    // 4. Verifikasi Pesan Sukses Muncul
    public boolean isSuccessMessageDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage));
            return driver.findElement(successMessage).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // 5. Tutup Alert Sukses
    public void clickOK() {
        driver.findElement(okButton).click();
    }
}