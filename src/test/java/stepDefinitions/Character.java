package stepDefinitions;

import io.cucumber.java.en.Then;
import org.junit.Assert;
import pages.CharacterValidation;

import java.util.List;

public class Character {

    CharacterValidation characterValidation=new CharacterValidation();
    @Then("user enters a value and verify result")
    public void user_enters_a_value_and_verify_result(io.cucumber.datatable.DataTable dataTable) {

        List<List<String>> lists=dataTable.asLists();
        for (List<String> list:lists){
            characterValidation.enterValue(list.get(0));
            characterValidation.clickVerify();
            String validation_message=characterValidation.getValidationMsg();
            Assert.assertEquals(list.get(1),validation_message);

        }

    }
}
