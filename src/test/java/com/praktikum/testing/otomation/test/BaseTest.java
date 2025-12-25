package com.praktikum.testing.otomation.test; // Sesuaikan dengan lokasi folder Anda

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
// --- PERBAIKAN IMPORT (Pastikan mengarah ke folder utils yang benar) ---
import com.praktikum.testing.otomation.utils.ExtentReportManager;
import com.praktikum.testing.otomation.utils.ScreenshotUtil;
// -----------------------------------------------------------------------
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.lang.reflect.Method;
import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;
    protected static ExtentReports extent;
    protected ExtentTest test;

    @BeforeSuite
    public void setUpSuite() {
        extent = ExtentReportManager.getInstance();
    }

    @BeforeMethod
    public void setUp(Method method) {
        test = extent.createTest(method.getName());
        test.log(Status.INFO, "Memulai Test: " + method.getName());

        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--start-maximized");

        driver = new ChromeDriver(options);
        // Timeout diperpanjang untuk menghindari error jika internet lambat
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            // JIKA GAGAL: Log error & Ambil Screenshot
            test.log(Status.FAIL, "Test Gagal: " + result.getThrowable());

            String screenshotPath = ScreenshotUtil.captureScreenshot(driver, result.getName() + "_Fail");
            if (screenshotPath != null) {
                // Menggunakan Relative Path agar gambar muncul di HTML
                test.addScreenCaptureFromPath(screenshotPath);
            }

        } else if (result.getStatus() == ITestResult.SUCCESS) {
            // JIKA SUKSES: Log Pass & Ambil Screenshot (Sesuai request Anda)
            test.log(Status.PASS, "Test Berhasil");

            String screenshotPath = ScreenshotUtil.captureScreenshot(driver, result.getName() + "_Pass");
            if (screenshotPath != null) {
                test.addScreenCaptureFromPath(screenshotPath);
            }

        } else {
            test.log(Status.SKIP, "Test Dilewati");
        }

        // Tutup Browser
        if (driver != null) {
            driver.quit();
        }
    }

    @AfterSuite
    public void tearDownSuite() {
        // Generate Laporan HTML
        if (extent != null) {
            extent.flush();
        }
    }
}