package com.praktikum.testing.otomation.test;

import com.aventstack.extentreports.Status;
import com.praktikum.testing.otomation.pages.CheckoutPage;
import com.praktikum.testing.otomation.pages.HomePage;
import com.praktikum.testing.otomation.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

// PENTING: Tambahkan 'extends BaseTest'
public class CheckoutTest extends BaseTest {

    @Test
    public void testCheckoutFlow() throws InterruptedException {
        test.log(Status.INFO, "=== TEST START: End-to-End Checkout ===");

        driver.get("https://www.demoblaze.com/");

        // Inisialisasi Page Object
        LoginPage loginPage = new LoginPage(driver);
        HomePage homePage = new HomePage(driver);
        CheckoutPage checkoutPage = new CheckoutPage(driver);

        // STEP 1: Login
        loginPage.clickLoginMenu();
        loginPage.enterUsername("test_uas_rks_01");
        loginPage.enterPassword("password123");
        loginPage.clickLoginBtn();

        // Cek Login
        if(loginPage.isWelcomeTextDisplayed()){
            test.log(Status.INFO, "Login Berhasil");
        } else {
            test.log(Status.WARNING, "Login mungkin gagal atau lambat");
        }

        Thread.sleep(2000);

        // STEP 2: Add Product to Cart
        homePage.clickProduct();
        homePage.clickAddToCart();
        homePage.acceptAlert();
        test.log(Status.INFO, "Produk ditambahkan ke Cart");

        homePage.goToCart();

        // STEP 3: Checkout Process
        checkoutPage.clickPlaceOrder();
        test.log(Status.INFO, "Membuka form Place Order");

        // Isi form
        checkoutPage.fillCheckoutForm("Raychan", "Indonesia", "Jakarta", "123456789", "12", "2025");
        test.log(Status.INFO, "Formulir diisi");

        checkoutPage.clickPurchase();

        // STEP 4: Validasi
        boolean isSuccess = checkoutPage.isSuccessMessageDisplayed();

        if (isSuccess) {
            test.log(Status.PASS, "Transaksi Berhasil! Pop-up muncul.");
        } else {
            test.log(Status.FAIL, "Transaksi Gagal");
        }

        Assert.assertTrue(isSuccess, "Checkout Gagal! Pesan sukses tidak muncul.");

        checkoutPage.clickOK();
    }
}