package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

public class CharacterValidation {


    public CharacterValidation(){
        PageFactory.initElements(Driver.getDriver(),this);

    }


    @FindBy(name="characters")
    WebElement input;

    @FindBy(name="validation_message")
    WebElement validationMessage;

    @FindBy(name="validate")
    WebElement validationBtn;

    public void enterValue(String value){
        input.clear();
        input.sendKeys(value);
    }

    public void clickVerify(){
        validationBtn.click();
    }

    public String getValidationMsg(){
        return validationMessage.getDomProperty("value");
    }

}
