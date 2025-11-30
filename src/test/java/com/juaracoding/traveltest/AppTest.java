package com.juaracoding.traveltest;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
// import com.juaracoding.traveltest.App;

public class AppTest {

    private WebDriver driver;

    @BeforeMethod
    public void openBrowserAndNavigateTo(String url) {

        if (driver == null) {
            /* System.setProperty("webdriver.chrome.driver", "path/to/chromedriver"); */
            driver = new ChromeDriver();
        }
        driver.get(url);
    }

    @Test
    @Parameters({
            "firstName",
            "lastName",
            "phone",
            "userName",
            "address1",
            "city",
            "state",
            "postalCode",
            "country",
            "email",
            "password",
            "confirmPassword"
    })

    public void registerUserTest(String firstName, String lastName, String phone, String userName,
            String address1, String city, String state, String postalCode, String country,
            String email, String password, String confirmPassword) throws InterruptedException {

        openBrowserAndNavigateTo("http://demo.guru99.com/test/newtours/register.php");

        App app = new App(driver);
        Thread.sleep(2000);
        app.Registrasi(firstName, lastName, phone, userName,
                address1, city, state,
                postalCode, country, email,
                password, confirmPassword);

    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}