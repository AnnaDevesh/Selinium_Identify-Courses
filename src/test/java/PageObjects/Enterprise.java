package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Enterprise {
    private WebDriver driver;

    @FindBy(xpath = "//a[text()='For Enterprise']")
    private WebElement enterprise;

    @FindBy(xpath = "//div[@class='css-3o18c4']")
    private WebElement form;

    @FindBy(id = "FirstName")
    private WebElement firstNameField;

    @FindBy(id = "LastName")
    private WebElement lastNameField;

    @FindBy(id = "Email")
    private WebElement emailField;

    @FindBy(id = "Phone")
    private WebElement phoneField;

    @FindBy(id = "rentalField9")
    private WebElement organizationDropdown;

    @FindBy(id = "Title")
    private WebElement jobTitleField;

    @FindBy(id = "Company")
    private WebElement companyField;

    @FindBy(id = "Employee_Range__c")
    private WebElement companySizeDropdown;

    @FindBy(xpath = "//select[@id='What_the_lead_asked_for_on_the_website__c']")
    private WebElement needsDropdown;

    @FindBy(id = "Country")
    private WebElement countryDropdown;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement submitButton;

    public Enterprise(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void clickEnterprise() {
        enterprise.click();
    }

    public WebElement getForm() {
        return form;
    }

    public void fillFirstName(String firstName) {
        firstNameField.sendKeys(firstName);
    }

    public void fillLastName(String lastName) {
        lastNameField.sendKeys(lastName);
    }

    public void fillEmail(String email) {
        emailField.sendKeys(email);
    }

    public void fillPhone(String phone) {
        phoneField.sendKeys(phone);
    }

    public void selectOrganization(String organization) {
        new Select(organizationDropdown).selectByVisibleText(organization);
    }

    public void fillJobTitle(String title) {
        jobTitleField.sendKeys(title);
    }

    public void fillCompany(String company) {
        companyField.sendKeys(company);
    }

    public void selectCompanySize(String size) {
        new Select(companySizeDropdown).selectByVisibleText(size);
    }

    public void selectNeeds(String needs) {
        new Select(needsDropdown).selectByVisibleText(needs);
    }

    public void selectCountry(String country) {
        new Select(countryDropdown).selectByVisibleText(country);
    }

    public void submitForm() {
        submitButton.click();
    }
}
