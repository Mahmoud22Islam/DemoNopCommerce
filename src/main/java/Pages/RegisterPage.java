package Pages;

import Utilities.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage {
    private final WebDriver driver;
    public RegisterPage(WebDriver driver){
        this.driver = driver;
    }
    private final By selectGender = By.id("gender-male");
    private final By inputFirstName = By.id("FirstName");
    private final By inputLastName = By.id("LastName");
    private final By inputEmail = By.id("Email");
    private final By inputCompanyName = By.id("Company");
    private final By inputPassword = By.id("Password");
    private final By inputConfirmPassword = By.id("ConfirmPassword");
    private final By registerbtn = By.id("register-button");


    public RegisterPage selectTheGender(){
        driver.findElement(selectGender).click();
        return this;
    }
    public RegisterPage enterFirstName(String firstName){
        Utility.fillData(driver, inputFirstName, firstName);
        return this;
    }
    public RegisterPage enterLastName(String lastName){
        Utility.fillData(driver, inputLastName, lastName);
        return this;
    }
    public RegisterPage enterEmail(String email){
        Utility.fillData(driver, inputEmail, email);
        return this;
    }
    public RegisterPage enterCompanyName(String company){
        Utility.fillData(driver, inputCompanyName,company);
        return this;
    }
    public RegisterPage enterPassword(String password){
        Utility.fillData(driver, inputPassword, password);
        return this;
    }
    public RegisterPage enterConfirmPassword(String confirmPassword){
        Utility.fillData(driver, inputConfirmPassword, confirmPassword);
        return this;
    }
    public void clickOnRegisterButton(){
        Utility.clickOnButton(driver, registerbtn);
    }






}
