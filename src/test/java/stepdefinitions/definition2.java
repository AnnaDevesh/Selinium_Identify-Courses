package stepdefinitions;

import PageObjects.Enterprise;
import io.cucumber.java.en.*;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.apache.logging.log4j.*;
import org.apache.logging.log4j.Logger;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
public class definition2 {
    private WebDriver driver;
    private JavascriptExecutor js;
    private Enterprise page2;
    Logger logs;

    @Given("Website is opened")
    public void websiteIsOpened() {
        driver = Hooks.driver;
        logs=Hooks.logvar;
        driver.get("https://www.coursera.org/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        page2 = new Enterprise(driver);
    }

    @When("User scrolls to bottom of the page")
    public void userScrollsToBottomOfThePage() {
        js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
        logs.info("Scrolled down to the Bottom of the page");
    }

    @And("clicks for Enterprise")
    public void clicksForEnterprise() {
        page2.clickEnterprise();
        logs.info("Clicked for Enterprice Link");
    }

    @Then("User scroll until the form is visible")
    public void userScrollUntilTheFormIsVisible() {
        WebElement form = page2.getForm();
        js.executeScript("arguments[0].scrollIntoView(true);", form);
        logs.info("Scroll until");
    }

    @And("Enter details from Excel row {int}")
    public void enterDetailsFromExcelRowRowNumber(int r) throws Exception {
        FileInputStream file=new FileInputStream(new File("C:\\Users\\2408676\\IdeaProjects\\FinalProject\\src\\test\\resources\\formfetching.xlsx"));
        XSSFWorkbook workbook=new XSSFWorkbook(file);
        XSSFSheet sheet=workbook.getSheet("Sheet1");
        XSSFRow row=sheet.getRow(r);
        page2.fillFirstName(row.getCell(0).toString());
        page2.fillLastName(row.getCell(1).toString());
        page2.fillEmail(row.getCell(2).toString());
        page2.fillPhone(row.getCell(3).getRawValue());
        page2.selectOrganization(row.getCell(4).toString());
        page2.fillJobTitle(row.getCell(5).toString());
        page2.fillCompany(row.getCell(6).toString());
        page2.selectCompanySize(row.getCell(7).toString());
        page2.selectNeeds(row.getCell(8).toString());
        page2.selectCountry(row.getCell(9).toString());
        page2.submitForm();
    }
    @And("capture the screenshot")
    public void captureTheScreenshot() throws InterruptedException {
        TakesScreenshot take = (TakesScreenshot) driver;
        Thread.sleep(5000);
        File src = take.getScreenshotAs(OutputType.FILE);
        File dest = new File(System.getProperty("user.dir") + "//target//error.png");
        src.renameTo(dest);
    }



}
