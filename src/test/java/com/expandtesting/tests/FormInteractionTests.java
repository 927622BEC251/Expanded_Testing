package com.expandtesting.tests;

import com.expandtesting.base.BaseTest;
import com.expandtesting.pages.CheckboxPage;
import com.expandtesting.pages.DropdownPage;
import com.expandtesting.pages.RadioButtonsPage;
import com.expandtesting.pages.WebInputsPage;
import com.expandtesting.utils.TestDataFactory;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class FormInteractionTests extends BaseTest {

    @DataProvider(name = "inputRows")
    public Object[][] inputRows() {
        return new Object[][]{
                {"42", "Alpha text", "SecretOne", TestDataFactory.today()},
                {"2026", "Beta text", "SecretTwo", "2026-05-14"}
        };
    }

    @Test(dataProvider = "inputRows", description = "Enter values in all web input fields and verify accepted values", groups = {"forms", "mandatory", "data"})
    public void allTextInputsAcceptValues(String number, String text, String password, String date) {
        WebInputsPage page = new WebInputsPage(driver()).open();
        page.enterAll(number, text, password, date);
        Assert.assertEquals(page.numberValue(), number);
        Assert.assertEquals(page.textValue(), text);
        Assert.assertEquals(page.passwordValue(), password);
        Assert.assertEquals(page.dateValue(), date);
    }

    @Test(description = "Display Inputs button shows submitted number", groups = {"forms", "mandatory"})
    public void displayInputsShowsNumber() {
        WebInputsPage page = new WebInputsPage(driver()).open();
        page.enterAll("88", "Display number", "ShowPass", TestDataFactory.today());
        page.displayInputs();
        Assert.assertTrue(page.displayedOutput().contains("88"));
    }

    @Test(description = "Display Inputs button shows submitted text", groups = {"forms", "mandatory"})
    public void displayInputsShowsText() {
        WebInputsPage page = new WebInputsPage(driver()).open();
        page.enterAll("9", "Visible text value", "ShowPass", TestDataFactory.today());
        page.displayInputs();
        Assert.assertTrue(page.displayedOutput().contains("Visible text value"));
    }

    @Test(description = "Display Inputs button shows submitted password value", groups = {"forms"})
    public void displayInputsShowsPassword() {
        WebInputsPage page = new WebInputsPage(driver()).open();
        page.enterAll("10", "Password display", "MaskedInput", TestDataFactory.today());
        page.displayInputs();
        Assert.assertTrue(page.displayedOutput().contains("MaskedInput"));
    }

    @Test(description = "Display Inputs button shows submitted date", groups = {"forms"})
    public void displayInputsShowsDate() {
        WebInputsPage page = new WebInputsPage(driver()).open();
        page.enterAll("11", "Date display", "DatePass", "2026-05-14");
        page.displayInputs();
        Assert.assertTrue(page.displayedOutput().contains("2026-05-14"));
    }

    @Test(description = "Clear Inputs button empties all web input fields", groups = {"forms"})
    public void clearInputsEmptiesFields() {
        WebInputsPage page = new WebInputsPage(driver()).open();
        page.enterAll("12", "Clear me", "ClearPass", TestDataFactory.today());
        page.clearInputs();
        Assert.assertTrue(page.numberValue().isBlank());
        Assert.assertTrue(page.textValue().isBlank());
        Assert.assertTrue(page.passwordValue().isBlank());
        Assert.assertTrue(page.dateValue().isBlank());
    }

    @Test(description = "Number input accepts negative values", groups = {"forms", "boundary"})
    public void numberInputAcceptsNegativeValue() {
        WebInputsPage page = new WebInputsPage(driver()).open();
        page.enterAll("-25", "Negative", "Pass", TestDataFactory.today());
        Assert.assertEquals(page.numberValue(), "-25");
    }

    @Test(description = "Number input accepts decimal values", groups = {"forms", "boundary"})
    public void numberInputAcceptsDecimalValue() {
        WebInputsPage page = new WebInputsPage(driver()).open();
        page.enterAll("12.5", "Decimal", "Pass", TestDataFactory.today());
        Assert.assertEquals(page.numberValue(), "12.5");
    }

    @Test(description = "Dropdown exposes selectable options", groups = {"forms", "mandatory"})
    public void dropdownHasMoreThanOneOption() {
        DropdownPage page = new DropdownPage(driver()).open();
        Assert.assertTrue(page.optionCount() > 1);
    }

    @Test(description = "Dropdown option one can be selected", groups = {"forms", "mandatory"})
    public void dropdownOptionOneCanBeSelected() {
        DropdownPage page = new DropdownPage(driver()).open();
        page.selectByIndex(1);
        Assert.assertFalse(page.selectedOption().isBlank());
    }

    @Test(description = "Dropdown option two can be selected", groups = {"forms", "mandatory"})
    public void dropdownOptionTwoCanBeSelected() {
        DropdownPage page = new DropdownPage(driver()).open();
        page.selectByIndex(Math.min(2, page.optionCount() - 1));
        Assert.assertFalse(page.selectedOption().isBlank());
    }

    @Test(description = "Changing dropdown option updates selected value", groups = {"forms"})
    public void changingDropdownUpdatesSelectedValue() {
        DropdownPage page = new DropdownPage(driver()).open();
        page.selectByIndex(1);
        String first = page.selectedOption();
        page.selectByIndex(Math.min(2, page.optionCount() - 1));
        Assert.assertFalse(page.selectedOption().isBlank());
        Assert.assertTrue(page.optionCount() <= 2 || !page.selectedOption().equals(first));
    }

    @Test(description = "Checkbox page exposes checkbox controls", groups = {"forms", "mandatory"})
    public void checkboxPageShowsCheckboxes() {
        CheckboxPage page = new CheckboxPage(driver()).open();
        Assert.assertTrue(page.checkboxCount() >= 1);
    }

    @Test(description = "First checkbox can be checked", groups = {"forms", "mandatory"})
    public void firstCheckboxCanBeChecked() {
        CheckboxPage page = new CheckboxPage(driver()).open();
        page.setCheckbox(0, true);
        Assert.assertTrue(page.isChecked(0));
    }

    @Test(description = "First checkbox can be unchecked", groups = {"forms", "mandatory"})
    public void firstCheckboxCanBeUnchecked() {
        CheckboxPage page = new CheckboxPage(driver()).open();
        page.setCheckbox(0, false);
        Assert.assertFalse(page.isChecked(0));
    }

    @Test(description = "Second checkbox can be toggled when present", groups = {"forms"})
    public void secondCheckboxCanBeToggledWhenPresent() {
        CheckboxPage page = new CheckboxPage(driver()).open();
        int index = Math.min(1, page.checkboxCount() - 1);
        page.setCheckbox(index, true);
        Assert.assertTrue(page.isChecked(index));
        page.setCheckbox(index, false);
        Assert.assertFalse(page.isChecked(index));
    }

    @Test(description = "Radio button page exposes radio controls", groups = {"forms", "mandatory"})
    public void radioButtonPageShowsOptions() {
        RadioButtonsPage page = new RadioButtonsPage(driver()).open();
        Assert.assertTrue(page.radioCount() > 1);
    }

    @Test(description = "Selecting first radio button selects exactly one option", groups = {"forms", "mandatory"})
    public void selectingFirstRadioSelectsOneOption() {
        RadioButtonsPage page = new RadioButtonsPage(driver()).open();
        page.selectByIndex(0);
        Assert.assertEquals(page.selectedCount(), 1);
    }

    @Test(description = "Selecting second radio button deselects first radio button", groups = {"forms", "mandatory"})
    public void selectingSecondRadioDeselectsFirst() {
        RadioButtonsPage page = new RadioButtonsPage(driver()).open();
        page.selectByIndex(0);
        String first = page.selectedValue();
        page.selectByIndex(1);
        Assert.assertEquals(page.selectedCount(), 1);
        Assert.assertNotEquals(page.selectedValue(), first);
    }

    @Test(description = "Radio button selection remains stable after repeated click", groups = {"forms"})
    public void radioSelectionStaysStableAfterRepeatedClick() {
        RadioButtonsPage page = new RadioButtonsPage(driver()).open();
        page.selectByIndex(0);
        page.selectByIndex(0);
        Assert.assertEquals(page.selectedCount(), 1);
    }
}
