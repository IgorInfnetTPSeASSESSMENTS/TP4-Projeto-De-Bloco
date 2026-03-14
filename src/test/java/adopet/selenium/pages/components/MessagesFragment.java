package adopet.selenium.pages.components;

import adopet.selenium.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MessagesFragment extends BasePage {

    private static final By SUCCESS_MESSAGE = By.id("success-message");
    private static final By ERROR_MESSAGE = By.id("error-message");

    public MessagesFragment(WebDriver driver) {
        super(driver);
    }

    public boolean hasSuccessMessage() {
        return isVisible(SUCCESS_MESSAGE);
    }

    public boolean hasErrorMessage() {
        return isVisible(ERROR_MESSAGE);
    }

    public String successMessage() {
        return textOf(SUCCESS_MESSAGE);
    }

    public String errorMessage() {
        return textOf(ERROR_MESSAGE);
    }
}