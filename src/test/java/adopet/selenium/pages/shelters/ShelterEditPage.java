package adopet.selenium.pages.shelters;

import adopet.selenium.base.BasePage;
import adopet.selenium.pages.components.MessagesFragment;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ShelterEditPage extends BasePage {

    private static final By PAGE_TITLE = By.id("page-title");
    private static final By LINK_BACK = By.id("link-back-to-shelters");

    private static final By NAME = By.id("name");
    private static final By PHONE_NUMBER = By.id("phoneNumber");
    private static final By EMAIL = By.id("email");
    private static final By SUBMIT = By.id("submit-shelter");

    private final MessagesFragment messages;

    public ShelterEditPage(WebDriver driver) {
        super(driver);
        this.messages = new MessagesFragment(driver);
        ensureLoaded();
    }

    public void ensureLoaded() {
        ensureTitle(PAGE_TITLE, "Editar abrigo", "Shelter edit page");
    }

    public String currentName() {
        return valueOf(NAME);
    }

    public String currentPhoneNumber() {
        return valueOf(PHONE_NUMBER);
    }

    public String currentEmail() {
        return valueOf(EMAIL);
    }

    public ShelterEditPage fillName(String value) {
        type(NAME, value);
        return this;
    }

    public ShelterEditPage fillPhoneNumber(String value) {
        type(PHONE_NUMBER, value);
        return this;
    }

    public ShelterEditPage fillEmail(String value) {
        type(EMAIL, value);
        return this;
    }

    public ShelterEditPage fillForm(String name, String phoneNumber, String email) {
        return fillName(name)
                .fillPhoneNumber(phoneNumber)
                .fillEmail(email);
    }

    public SheltersListPage submitSuccess() {
        click(SUBMIT);
        return new SheltersListPage(driver);
    }

    public SheltersListPage backToList() {
        click(LINK_BACK);
        return new SheltersListPage(driver);
    }

    public boolean hasSuccessMessage() {
        return messages.hasSuccessMessage();
    }

    public boolean hasErrorMessage() {
        return messages.hasErrorMessage();
    }

    public String successMessage() {
        return messages.successMessage();
    }

    public String errorMessage() {
        return messages.errorMessage();
    }
}