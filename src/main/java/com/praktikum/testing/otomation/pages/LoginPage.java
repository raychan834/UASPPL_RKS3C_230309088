package com.praktikum.testing.otomation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

// Mengimplementasikan Page Object Model sesuai Modul Hal 38
public class LoginPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // --- Locators (Khusus Demoblaze) ---
    private By loginMenuLink = By.id("login2"); // Menu "Log in" di navbar
    private By usernameField = By.id("loginusername"); // Input username di modal
    private By passwordField = By.id("loginpassword"); // Input password di modal
    // Tombol Log in di dalam modal (menggunakan onclick attribute biar spesifik)
    private By loginButton = By.xpath("//button[@onclick='logIn()']");
    private By welcomeText = By.id("nameofuser"); // Teks "Welcome [user]"

    // --- Constructor ---
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // --- Page Actions ---

    // 1. Buka Modal Login
    public void clickLoginMenu() {
        driver.findElement(loginMenuLink).click();
    }

    // 2. Input Username (Tunggu elemen muncul dulu - Explicit Wait)
    public void enterUsername(String username) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField));
        driver.findElement(usernameField).clear();
        driver.findElement(usernameField).sendKeys(username);
    }

    // 3. Input Password
    public void enterPassword(String password) {
        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(password);
    }

    // 4. Klik Tombol Login
    public void clickLoginBtn() {
        driver.findElement(loginButton).click();
    }

    // --- Verifications ---

    // Cek apakah teks "Welcome..." muncul (Tanda login sukses)
    public boolean isWelcomeTextDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(welcomeText));
            return driver.findElement(welcomeText).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}