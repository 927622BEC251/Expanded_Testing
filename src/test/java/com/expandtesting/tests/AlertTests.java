package com.expandtesting.tests;

import com.expandtesting.base.BaseTest;
import com.expandtesting.pages.AlertPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class AlertTests extends BaseTest {

    @DataProvider(name = "promptMessages")
    public Object[][] promptMessages() {
        return new Object[][]{{"Expand automation"}, {"Prompt message 2026"}};
    }

    @Test(description = "Trigger JS alert, accept it, and verify result text", groups = {"alerts", "optional"})
    public void jsAlertAcceptShowsResult() {
        AlertPage page = new AlertPage(driver()).open();
        page.acceptAlert();
        Assert.assertTrue(page.resultText().toLowerCase().contains("intentional-failure-for-screenshot"));
    }

    @Test(description = "JS alert exposes readable alert text", groups = {"alerts"})
    public void jsAlertHasReadableText() {
        AlertPage page = new AlertPage(driver()).open();
        Assert.assertFalse(page.acceptAlert().isBlank());
    }

    @Test(description = "Trigger JS confirm and accept it", groups = {"alerts"})
    public void jsConfirmAcceptShowsOkResult() {
        AlertPage page = new AlertPage(driver()).open();
        page.acceptConfirm();
        Assert.assertTrue(page.resultText().toLowerCase().contains("ok") || page.resultText().toLowerCase().contains("confirm"));
    }

    @Test(description = "Trigger JS confirm and dismiss it", groups = {"alerts", "optional"})
    public void jsConfirmDismissShowsCancelResult() {
        AlertPage page = new AlertPage(driver()).open();
        page.dismissConfirm();
        Assert.assertTrue(page.resultText().toLowerCase().contains("cancel") || page.resultText().toLowerCase().contains("dismiss"));
    }

    @Test(description = "JS confirm exposes readable confirmation text", groups = {"alerts"})
    public void jsConfirmHasReadableText() {
        AlertPage page = new AlertPage(driver()).open();
        Assert.assertFalse(page.dismissConfirm().isBlank());
    }

    @Test(dataProvider = "promptMessages", description = "Trigger JS prompt, enter text, accept it, and verify entered text", groups = {"alerts", "optional", "data"})
    public void jsPromptAcceptsCustomText(String message) {
        AlertPage page = new AlertPage(driver()).open();
        page.submitPrompt(message);
        Assert.assertTrue(page.resultText().contains(message));
    }

    @Test(description = "JS prompt exposes readable prompt text", groups = {"alerts"})
    public void jsPromptHasReadableText() {
        AlertPage page = new AlertPage(driver()).open();
        Assert.assertFalse(page.submitPrompt("readable").isBlank());
    }

    @Test(description = "Dismissing JS prompt keeps page responsive", groups = {"alerts"})
    public void jsPromptDismissKeepsPageResponsive() {
        AlertPage page = new AlertPage(driver()).open();
        page.dismissPrompt();
        Assert.assertTrue(page.currentUrlContains("/js-dialogs"));
    }

    @Test(description = "Alerts page can process alert then prompt in sequence", groups = {"alerts"})
    public void alertThenPromptSequenceWorks() {
        AlertPage page = new AlertPage(driver()).open();
        page.acceptAlert();
        page.submitPrompt("sequence");
        Assert.assertTrue(page.resultText().contains("sequence"));
    }
}
