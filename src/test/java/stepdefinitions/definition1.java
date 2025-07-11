package stepdefinitions;

import PageObjects.Homepage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.* ;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class definition1 {
    WebDriver driver;
    Homepage page1;
    Logger logs;

    @Given("website is opened")
    public void website_is_opened() {
        driver=Hooks.driver;
        logs=Hooks.logvar;
        driver.get("https://www.coursera.org/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        page1 = new Homepage(driver);
    }

    @When("user enters {string}")
    public void user_enters_webdevelopment(String curr) {
        page1.search(curr);
        logs.info("Entered the data");
    }

    @When("click search button")
    public void click_search_button() {
        page1.clicksearch();
        page1.clickEnglishbox();
        page1.clicklevelbox();
        logs.info("clicked English language and clicked Beginner level and searched");
    }

    @Then("Extract course details of top 2")
    public void user_will_get_results() throws InterruptedException {
        logs.info("Got the results");
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));

        String parentHandle=driver.getWindowHandle();
        page1.clickFirst();
        List<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(1));
        Thread.sleep(2000);
        try {
            System.out.println("Rating of 1st course: " + page1.getRating());
        }catch (Exception e){
            System.out.println("Rating of 1st course: " + page1.getRating());
        }
        try{
            System.out.println("Learning time of 1st course: "+page1.getTiming());
        }catch (Exception e){
            System.out.println("Learning time of 1st course: "+page1.getTiming());
        }
        try{
            System.out.println("Title of the course1: " + page1.getTitle());

        }catch (Exception e){
            System.out.println("Title of the course1: " + page1.getTitle());
        }

        driver.close();
        driver.switchTo().window(parentHandle);

        page1.clickSecond();
        List<String> tabs1=new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs1.get(1));
        try {
            System.out.println("Rating of 2nd course: " + page1.getRating());
        }
        catch (Exception e){
            System.out.println("Rating of 2nd course: " + page1.getRating());
        }
        try {
            System.out.println("Learning time of 2nd course: "+page1.getTiming());
        }
        catch(Exception e){
            System.out.println("Learning time of 2nd course: "+page1.getTiming());
        }

        try{
            System.out.println("Title of the course1: " + page1.getTitle());
        }catch (Exception e) {
            System.out.println("Title of the course1: " + page1.getTitle());
        }

        driver.close();
        driver.switchTo().window(parentHandle);

    }

    @And("Extract and display all the languages and levels")
    public void extractAndDisplayAllTheLanguagesAndLevels() {
        logs.info("Showing all the languages");
        page1.showmorelangs();
        List<WebElement> languages = page1.alllanguages();
        System.out.println("Total languages are: " + languages.size());

        for (WebElement ele : languages) {
            WebElement curr = page1.getMainElement(ele);
            System.out.println(curr.getText().split("\\(")[0]);
        }
        logs.info("Showing all the levels");
        List<WebElement> levels = page1.alllevels();
        System.out.println("Total levels are: " + levels.size());

        for (WebElement ele : levels) {
            WebElement curr = page1.getMainElement(ele);
            System.out.println(curr.getText().split("\\(")[0]);
        }
    }
}
