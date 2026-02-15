package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AccuWeatherPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By searchBox = By.className("search-input");
    private By firstResult = By.xpath("/html/body/div/div[6]/div[1]/div[1]/div[2]/a[1]");
    private By highTemp = By.xpath("//div[@class='body-item']//p/b");
    private By cookieBtn = By.id("ketch-banner-button-primary");

    public AccuWeatherPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));

    }

    public void open() {
        driver.get("https://www.accuweather.com");
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
    }

    public void acceptCookies() {
        try {
            WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(cookieBtn));
            btn.click();
        } catch (Exception ignored) {
        }
    }

    public void searchCity(String cityName) {
        WebElement box = wait.until(ExpectedConditions.elementToBeClickable(searchBox));
        box.sendKeys(cityName, Keys.ENTER);

        // Maximum wait time
        // Polling frequency
        Wait<WebDriver> fwait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(40)) // Maximum wait time
                .pollingEvery(Duration.ofSeconds(5)) // Polling frequency
                .ignoring(NoSuchElementException.class); // Ignore NoSuchElementException during polling
        fwait.until(ExpectedConditions.elementToBeClickable(firstResult)).click();

        // Clear ads
        try {
            WebElement iframe = driver.findElement(By.id("google_ads_iframe_/6581/web/za/interstitial/admin/search_0"));
            driver.switchTo().frame(iframe);
            driver.findElement(By.id("dismiss-button")).click();
            driver.switchTo().defaultContent();
        } catch (Exception e) {
            System.out.println("Ads pop up not found: " + e.getMessage());
        }
    }

    public String getHighTemp() {
        String temp = wait.until(ExpectedConditions.visibilityOfElementLocated(highTemp)).getText();
        return temp.replaceAll("[Hi: °]*", "");
    }

}
