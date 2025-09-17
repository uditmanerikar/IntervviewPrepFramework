package org.example.PageClasses;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class BaseClass {
    public static WebDriver driver;
    private Properties p;

    public void setup(String br) throws IOException {
        FileReader f = new FileReader("src/main/java/org/example/Resources/Config.properties");
        p = new Properties();
        p.load(f);

        if (br == null || br.isEmpty()) {
            throw new IllegalArgumentException("Browser cannot be empty");
        }

        switch (br.toLowerCase()) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver();
                break;

            case "edge":
                WebDriverManager.edgedriver().setup();
                EdgeOptions e1 = new EdgeOptions();
                e1.addArguments("--guest", "--remote-allow-origins=*");
                driver = new EdgeDriver(e1);
                break;

            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver();
                break;

            default:
                throw new IllegalArgumentException("Unsupported browser: " + br);
        }

        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(p.getProperty("URL"));
    }

    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    public String randomString() {
        return RandomStringUtils.randomAlphabetic(5);
    }

    public String randomNumber() {
        return RandomStringUtils.randomNumeric(5);
    }

    public String getProperty(String key) {
        return p.getProperty(key);
    }

    public static String takeScreenshot(String testName) throws IOException {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);
        File file = new File(System.getProperty("user.dir") + "/Screenshots/" + testName + ".png");
        file.getParentFile().mkdirs(); // create folder if missing
        FileUtils.copyFile(source, file);
        return file.getAbsolutePath();
    }
}
