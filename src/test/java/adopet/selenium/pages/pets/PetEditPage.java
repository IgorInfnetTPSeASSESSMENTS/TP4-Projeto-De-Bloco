package adopet.selenium.pages.pets;

import adopet.selenium.base.BasePage;
import adopet.selenium.pages.components.MessagesFragment;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PetEditPage extends BasePage {

    private static final By PAGE_TITLE = By.id("page-title");
    private static final By LINK_BACK = By.id("link-back-to-pets");

    private static final By TYPE = By.id("type");
    private static final By NAME = By.id("name");
    private static final By BREED = By.id("breed");
    private static final By AGE = By.id("age");
    private static final By COLOR = By.id("color");
    private static final By WEIGHT = By.id("weight");
    private static final By SUBMIT = By.id("submit-pet");

    private final MessagesFragment messages;

    public PetEditPage(WebDriver driver) {
        super(driver);
        this.messages = new MessagesFragment(driver);
        ensureLoaded();
    }

    public void ensureLoaded() {
        ensureTitle(PAGE_TITLE, "Editar pet", "Pet edit page");
    }

    public String currentType() {
        return valueOf(TYPE);
    }

    public String currentName() {
        return valueOf(NAME);
    }

    public String currentBreed() {
        return valueOf(BREED);
    }

    public String currentAge() {
        return valueOf(AGE);
    }

    public String currentColor() {
        return valueOf(COLOR);
    }

    public String currentWeight() {
        return valueOf(WEIGHT);
    }

    public PetEditPage selectType(String value) {
        selectByValue(TYPE, value);
        return this;
    }

    public PetEditPage fillName(String value) {
        type(NAME, value);
        return this;
    }

    public PetEditPage fillBreed(String value) {
        type(BREED, value);
        return this;
    }

    public PetEditPage fillAge(String value) {
        type(AGE, value);
        return this;
    }

    public PetEditPage fillColor(String value) {
        type(COLOR, value);
        return this;
    }

    public PetEditPage fillWeight(String value) {
        type(WEIGHT, value);
        return this;
    }

    public PetEditPage fillForm(
            String type,
            String name,
            String breed,
            String age,
            String color,
            String weight
    ) {
        return selectType(type)
                .fillName(name)
                .fillBreed(breed)
                .fillAge(age)
                .fillColor(color)
                .fillWeight(weight);
    }

    public PetsListPage submitSuccess() {
        click(SUBMIT);
        return new PetsListPage(driver);
    }

    public PetsListPage backToList() {
        click(LINK_BACK);
        return new PetsListPage(driver);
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