package com.ilcarro.stepDefinitions;

import com.ilcarro.pages.CarWorkPage;
import com.ilcarro.pages.HomePage;
import com.ilcarro.pages.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

import static com.ilcarro.pages.BasePage.driver;

public class CarWorkSteps {

    @And("User button Ok click")
    public void button_Ok_click(){
        new LoginPage(driver).clickOnOkMessegeButton();
    }

    @And("User click on Let car work link")
    public void click_on_Let_car_work_link() {
        new HomePage(driver).clickOnLetCarWorkLink();
    }

    @And("User select City")
    public void select_City() {
        new CarWorkPage(driver).selectCity("Ashdod");
    }

    @And("User type car details Make")
    public void type_car_details_Make() {
        new CarWorkPage(driver).typeMake("Friend");
    }

    @And("User type car details Model")
    public void type_car_details_Model() {
        new CarWorkPage(driver).typeModel("BMW");
    }

    @And("User type car details Year")
    public void type_car_details_Year() {
        new CarWorkPage(driver).typeYear("1988");
    }

    @And("User type car details Fuel")
    public void type_car_details_Fuel() {
        new CarWorkPage(driver).selectFuel("Petrol");
    }

    @And("User select Seats")
    public void select_Seats() {
        new CarWorkPage(driver).typeSeats("5");
    }

    @And("User type car details Car class")
    public void type_car_details_Car_class() {
        new CarWorkPage(driver).typeCarClass("3");
    }

    String generateNumber = "12235656QWC#12358" + System.currentTimeMillis();

    @And("User type car details Car registration number")
    public void type_car_details_Car_registration_number() {
        new CarWorkPage(driver).typeRegistrationNumber(generateNumber);
    }

    @And("User type car details Price")
    public void type_car_details_Price() {
        new CarWorkPage(driver).typePrice("650");
    }

    @Then("User clicks on Submit button")
    public void clicks_on_Submit_button() {
        new CarWorkPage(driver).clickOnSubmitButton();
    }

}
