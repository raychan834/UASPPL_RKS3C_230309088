package com.praktikum.testing.otomation.test;

import com.aventstack.extentreports.Status;
import com.praktikum.testing.otomation.pages.HomePage;
import com.praktikum.testing.otomation.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    private LoginPage loginPage;
    private HomePage homePage;

    @BeforeMethod
    public void loginDulu() {
        try {
            driver.get("https://www.demoblaze.com/");
            test.log(Status.INFO, "Membuka website Demoblaze");

            loginPage = new LoginPage(driver);
            homePage = new HomePage(driver);

            loginPage.clickLoginMenu();
            loginPage.enterUsername("test_uas_rks_01");
            loginPage.enterPassword("password123");
            loginPage.clickLoginBtn();

            if(loginPage.isWelcomeTextDisplayed()){
                test.log(Status.PASS, "Login Berhasil");
            }
        } catch (Exception e) {
            test.log(Status.WARNING, "Login terkendala: " + e.getMessage());
        }
    }

    @Test
    public void testAddToCart() throws InterruptedException {
        test.log(Status.INFO, "Step 1: Memilih Produk");
        Thread.sleep(2000);
        homePage.clickProduct();

        test.log(Status.INFO, "Step 2: Klik Add to Cart");
        homePage.clickAddToCart();

        homePage.acceptAlert();
        test.log(Status.INFO, "Alert diterima");

        homePage.goToCart();

        String currentUrl = driver.getCurrentUrl();

        // Validasi
        if (currentUrl.contains("cart.html")) {
            test.log(Status.PASS, "Validasi Halaman Cart Berhasil");
        } else {
            test.log(Status.FAIL, "Gagal masuk halaman Cart");
        }

        Assert.assertTrue(currentUrl.contains("cart.html"), "Gagal masuk halaman Cart");
        // Screenshot otomatis diambil oleh BaseTest setelah ini
    }
}