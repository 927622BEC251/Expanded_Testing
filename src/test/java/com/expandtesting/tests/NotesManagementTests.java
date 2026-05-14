package com.expandtesting.tests;

import com.expandtesting.base.BaseTest;
import com.expandtesting.pages.NotesPage;
import com.expandtesting.utils.TestDataFactory;
import com.expandtesting.utils.UserAccount;
import com.expandtesting.utils.UserJourney;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class NotesManagementTests extends BaseTest {
    private UserAccount account;

    @BeforeMethod(alwaysRun = true)
    public void prepareAccount() {
        account = UserJourney.newAccount();
    }

    @DataProvider(name = "noteCategories")
    public Object[][] noteCategories() {
        return new Object[][]{{"Home"}, {"Work"}, {"Personal"}};
    }

    @Test(description = "Create a new note and verify it appears in the notes list", groups = {"notes", "mandatory"})
    public void createNoteAppearsInList() {
        NotesPage notesPage = UserJourney.registerAndLogin(driver(), account);
        String title = TestDataFactory.uniqueTitle("Create");
        notesPage.createNote(title, "Created note description", "Home");
        Assert.assertTrue(notesPage.noteIsVisible(title));
    }

    @Test(description = "Edit an existing note title and description", groups = {"notes", "mandatory"})
    public void editExistingNotePersistsChanges() {
        NotesPage notesPage = UserJourney.registerAndLogin(driver(), account);
        String title = TestDataFactory.uniqueTitle("Edit");
        String newTitle = TestDataFactory.uniqueTitle("Edited");
        notesPage.createNote(title, "Before edit", "Work");
        notesPage.editNote(title, newTitle, "After edit description");
        Assert.assertTrue(notesPage.noteIsVisible(newTitle));
    }

    @Test(description = "Delete a note and verify it no longer appears", groups = {"notes", "mandatory"})
    public void deleteNoteRemovesItFromList() {
        NotesPage notesPage = UserJourney.registerAndLogin(driver(), account);
        String title = TestDataFactory.uniqueTitle("Delete");
        notesPage.createNote(title, "Delete me", "Personal");
        notesPage.deleteNote(title);
        Assert.assertFalse(notesPage.noteIsVisible(title));
    }

    @Test(dataProvider = "noteCategories", description = "Filter notes by category and verify visible notes match category", groups = {"notes", "mandatory", "data"})
    public void filterNotesByCategory(String category) {
        NotesPage notesPage = UserJourney.registerAndLogin(driver(), account);
        notesPage.createNote(TestDataFactory.uniqueTitle(category), "Category filter note", category);
        notesPage.filterByCategory(category);
        Assert.assertTrue(notesPage.visibleNotesContainCategory(category));
    }

    @Test(description = "Search notes by unique title", groups = {"notes", "search"})
    public void searchFindsUniqueNoteTitle() {
        NotesPage notesPage = UserJourney.registerAndLogin(driver(), account);
        String title = TestDataFactory.uniqueTitle("Search");
        notesPage.createNote(title, "Searchable note", "Home");
        notesPage.search(title);
        Assert.assertTrue(notesPage.noteIsVisible(title));
    }

    @Test(description = "Multiple notes can be created in one session", groups = {"notes"})
    public void multipleNotesCanBeCreated() {
        NotesPage notesPage = UserJourney.registerAndLogin(driver(), account);
        String first = TestDataFactory.uniqueTitle("First");
        String second = TestDataFactory.uniqueTitle("Second");
        notesPage.createNote(first, "First description", "Home");
        notesPage.createNote(second, "Second description", "Work");
        Assert.assertTrue(notesPage.noteIsVisible(first));
        Assert.assertTrue(notesPage.noteIsVisible(second));
    }

    @Test(description = "Edited description remains associated with note", groups = {"notes"})
    public void editedDescriptionIsVisible() {
        NotesPage notesPage = UserJourney.registerAndLogin(driver(), account);
        String title = TestDataFactory.uniqueTitle("Description");
        String newTitle = TestDataFactory.uniqueTitle("DescriptionEdited");
        notesPage.createNote(title, "Old details", "Personal");
        notesPage.editNote(title, newTitle, "Unique edited details");
        Assert.assertTrue(notesPage.pageSourceContains("Unique edited details"));
    }

    @Test(description = "Create note with long description", groups = {"notes", "boundary"})
    public void createNoteWithLongDescription() {
        NotesPage notesPage = UserJourney.registerAndLogin(driver(), account);
        String title = TestDataFactory.uniqueTitle("Long");
        notesPage.createNote(title, "This is a detailed automation note created to verify longer content handling.", "Home");
        Assert.assertTrue(notesPage.noteIsVisible(title));
    }

    @Test(description = "Create note with numbers in title", groups = {"notes", "boundary"})
    public void createNoteWithNumericTitleContent() {
        NotesPage notesPage = UserJourney.registerAndLogin(driver(), account);
        String title = TestDataFactory.uniqueTitle("Release 2026");
        notesPage.createNote(title, "Numbers should be stored", "Work");
        Assert.assertTrue(notesPage.noteIsVisible(title));
    }

    @Test(description = "Create note with punctuation in description", groups = {"notes", "boundary"})
    public void createNoteWithPunctuationDescription() {
        NotesPage notesPage = UserJourney.registerAndLogin(driver(), account);
        String title = TestDataFactory.uniqueTitle("Punctuation");
        notesPage.createNote(title, "QA: pass, fail, retry? verified!", "Personal");
        Assert.assertTrue(notesPage.noteIsVisible(title));
    }

    @Test(description = "Search with no matching title keeps page stable", groups = {"notes", "search"})
    public void searchNoMatchDoesNotBreakNotesPage() {
        NotesPage notesPage = UserJourney.registerAndLogin(driver(), account);
        notesPage.createNote(TestDataFactory.uniqueTitle("Stable"), "Stable search", "Home");
        notesPage.search("no-match-" + System.nanoTime());
        Assert.assertTrue(notesPage.currentUrlContains("/notes/app"));
    }

    @Test(description = "Delete one note keeps another note visible", groups = {"notes"})
    public void deletingOneNoteDoesNotDeleteOtherNotes() {
        NotesPage notesPage = UserJourney.registerAndLogin(driver(), account);
        String keep = TestDataFactory.uniqueTitle("Keep");
        String remove = TestDataFactory.uniqueTitle("Remove");
        notesPage.createNote(keep, "Keep this", "Home");
        notesPage.createNote(remove, "Remove this", "Work");
        notesPage.deleteNote(remove);
        Assert.assertTrue(notesPage.noteIsVisible(keep));
    }
}
