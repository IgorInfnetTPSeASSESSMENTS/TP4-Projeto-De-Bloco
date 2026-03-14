package adopet.selenium.pages;

import adopet.selenium.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ErrorPage extends BasePage {

    private static final By ERROR_TITLE = By.tagName("h1");
    private static final By ERROR_MESSAGE = By.tagName("p");
    private static final By LINK_BACK = By.id("link-back");

    public ErrorPage(WebDriver driver) {
        super(driver);
        ensureLoaded();
    }

    public void ensureLoaded() {
        String actual = textOf(ERROR_TITLE);
        if (!"Erro".equals(actual)) {
            throw new IllegalStateException("Error page was not loaded.");
        }
    }

    public String errorMessage() {
        return textOf(ERROR_MESSAGE);
    }

    public void goBack() {
        click(LINK_BACK);
    }
}