package adopet.selenium.pages.adoptionrequests;

import adopet.selenium.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AdoptionRequestsListPage extends BasePage {

    private static final By PAGE_TITLE = By.id("page-title");
    private static final By REQUESTS_TABLE = By.id("adoption-requests-table");

    private static final By LINK_CREATE_CONTEXT = By.id("link-create-adoption-request-context");
    private static final By LINK_CREATE_GLOBAL = By.id("link-create-adoption-request-global");
    private static final By LINK_BACK_TO_SHELTER = By.id("link-back-to-shelter");

    private static final By FILTER_FORM_GLOBAL = By.id("filter-form-global");
    private static final By FILTER_STATUS_GLOBAL = By.id("filter-status-global");
    private static final By FILTER_PET_ID = By.id("filter-petId");
    private static final By FILTER_SHELTER_ID = By.id("filter-shelterId");
    private static final By SUBMIT_FILTER_GLOBAL = By.id("submit-filter-global");

    private static final By FILTER_FORM_CONTEXT = By.id("filter-form-context");
    private static final By FILTER_STATUS_CONTEXT = By.id("filter-status-context");
    private static final By SUBMIT_FILTER_CONTEXT = By.id("submit-filter-context");

    private static final By SUCCESS_MESSAGE = By.id("success-message");
    private static final By ANALYSIS_MODE = By.id("analysis-mode");
    private static final By NOTIFICATION_MODE = By.id("notification-mode");

    private static final By ELIGIBILITY_SUCCESS = By.id("eligibility-success");
    private static final By ELIGIBILITY_TIMEOUT = By.id("eligibility-timeout");
    private static final By ELIGIBILITY_NETWORK_ERROR = By.id("eligibility-network-error");
    private static final By ELIGIBILITY_SERVICE_UNAVAILABLE = By.id("eligibility-service-unavailable");

    private static final By NOTIFICATION_SUCCESS = By.id("notification-success");
    private static final By NOTIFICATION_TIMEOUT = By.id("notification-timeout");
    private static final By NOTIFICATION_NETWORK_ERROR = By.id("notification-network-error");
    private static final By NOTIFICATION_UNEXPECTED_FAILURE = By.id("notification-unexpected-failure");

    public AdoptionRequestsListPage(WebDriver driver) {
        super(driver);
        ensureLoaded();
    }

    public void ensureLoaded() {
        ensureTitle(PAGE_TITLE, "Solicitações de adoção", "Adoption requests list page");
        visible(REQUESTS_TABLE);
    }

    public boolean isContextLocked() {
        return exists(LINK_BACK_TO_SHELTER) || exists(FILTER_FORM_CONTEXT);
    }

    public AdoptionRequestCreatePage goToCreate() {
        if (exists(LINK_CREATE_CONTEXT)) {
            click(LINK_CREATE_CONTEXT);
        } else {
            click(LINK_CREATE_GLOBAL);
        }
        return new AdoptionRequestCreatePage(driver);
    }

    public AdoptionRequestDetailsPage details(long requestId) {
        click(By.id("details-adoption-request-" + requestId));
        return new AdoptionRequestDetailsPage(driver);
    }

    public AdoptionRequestEditPage edit(long requestId) {
        click(By.id("edit-adoption-request-" + requestId));
        return new AdoptionRequestEditPage(driver);
    }

    public AdoptionRequestsListPage approve(long requestId) {
        click(By.id("approve-adoption-request-" + requestId));
        return new AdoptionRequestsListPage(driver);
    }

    public AdoptionRequestsListPage reject(long requestId) {
        click(By.id("reject-adoption-request-" + requestId));
        return new AdoptionRequestsListPage(driver);
    }

    public AdoptionRequestsListPage cancel(long requestId) {
        click(By.id("cancel-adoption-request-" + requestId));
        return new AdoptionRequestsListPage(driver);
    }

    public AdoptionRequestsListPage delete(long requestId) {
        click(By.id("delete-adoption-request-" + requestId));
        acceptAlertWhenPresent();
        return new AdoptionRequestsListPage(driver);
    }

    public AdoptionRequestDetailsPage detailsOfApplicantNamed(String applicantName) {
        click(linkInsideRowContainingText("adoption-requests-table", applicantName, "details-adoption-request-"));
        return new AdoptionRequestDetailsPage(driver);
    }

    public AdoptionRequestEditPage editRequestOfApplicantNamed(String applicantName) {
        click(linkInsideRowContainingText("adoption-requests-table", applicantName, "edit-adoption-request-"));
        return new AdoptionRequestEditPage(driver);
    }

    public AdoptionRequestsListPage approveRequestOfApplicantNamed(String applicantName) {
        click(buttonInsideRowContainingText("adoption-requests-table", applicantName, "approve-adoption-request-"));
        return new AdoptionRequestsListPage(driver);
    }

    public AdoptionRequestsListPage rejectRequestOfApplicantNamed(String applicantName) {
        click(buttonInsideRowContainingText("adoption-requests-table", applicantName, "reject-adoption-request-"));
        return new AdoptionRequestsListPage(driver);
    }

    public AdoptionRequestsListPage cancelRequestOfApplicantNamed(String applicantName) {
        click(buttonInsideRowContainingText("adoption-requests-table", applicantName, "cancel-adoption-request-"));
        return new AdoptionRequestsListPage(driver);
    }

    public AdoptionRequestsListPage deleteRequestOfApplicantNamed(String applicantName) {
        click(buttonInsideRowContainingText("adoption-requests-table", applicantName, "delete-adoption-request-"));
        acceptAlertWhenPresent();
        return new AdoptionRequestsListPage(driver);
    }

    public long requestIdByApplicantName(String applicantName) {
        By link = linkInsideRowContainingText("adoption-requests-table", applicantName, "details-adoption-request-");
        return extractIdFromElementId(link, "details-adoption-request-");
    }

    public AdoptionRequestsListPage filterByStatus(String status) {
        if (exists(FILTER_FORM_CONTEXT)) {
            type(FILTER_STATUS_CONTEXT, status);
            click(SUBMIT_FILTER_CONTEXT);
        } else {
            type(FILTER_STATUS_GLOBAL, status);
            click(SUBMIT_FILTER_GLOBAL);
        }
        return new AdoptionRequestsListPage(driver);
    }

    public AdoptionRequestsListPage filter(String status, String petId, String shelterId) {
        type(FILTER_STATUS_GLOBAL, status);
        type(FILTER_PET_ID, petId);
        type(FILTER_SHELTER_ID, shelterId);
        click(SUBMIT_FILTER_GLOBAL);
        return new AdoptionRequestsListPage(driver);
    }

    public String successMessage() {
        return textOf(SUCCESS_MESSAGE);
    }

    public boolean hasSuccessMessage() {
        return exists(SUCCESS_MESSAGE) && isVisible(SUCCESS_MESSAGE);
    }

    public boolean containsApplicantName(String applicantName) {
        return exists(rowContainingText("adoption-requests-table", applicantName));
    }


    public String analysisMode() {
        return textOf(ANALYSIS_MODE);
    }

    public String notificationMode() {
        return textOf(NOTIFICATION_MODE);
    }

    public AdoptionRequestsListPage simulateEligibilitySuccess() {
        click(ELIGIBILITY_SUCCESS);
        return new AdoptionRequestsListPage(driver);
    }

    public AdoptionRequestsListPage simulateEligibilityTimeout() {
        click(ELIGIBILITY_TIMEOUT);

        wait.until(driver -> {
            try {
                String mode = driver.findElement(By.id("analysis-mode")).getText();
                return driver.findElement(By.id("adoption-requests-table")).isDisplayed()
                        && mode.contains("TIMEOUT");
            } catch (Exception e) {
                return false;
            }
        });

        return new AdoptionRequestsListPage(driver);
    }

    public AdoptionRequestsListPage simulateEligibilityNetworkError() {
        click(ELIGIBILITY_NETWORK_ERROR);
        return new AdoptionRequestsListPage(driver);
    }

    public AdoptionRequestsListPage simulateEligibilityServiceUnavailable() {
        click(ELIGIBILITY_SERVICE_UNAVAILABLE);
        return new AdoptionRequestsListPage(driver);
    }

    public AdoptionRequestsListPage simulateNotificationSuccess() {
        click(NOTIFICATION_SUCCESS);
        return new AdoptionRequestsListPage(driver);
    }

    public AdoptionRequestsListPage simulateNotificationTimeout() {
        click(NOTIFICATION_TIMEOUT);
        return new AdoptionRequestsListPage(driver);
    }

    public AdoptionRequestsListPage simulateNotificationNetworkError() {
        click(NOTIFICATION_NETWORK_ERROR);
        return new AdoptionRequestsListPage(driver);
    }

    public AdoptionRequestsListPage simulateNotificationUnexpectedFailure() {
        click(NOTIFICATION_UNEXPECTED_FAILURE);
        return new AdoptionRequestsListPage(driver);
    }

    public AdoptionRequestsListPage openCurrentPage() {
        driver.navigate().refresh();
        return new AdoptionRequestsListPage(driver);
    }

    public String pageSource() {
        return driver.getPageSource();
    }

}