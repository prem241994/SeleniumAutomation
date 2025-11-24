package tests;

import base.BaseTest;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utility.YamlReader;
import pages.HomePage;

@Listeners({io.qameta.allure.testng.AllureTestNg.class})
@Epic("Home Page Tests")
public class HomePageTest extends BaseTest {
    private HomePage homePage;
    private String url;
    private String expectedTitle;
    private String query;
    private String searchExpectedTitle;

    public HomePageTest() {}

    @BeforeMethod
    public void initTestData() {
        url = YamlReader.getYamlValue("homepage.url");
        expectedTitle = YamlReader.getYamlValue("homepage.title");
        query = YamlReader.getYamlValue("search.query");
        searchExpectedTitle = YamlReader.getYamlValue("search.expectedTitle").toLowerCase();
        driver.get(url);
        homePage = new HomePage(driver);
    }

    @Test
    @Feature("Title Verification")
    @Description("Verify that the home page title contains the expected value from YAML.")
    public void testHomePageTitle() {
        String title = homePage.getTitle();
        Assert.assertTrue(title.contains(expectedTitle), "Title should contain '" + expectedTitle + "'");
    }

    @Test
    @Feature("Google Search")
    @Description("Verify that Google search works and the results page title contains the expected value from YAML.")
    public void testGoogleSearch() {
        homePage.search(query);
        Assert.assertTrue(driver.getTitle().toLowerCase().contains(searchExpectedTitle), "Search results page should be displayed");
    }
}
