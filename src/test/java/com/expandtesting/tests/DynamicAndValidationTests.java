package com.expandtesting.tests;

import com.expandtesting.base.BaseTest;
import com.expandtesting.pages.DynamicControlsPage;
import com.expandtesting.pages.DynamicLoadingPage;
import com.expandtesting.pages.FormValidationPage;
import com.expandtesting.pages.LoginPage;
import com.expandtesting.pages.NotesPage;
import com.expandtesting.pages.RegisterPage;
import com.expandtesting.utils.TestDataFactory;
import com.expandtesting.utils.UserAccount;
import com.expandtesting.utils.UserJourney;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DynamicAndValidationTests extends BaseTest {

    @Test(description = "Dynamic loading example one reveals hidden content after start", groups = {"dynamic", "optional"})
    public void dynamicLoadingExampleOneRevealsHiddenElement() {
        DynamicLoadingPage page = new DynamicLoadingPage(driver()).openExample(1);
        page.startLoading();
        Assert.assertTrue(page.loadingIndicatorAppears());
        Assert.assertTrue(page.waitForFinishText().toLowerCase().contains("hello"));
    }

    @Test(description = "Dynamic loading example one hides loading indicator after completion", groups = {"dynamic"})
    public void dynamicLoadingExampleOneHidesLoader() {
        DynamicLoadingPage page = new DynamicLoadingPage(driver()).openExample(1);
        page.startLoading();
        Assert.assertTrue(page.loadingIndicatorDisappears());
    }

    @Test(description = "Dynamic loading example two renders content that did not exist before", groups = {"dynamic"})
    public void dynamicLoadingExampleTwoRendersNewElement() {
        DynamicLoadingPage page = new DynamicLoadingPage(driver()).openExample(2);
        page.startLoading();
        Assert.assertTrue(page.waitForFinishText().toLowerCase().contains("hello"));
    }

    @Test(description = "Dynamic controls can remove the checkbox asynchronously", groups = {"dynamic"})
    public void dynamicControlsRemoveCheckbox() {
        DynamicControlsPage page = new DynamicControlsPage(driver()).open();
        page.removeCheckbox();
        Assert.assertFalse(page.checkboxVisible());
    }

    @Test(description = "Dynamic controls can add checkbox back asynchronously", groups = {"dynamic"})
    public void dynamicControlsAddCheckboxBack() {
        DynamicControlsPage page = new DynamicControlsPage(driver()).open();
        page.removeCheckbox();
        page.addCheckbox();
        Assert.assertTrue(page.checkboxVisible());
    }

    @Test(description = "Dynamic controls can enable text input", groups = {"dynamic"})
    public void dynamicControlsEnableInput() {
        DynamicControlsPage page = new DynamicControlsPage(driver()).open();
        page.enableInput();
        Assert.assertTrue(page.inputEnabled());
    }

    @Test(description = "Create note validation rejects empty title", groups = {"validation", "optional"})
    public void createNoteRejectsEmptyTitleThroughNotesApp() {
        UserAccount account = UserJourney.newAccount();
        NotesPage notesPage = UserJourney.registerAndLogin(driver(), account);
        notesPage.submitNoteWithoutTitle("Description without a title", "Home");
        Assert.assertFalse(notesPage.titleValidationMessage().isBlank());
    }

    @Test(description = "Form validation page rejects completely empty submit", groups = {"validation", "optional"})
    public void validationFormRejectsEmptySubmit() {
        FormValidationPage page = new FormValidationPage(driver()).open();
        page.submitEmpty();
        Assert.assertTrue(!page.nameValidationMessage().isBlank() || !page.invalidFeedback().isBlank());
    }

    @Test(description = "Form validation rejects empty phone when name is present", groups = {"validation"})
    public void validationFormRejectsMissingPhone() {
        FormValidationPage page = new FormValidationPage(driver()).open();
        page.fillName("Expand Tester");
        page.submitEmpty();
        Assert.assertTrue(!page.phoneValidationMessage().isBlank() || !page.invalidFeedback().isBlank());
    }

    @Test(description = "Registration form rejects password below minimum length", groups = {"validation", "optional"})
    public void registrationRejectsPasswordBelowMinimumLength() {
        RegisterPage registerPage = new RegisterPage(driver()).open();
        registerPage.submitInvalidPassword(TestDataFactory.configuredName(), TestDataFactory.uniqueEmail(), "123");
        Assert.assertTrue(!registerPage.passwordValidationMessage().isBlank() || !registerPage.alertMessage().isBlank());
    }

    @Test(description = "Login form rejects invalid email format", groups = {"validation", "optional"})
    public void loginRejectsInvalidEmailFormat() {
        LoginPage loginPage = new LoginPage(driver()).open();
        loginPage.submitCredentials("bad-email", TestDataFactory.configuredPassword());
        Assert.assertFalse(loginPage.emailValidationMessage().isBlank());
    }
}
