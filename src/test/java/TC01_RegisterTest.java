import Pages.RegisterPage;
import Utilities.DataUtil;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;
import java.time.Duration;

public class TC01_RegisterTest {
    private WebDriver driver;
    RegisterPage registerPage;
    @BeforeMethod
    public void setupDriver() throws IOException {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get(DataUtil.getPropertyValue("environments", "REGISTER_URL"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @Test
    public void validRegister(){
        new RegisterPage(driver).selectTheGender()
                .enterFirstName("Mahmoud")
                .enterLastName("Islam")
                .enterEmail("mahmoud@test.com")
                .enterCompanyName("Shift")
                .enterPassword("Mood@789")
                .enterConfirmPassword("Mood@789")
                .clickOnRegisterButton();
    }

   /*@AfterMethod
    public void tearDown(){
        driver.quit();
    }*/
}
