
package com.juaracoding.traveltest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class App {
    private WebDriver driver;
    private By firstname = By.name("firstName");
    private By lastname = By.name("lastName");
    private By phone = By.name("phone");
    private By email = By.name("userName");
    private By address = By.name("address1");
    private By city = By.name("city");
    private By state_province = By.name("state");
    private By postalCode = By.name("postalCode");
    private By country = By.name("country");
    private By username = By.name("email");
    private By password = By.name("password");
    private By confirmPass = By.name("confirmPassword");
    private By submit = By.name("submit");

    public App(WebDriver driver) {
        this.driver = driver;
    }

    public void Registrasi(String firstnameValue, String lastnameValue, String phoneValue, String emailValue,
            String addressValue, String cityValue, String state_provinceValue,
            String postalCodeValue, String countryValue, String usernameValue,
            String passwordValue, String confirmPassValue) {

        driver.findElement(firstname).sendKeys(firstnameValue);
        driver.findElement(lastname).sendKeys(lastnameValue);
        driver.findElement(phone).sendKeys(phoneValue);
        driver.findElement(email).sendKeys(emailValue);
        driver.findElement(address).sendKeys(addressValue);
        driver.findElement(city).sendKeys(cityValue);
        driver.findElement(state_province).sendKeys(state_provinceValue);
        driver.findElement(postalCode).sendKeys(postalCodeValue);
        // --- 2. Mengatasi Dropdown Negara ---
        Select selectCountry = new Select(driver.findElement(country));
        selectCountry.selectByVisibleText(countryValue);
        driver.findElement(username).sendKeys(usernameValue);
        driver.findElement(password).sendKeys(passwordValue);
        driver.findElement(confirmPass).sendKeys(confirmPassValue);
        driver.findElement(submit).click();

    }
}
