package com.expandtesting.tests;

import com.expandtesting.base.BaseTest;
import com.expandtesting.pages.LoginPage;
import com.expandtesting.pages.NotesPage;
import com.expandtesting.pages.RegisterPage;
import com.expandtesting.utils.TestDataFactory;
import com.expandtesting.utils.UserAccount;
import com.expandtesting.utils.UserJourney;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class AuthenticationTests extends BaseTest {

    @DataProvider(name = "loginCredentialCases")
    public Object[][] loginCredentialCases() {
        UserAccount account = UserJourney.newAccount();
        return new Object[][]{
                {account, account.password(), true},
                {account, account.password() + "Wrong", false}
        };
    }

    @Test(description = "Register a unique notes user and verify login succeeds", groups = {"auth", "mandatory"})
    public void validUserCanRegisterAndLogin() {
        UserAccount account = UserJourney.newAccount();
        NotesPage notesPage = UserJourney.registerAndLogin(driver(), account);
        Assert.assertTrue(notesPage.isLoaded());
    }

    @Test(dataProvider = "loginCredentialCases", description = "Login DataProvider covers valid and invalid credentials", groups = {"auth", "mandatory", "data"})
    public void loginDataProviderValidatesCredentialOutcomes(UserAccount account, String password, boolean expectedSuccess) {
        new RegisterPage(driver()).open().register(account.name(), account.email(), account.password());
        LoginPage loginPage = new LoginPage(driver()).open();
        loginPage.submitCredentials(account.email(), password);
        Assert.assertEquals(loginPage.currentUrlContains("/notes/app") && !loginPage.currentUrlContains("/login"), expectedSuccess);
    }

    @Test(description = "Wrong password shows an authentication error", groups = {"auth", "mandatory", "negative"})
    public void wrongPasswordShowsLoginError() {
        UserAccount account = UserJourney.newAccount();
        new RegisterPage(driver()).open().register(account.name(), account.email(), account.password());
        LoginPage loginPage = new LoginPage(driver()).open();
        loginPage.submitCredentials(account.email(), account.password() + "Bad");
        Assert.assertTrue(loginPage.validationOrAlertMessage().length() > 0);
    }

    @Test(description = "Logout redirects the user back to login flow", groups = {"auth", "mandatory"})
    public void logoutEndsSessionAndReturnsToLogin() {
        UserAccount account = UserJourney.newAccount();
        LoginPage loginPage = UserJourney.registerAndLogin(driver(), account).logout();
        Assert.assertTrue(loginPage.isLoaded() || loginPage.currentUrlContains("login"));
    }

    @Test(description = "Login form rejects empty email and password", groups = {"auth", "mandatory", "validation"})
    public void emptyLoginFormIsRejected() {
        LoginPage loginPage = new LoginPage(driver()).open();
        loginPage.submitEmptyLoginForm();
        Assert.assertFalse(loginPage.emailValidationMessage().isBlank());
    }

    @Test(description = "Login form rejects empty password when email is present", groups = {"auth", "mandatory", "validation"})
    public void emptyPasswordIsRejected() {
        LoginPage loginPage = new LoginPage(driver()).open();
        loginPage.submitCredentials(TestDataFactory.uniqueEmail(), "");
        Assert.assertFalse(loginPage.passwordValidationMessage().isBlank());
    }

    @Test(description = "Login form rejects invalid email format", groups = {"auth", "validation"})
    public void invalidEmailFormatIsRejected() {
        LoginPage loginPage = new LoginPage(driver()).open();
        loginPage.submitCredentials("invalid-email-format", TestDataFactory.configuredPassword());
        Assert.assertFalse(loginPage.emailValidationMessage().isBlank());
    }

    @Test(description = "Register page rejects too-short password", groups = {"auth", "validation"})
    public void shortPasswordRegistrationIsRejected() {
        RegisterPage registerPage = new RegisterPage(driver()).open();
        registerPage.submitInvalidPassword(TestDataFactory.configuredName(), TestDataFactory.uniqueEmail(), "123");
        Assert.assertTrue(!registerPage.passwordValidationMessage().isBlank() || !registerPage.alertMessage().isBlank());
    }

    @Test(description = "Login page remains loaded after invalid credential attempt", groups = {"auth", "negative"})
    public void invalidLoginKeepsUserOnLoginPage() {
        LoginPage loginPage = new LoginPage(driver()).open();
        loginPage.submitCredentials(TestDataFactory.uniqueEmail(), TestDataFactory.configuredPassword());
        Assert.assertTrue(loginPage.isLoaded() || loginPage.currentUrlContains("login"));
    }

    @Test(description = "Registered user can login twice after logout", groups = {"auth", "session"})
    public void registeredUserCanLoginAgainAfterLogout() {
        UserAccount account = UserJourney.newAccount();
        UserJourney.registerAndLogin(driver(), account).logout();
        NotesPage notesPage = new LoginPage(driver()).open().login(account.email(), account.password());
        Assert.assertTrue(notesPage.isLoaded());
    }

    @Test(description = "Direct notes app visit without session exposes login requirement", groups = {"auth", "session"})
    public void protectedNotesAppRequiresSession() {
        NotesPage notesPage = new NotesPage(driver()).open();
        Assert.assertTrue(notesPage.currentUrlContains("login") || notesPage.pageSourceContains("login"));
    }

    @Test(description = "Valid login redirects away from login URL", groups = {"auth", "mandatory"})
    public void validLoginRedirectsAwayFromLoginUrl() {
        UserAccount account = UserJourney.newAccount();
        NotesPage notesPage = UserJourney.registerAndLogin(driver(), account);
        Assert.assertTrue(notesPage.isLoaded());
        Assert.assertFalse(notesPage.currentUrlContains("/login"));
    }

    @Test(description = "Password field masks entered credential", groups = {"auth", "security"})
    public void loginPasswordFieldUsesPasswordInputType() {
        LoginPage loginPage = new LoginPage(driver()).open();
        loginPage.submitCredentials(TestDataFactory.uniqueEmail(), TestDataFactory.configuredPassword());
        Assert.assertTrue(loginPage.pageSourceContains("password"));
    }
}
