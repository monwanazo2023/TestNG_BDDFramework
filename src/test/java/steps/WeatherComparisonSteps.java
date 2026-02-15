package steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import pages.AccuWeatherPage;
import pages.WeatherSAPage;

public class WeatherComparisonSteps {

    WebDriver driver;
    AccuWeatherPage accuPage;
    WeatherSAPage saPage;
    String hAccuWeather;
    String hWeatherSA;

    @Given("I open AccuWeather")
    public void iOpenAccuWeather() {
        EdgeOptions options = new EdgeOptions();
        options.setPageLoadStrategy(org.openqa.selenium.PageLoadStrategy.EAGER);
        driver = new EdgeDriver(options);
        driver.manage().deleteAllCookies();
        accuPage = new AccuWeatherPage(driver);
//        saPage = new WeatherSAPage(driver);
        accuPage.open();
        accuPage.acceptCookies();
    }

    @And("I search AccuWeather for {string}")
    public void iSearchAccuWeatherForCity(String cityName) {
        accuPage.searchCity(cityName);
    }

    @And("I search WeatherSA for {string}")
    public void iSearchWeatherSAForCity(String cityName) {
        saPage.searchCity(cityName);
    }

    @When("I retrieve the high temperature from AccuWeather")
    public void iRetrieveAccuWeatherTemp() {
        hAccuWeather = accuPage.getHighTemp();
        System.out.println("AccuWeather High Temperature: " + hAccuWeather);
    }

    @And("I open WeatherSA")
    public void iOpenWeatherSA() {
        saPage = new WeatherSAPage(driver);
        saPage.open();
    }

    @And("I retrieve the high temperature from WeatherSA")
    public void iRetrieveWeatherSATemp() {
        hWeatherSA = saPage.getHighTemp();
        System.out.println("WeatherSA High Temperature: " + hWeatherSA);
    }

    @Then("the high temperatures should match")
    public void compareTemperatures() {
        String errMsg = String.format("High temperatures do not match! AccuWeather: %s, WeatherSA: %s", hAccuWeather, hWeatherSA);
        Assert.assertEquals(hAccuWeather, hWeatherSA, errMsg);
        driver.close();
    }
}
