package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class TestClass {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.get("https://www.coursera.org/search?query=web%20development");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));

        String parentHandle=driver.getWindowHandle();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@class='cds-9 css-5t8l4v cds-10']/li[1]"))).click();

        List<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(1));
        Thread.sleep(2000);

        String rating1=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='css-2qp4i2 cds-168']//div[contains(@aria-label,'stars')]"))).getText();
        System.out.println("Rating of 1st course: " + rating1);
        String time1 = driver.findElement(By.xpath("//div[@class='css-2qp4i2 cds-168']//div[text()='Flexible schedule']/following-sibling::div/div[1]")).getText();
        System.out.println(time1);
        WebElement title1 = driver.findElement(By.xpath("//div[@class='cds-9 css-1gouapd cds-10']//h1"));
        System.out.println("Title of the course1: " + title1.getText());
        driver.close();

        driver.switchTo().window(parentHandle);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@class='cds-9 css-5t8l4v cds-10']/li[2]"))).click();

        List<String> tabs1=new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs1.get(1));
        try {
            WebElement rating2 = driver.findElement(By.xpath("//div[@class='css-2qp4i2 cds-168']//div[contains(@aria-label,'stars')]"));
            System.out.println("Rating of 1st course: " + rating2.getText());
        }
        catch (Exception e){
            WebElement rating2 = driver.findElement(By.xpath("//div[@class='css-2qp4i2 cds-168']//div[contains(@aria-label,'stars')]"));
            System.out.println("Rating of 1st course: " + rating2.getText());
        }

        try {
            WebElement time2 = driver.findElement(By.xpath("//div[@class='css-2qp4i2 cds-168']//div[text()='Flexible schedule']/following-sibling::div/div[1]"));
            System.out.println(time2.getText());
        }
        catch(Exception e){
            WebElement time2 = driver.findElement(By.xpath("//div[@class='css-2qp4i2 cds-168']//div[text()='Flexible schedule']/following-sibling::div/div[1]"));
            System.out.println(time2.getText());
        }

        try{
            WebElement title2 = driver.findElement(By.xpath("//div[@class='cds-9 css-1gouapd cds-10']//h1"));
            System.out.println("Title of the course1: " + title2.getText());
        }catch (Exception e) {
            WebElement title2 = driver.findElement(By.xpath("//div[@class='cds-9 css-1gouapd cds-10']//h1"));
            System.out.println("Title of the course1: " + title2.getText());
        }

        driver.close();
        driver.switchTo().window(parentHandle);
    }
}
