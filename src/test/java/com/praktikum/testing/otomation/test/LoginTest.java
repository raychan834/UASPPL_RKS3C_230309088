package com.praktikum.testing.otomation.test;

import com.aventstack.extentreports.Status;
import com.praktikum.testing.otomation.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

// PENTING: Tambahkan 'extends BaseTest'
public class LoginTest extends BaseTest {

    @Test
    public void testValidLogin() {
        // Log ke laporan HTML
        test.log(Status.INFO, "=== TEST START: Valid Login ===");

        // Driver sudah disiapkan oleh BaseTest, langsung pakai
        driver.get("https://www.demoblaze.com/");
        LoginPage loginPage = new LoginPage(driver);

        // 1. Klik menu Login
        loginPage.clickLoginMenu();
        test.log(Status.INFO, "Klik menu Login");

        // 2. Masukkan Data
        loginPage.enterUsername("test_uas_rks_01"); // Sesuaikan akun Anda
        loginPage.enterPassword("password123");
        test.log(Status.INFO, "Input Username dan Password");

        // 3. Klik tombol Login
        loginPage.clickLoginBtn();
        test.log(Status.INFO, "Klik tombol Login");

        // 4. Validasi Login Sukses
        boolean isSuccess = loginPage.isWelcomeTextDisplayed();

        if (isSuccess) {
            test.log(Status.PASS, "Login Berhasil: Teks Welcome muncul");
        } else {
            test.log(Status.FAIL, "Login Gagal: Teks Welcome tidak muncul");
        }

        // Assertion Wajib
        Assert.assertTrue(isSuccess, "Login Gagal! Teks Welcome tidak muncul.");
    }
}