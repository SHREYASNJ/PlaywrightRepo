package Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import Pages.LogoutPage;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.Properties;

public class BaseTest
{
    Page page;
    Playwright playwright;
    Browser browser;
    String baseurl;
    private static final String leftframe = "#Left-frame";

    @BeforeMethod(alwaysRun = true)
    public void setup() throws IOException {
        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
        prop.load(fis);
        //JAVA TERNARY OPERATOR
        String BrowserName= System.getProperty("browser")!=null ?System.getProperty("browser")
                : prop.getProperty("browser");
        String qaURL= System.getProperty("env")!=null ?System.getProperty("env") : prop.getProperty("env");

        playwright =Playwright.create();

        if("firefox".equals(BrowserName))
        {
            browser = playwright.firefox().launch();
        }
        else if ("safari".equals(BrowserName))
        {
            browser = playwright.webkit().launch();
        }
        else
        {
            browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        }

        page = browser.newPage();
        baseurl=prop.getProperty(qaURL+".baseurl");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        try {
            if (page != null && !page.isClosed()) {
                Locator logoutButton = page.frameLocator(leftframe)
                        .locator("#logout-btn");
                if (logoutButton.isVisible()) {
                    new LogoutPage(page).Logout_Buyer_Vendor();
                }
            }
        } finally {
            try {
                if (browser != null && browser.isConnected()) {
                    browser.close();
                }
            } finally {
                if (playwright != null) {
                    playwright.close();
                }
            }
        }
    }
}