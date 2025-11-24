package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class HomePage {
    private WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public String getTitle() {
        return driver.getTitle();
    }

    // Locator for the search box
    private By searchBox = By.name("q");

    // Method to search for a query
    public void search(String query) {
        driver.findElement(searchBox).sendKeys(query + Keys.ENTER);
    }
}
