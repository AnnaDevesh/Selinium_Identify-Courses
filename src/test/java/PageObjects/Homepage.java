package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class Homepage {
    WebDriver driver;
    public Homepage(WebDriver driver){
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }
    @FindBy(xpath = "//input[@id='search-autocomplete-input']")
    private WebElement Searchbar;

    @FindBy(xpath = "//input[@id='cds-react-aria-:Rhlbdj2tacqkqikta:']")
    private WebElement language;

    @FindBy(xpath = "//input[@id='cds-react-aria-:Rhlbdj4tacqkqikta:']")
    private WebElement level;

    @FindBy(xpath = "//button[contains(@data-track-component,'language')]/span")
    private WebElement extralanguages;

    @FindBy(xpath = "//div[contains(@data-testid,'language')]")
    private List<WebElement> langs;

    @FindBy(xpath = "//div[contains(@data-testid,'productDifficultyLevel')]")
    private List<WebElement> levels;

    @FindBy(xpath = "//ul[@class='cds-9 css-5t8l4v cds-10']/li[1]")
    private WebElement first;

    @FindBy(xpath = "//ul[@class='cds-9 css-5t8l4v cds-10']/li[2]")
    private WebElement second;

    @FindBy(xpath = "//div[@class='css-2qp4i2 cds-168']//div[contains(@aria-label,'stars')]")
    private WebElement rating;

    @FindBy(xpath = "//div[@class='css-2qp4i2 cds-168']//div[text()='Flexible schedule']/following-sibling::div/div[1]")
    private WebElement timing;

    @FindBy(xpath = "//div[@class='cds-9 css-1gouapd cds-10']//h1")
    private WebElement title;


    public void search(String keys){
        Searchbar.sendKeys(keys);
    }
    public void clicksearch(){
        Searchbar.sendKeys(Keys.ENTER);
    }
    public void clickEnglishbox(){
        language.click();
    }
    public void clicklevelbox(){
        level.click();
    }
    public void showmorelangs(){
        extralanguages.click();
    }
    public List<WebElement> alllanguages(){
        return langs;
    }

    public List<WebElement> alllevels() {
        return levels;
    }
    public WebElement getMainElement(WebElement curr){
        return curr.findElement(By.xpath(".//div/span/span"));
    }
    public void clickFirst(){
        first.click();
    }
    public void clickSecond(){
        second.click();
    }
    public String getRating(){
        return rating.getText();
    }
    public String getTiming(){
        return timing.getText();
    }
    public String getTitle(){
        return title.getText();
    }
}
