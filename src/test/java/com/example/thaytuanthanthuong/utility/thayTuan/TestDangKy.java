package com.example.thaytuanthanthuong.utility.thayTuan;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest; // testng
import org.testng.annotations.Test;

public class TestDangKy {
    WebDriver driver;
    @BeforeTest
    public void beforeTest() {
//        System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
        driver = new ChromeDriver();
    }

    @Test
    public void dangKyTest() {
        driver.get("https://hoctotlamhay.vn/register");
    }

    @AfterTest
    public void tearDown() {
        driver.quit(); // tat toan bo
//        driver.close(); // tat 1 task duy nhat
    }
}

//Test selenium hôm thi bọn e có được dùng web của thầy để test không. Hay phải test giống trong đề
//có được chuẩn bị sẵn cái word flow
