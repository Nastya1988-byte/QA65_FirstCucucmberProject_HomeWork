package com.ilcarro.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.Instant;

public class CarWorkPage extends BasePage {
    public CarWorkPage(WebDriver driver) {
        super(driver);
    }

    public CarWorkPage selectCity(String name) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement cityInput = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='city']")));

        type(cityInput, name);
        cityInput.sendKeys(Keys.ARROW_DOWN);
        cityInput.sendKeys(Keys.ENTER);
        return this;
    }

    @FindBy(css = "input[name='manufacture']")
    WebElement make;

    public CarWorkPage typeMake(String str) {
        type(make, str);
        return this;
    }

    @FindBy(css = "input[name='model']")
    WebElement modelField;

    public CarWorkPage typeModel(String model) {
        type(modelField, model);
        return this;
    }

    @FindBy(css = "input[name='year']")
    WebElement yearField;

    public CarWorkPage typeYear(String year) {
        type(yearField, year);
        return this;
    }

    @FindBy(css = "select[name='fuel']")
    WebElement fuelField;

    public CarWorkPage selectFuel(String fuel) {
        Select select = new Select(fuelField);
        select.selectByVisibleText(fuel);
        return this;
    }

    @FindBy(css = "input[name='seats']")
    WebElement seatsField;

    public CarWorkPage typeSeats(String seats) {
        type(seatsField, seats);
        return this;
    }

    @FindBy(css = "input[name='carClass']")
    WebElement classField;

    public CarWorkPage typeCarClass(String carClass) {
        type(classField, carClass);
        return null;
    }

    @FindBy(css = "input[name='serialNumber']")
    WebElement registration;

    public CarWorkPage typeRegistrationNumber(String number) {
        type(registration, number);
        return this;
    }

    @FindBy(css = "input[name='pricePerDay']")
    WebElement priceField;

    public CarWorkPage typePrice(String price) {
        type(priceField, price);
        return this;
    }

    @FindBy(css = "button[type='submit']")
    WebElement submit;

    public CarWorkPage clickOnSubmitButton() {
        submit.click();
        return this;
    }
}
