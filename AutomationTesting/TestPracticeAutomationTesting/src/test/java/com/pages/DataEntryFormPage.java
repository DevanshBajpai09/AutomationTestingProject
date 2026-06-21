package com.pages;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DataEntryFormPage {

    WebDriver driver;

    public DataEntryFormPage(WebDriver driver) {
        this.driver = driver;
    }

    @FindBy(id = "name")
    WebElement txtName;

    @FindBy(id = "email")
    WebElement txtEmail;

    @FindBy(id = "phone")
    WebElement txtPhone;

    @FindBy(tagName = "textarea")
    WebElement txtAddress;

    // Gender
    @FindBy(id = "male")
    WebElement male;

    @FindBy(id = "female")
    WebElement female;

    // Days
    @FindBy(id = "sunday")
    WebElement sunday;

    @FindBy(id = "monday")
    WebElement monday;

    @FindBy(id = "tuesday")
    WebElement tuesday;

    @FindBy(id = "wednesday")
    WebElement wednesday;

    @FindBy(id = "thursday")
    WebElement thursday;

    @FindBy(id = "friday")
    WebElement friday;

    @FindBy(id = "saturday")
    WebElement saturday;

    // Dropdowns
    @FindBy(id = "country")
    WebElement countryDropdown;

    @FindBy(id = "colors")
    WebElement colorsDropdown;

    @FindBy(id = "animals")
    WebElement animalsDropdown;

    // Date Pickers
    @FindBy(id = "datepicker")
    WebElement datePicker1Field;

    @FindBy(id = "txtDate")
    WebElement datePicker2Field;

    @FindBy(id = "start-date")
    WebElement startDateField;

    @FindBy(id = "end-date")
    WebElement endDateField;

    // Submit
    @FindBy(xpath = "//button[@class='submit-btn']")
    WebElement submit;

    public void DataEntryForm(String name,
                              String email,
                              String phone,
                              String address,
                              String gender,
                              String day,
                              String country,
                              String color,
                              String animal,
                              String datePicker1,
                              String datePicker2,
                              String startDate,
                              String endDate) {

        txtName.sendKeys(name);
        txtEmail.sendKeys(email);
        txtPhone.sendKeys(phone);
        txtAddress.sendKeys(address);

        // Gender
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        if (gender.equalsIgnoreCase("Male")) {

            wait.until(ExpectedConditions.elementToBeClickable(male));
            male.click();

        } else if (gender.equalsIgnoreCase("Female")) {

            wait.until(ExpectedConditions.elementToBeClickable(female));
            female.click();
        }

        // Day
        if (day.equalsIgnoreCase("Sunday")) {
            sunday.click();
        } else if (day.equalsIgnoreCase("Monday")) {
            monday.click();
        } else if (day.equalsIgnoreCase("Tuesday")) {
            tuesday.click();
        } else if (day.equalsIgnoreCase("Wednesday")) {
            wednesday.click();
        } else if (day.equalsIgnoreCase("Thursday")) {
            thursday.click();
        } else if (day.equalsIgnoreCase("Friday")) {
            friday.click();
        } else if (day.equalsIgnoreCase("Saturday")) {
            saturday.click();
        }

        // Country Dropdown
        Select countrySelect = new Select(countryDropdown);
        countrySelect.selectByVisibleText(country);

        // Colors Dropdown/List
        Select colorSelect = new Select(colorsDropdown);
        colorSelect.selectByVisibleText(color);

        // Animals Dropdown/List
        Select animalSelect = new Select(animalsDropdown);
        animalSelect.selectByVisibleText(animal);

        // Date Pickers
        datePicker1Field.sendKeys(datePicker1);
        datePicker2Field.sendKeys(datePicker2);
        startDateField.sendKeys(startDate);
        endDateField.sendKeys(endDate);

        // Submit
        
       

        wait.until(ExpectedConditions.elementToBeClickable(submit));

        ((JavascriptExecutor)driver)
                .executeScript("arguments[0].click();", submit);
    }
}