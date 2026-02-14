package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WeatherSAPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By searchBox = By.id("search");
    private By highTemp = By.xpath("//ul/li[3]/a[2]/span[1]");

    public WeatherSAPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    public void open() {
        driver.get("https://www.weathersa.co.za/");
        driver.manage().window().maximize();
    }

    public void searchCity(String cityName) {
        WebElement box = wait.until(ExpectedConditions.elementToBeClickable(searchBox));
        box.sendKeys(cityName, Keys.ENTER);
    }

    public String getHighTemp() {
        String temp = wait.until(ExpectedConditions.visibilityOfElementLocated(highTemp)).getText();
        return temp.replaceAll("[°C]*", "");
    }
}
