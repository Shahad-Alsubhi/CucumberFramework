package pages;

import org.junit.Assert;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

public class SignInClarusways {

    public  SignInClarusways(){
        PageFactory.initElements(Driver.getDriver(), this);

    }

    @FindBy(id="username")
    public WebElement username;

    @FindBy(id="password")
    public WebElement password;

    @FindBy(xpath="//input[@value='Sign In']")
    public WebElement signIn;


    public void enterUsername(String name){
        username.clear();
        username.sendKeys(name);
    }


    public void enterPassword(String pass){
        password.clear();
        password.sendKeys(pass);
    }

    public void clickLogin(){
        signIn.click();
    }

    public void verifyErrorMessage(String message){

        try {
            Driver.getDriver().switchTo().alert();
            Assert.assertTrue(Driver.getDriver().switchTo().alert().getText().contains(message));
            Driver.getDriver().switchTo().alert().accept();
        } catch (NoAlertPresentException e) {
        }
        if(password.getDomProperty("value").isEmpty()){
            System.out.println(password.getDomProperty("value")+ password.getAttribute("validationMessage")+message);
            Assert.assertTrue(password.getAttribute("validationMessage").contains(message));
        } else if (username.getDomProperty("value").isEmpty()){
            System.out.println(username.getDomProperty("value")+ username.getAttribute("validationMessage"));
            Assert.assertTrue(username.getAttribute("validationMessage").contains(message));
        }
    }


}
