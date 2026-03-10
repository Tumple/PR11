package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class FormAuthenticationTest {
    @Test
    public void testChrome() {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/login");
        driver.manage().window().maximize();
        System.out.println("Chrome открыт: " + driver.getTitle());
        try { Thread.sleep(10000); } catch (InterruptedException e) {}  // 10 сек на просмотр
        driver.quit();
    }
}
