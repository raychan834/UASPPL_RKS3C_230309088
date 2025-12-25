package com.praktikum.testing.otomation.test;

import com.aventstack.extentreports.Status;
import com.praktikum.testing.otomation.pages.CheckoutPage;
import com.praktikum.testing.otomation.pages.HomePage;
import com.praktikum.testing.otomation.pages.LoginPage;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class NegativeTest extends BaseTest {

    // Skenario 1: Login dengan Password Salah
    @Test
    public void testLoginInvalidPassword() {
        test.log(Status.INFO, "=== TEST START: Login dengan Password Salah ===");

        driver.get("https://www.demoblaze.com/");
        LoginPage loginPage = new LoginPage(driver);

        // 1. Buka Modal Login
        loginPage.clickLoginMenu();

        // 2. Input Username Benar tapi Password SALAH
        loginPage.enterUsername("test_uas_rks_01"); // Gunakan user yang ada
        loginPage.enterPassword("passwordSALAH123");
        loginPage.clickLoginBtn();
        test.log(Status.INFO, "Input credentials salah & klik Login");

        // 3. Verifikasi Alert Muncul
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            String alertText = alert.getText();

            test.log(Status.INFO, "Alert muncul: " + alertText);

            // Validasi Pesan Alert
            Assert.assertTrue(alertText.contains("Wrong password"), "Pesan alert tidak sesuai!");

            alert.accept(); // Tutup alert
            test.log(Status.PASS, "Sistem berhasil menolak login invalid");

        } catch (Exception e) {
            test.log(Status.FAIL, "Alert error tidak muncul! " + e.getMessage());
            Assert.fail("Alert error tidak muncul");
        }
    }

    // Skenario 2: Checkout Tanpa Mengisi Form
    @Test
    public void testCheckoutEmptyFields() throws InterruptedException {
        test.log(Status.INFO, "=== TEST START: Checkout Tanpa Isi Data ===");

        driver.get("https://www.demoblaze.com/");
        HomePage homePage = new HomePage(driver);
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        // Pre-condition: Perlu Login dulu & Add to Cart
        // (Kita lakukan cepat saja)
        loginPage.clickLoginMenu();
        loginPage.enterUsername("test_uas_rks_01");
        loginPage.enterPassword("password123");
        loginPage.clickLoginBtn();
        Thread.sleep(2000);

        homePage.clickProduct();
        homePage.clickAddToCart();
        homePage.acceptAlert();
        homePage.goToCart();

        // 1. Buka Form Place Order
        checkoutPage.clickPlaceOrder();
        test.log(Status.INFO, "Form Place Order terbuka");

        // 2. LANGSUNG KLIK PURCHASE (Tanpa isi Nama/CC)
        checkoutPage.clickPurchase();
        test.log(Status.INFO, "Klik tombol Purchase tanpa isi data");

        // 3. Verifikasi Alert Validasi
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            String alertText = alert.getText();

            test.log(Status.INFO, "Alert muncul: " + alertText);

            // Validasi Pesan Alert
            Assert.assertTrue(alertText.contains("Please fill out Name and Creditcard"),
                    "Validasi form gagal!");

            alert.accept();
            test.log(Status.PASS, "Sistem berhasil mencegah checkout kosong");

        } catch (Exception e) {
            test.log(Status.FAIL, "Alert validasi tidak muncul! " + e.getMessage());
            Assert.fail("Alert validasi tidak muncul");
        }

        // Tutup modal agar tidak mengganggu test lain
        driver.navigate().refresh();
    }
}