package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

public class NotesPage {

    public NotesPage(){
        PageFactory.initElements(Driver.getDriver(),this);

    }

    @FindBy(id = "note-title-input")
    WebElement titleInput;

    @FindBy(id = "note-details-input")
    WebElement noteInput;

    @FindBy(id = "add-note")
    WebElement addBtn;

    String titlePath= "//div[@id=\"list-of-notes\"]//p[@class=\"title-note-in-list\"][text()='%s']";

    public void enterTitle(String title){
        titleInput.clear();
        titleInput.sendKeys(title);
    }

    public void enterNote(String note){
        noteInput.clear();
        noteInput.sendKeys(note);
    }

    public void clickAddNote(){
        addBtn.click();
    }

    public boolean verifyNoteIsExist(String title){
        return Driver.getDriver().findElement(By.xpath(String.format(titlePath,title))).isDisplayed();

    }




}
