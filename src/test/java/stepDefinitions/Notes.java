package stepDefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.NotesPage;

import java.util.List;
import java.util.Map;

public class Notes {

    NotesPage notesPage=new NotesPage();

    List<Map<String,String>> noteMaps;

    @When("user enters a title and a description for 10 notes")
    public void user_enters_a_title_and_a_description_for_notes(io.cucumber.datatable.DataTable dataTable) {

        noteMaps=dataTable.asMaps();
        for (Map<String,String> map:noteMaps){
            notesPage.enterTitle(map.get("Title"));
            notesPage.enterNote(map.get("Note"));
            notesPage.clickAddNote();

        }

    }
    @Then("user verifies all notes appear in the application")
    public void user_verifies_all_notes_appear_in_the_application() {

        for (Map<String,String> map:noteMaps){
            notesPage.verifyNoteIsExist(map.get("Title"));

        }

    }
}
