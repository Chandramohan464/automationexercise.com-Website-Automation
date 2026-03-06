package base;

import org.junit.*;
import org.junit.rules.TestName;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.aventstack.extentreports.ExtentTest;

import io.github.bonigarcia.wdm.WebDriverManager;
import utils.ExtentManager;

public class BaseTest {

    protected WebDriver driver;
    protected ExtentTest test;

    @Rule
    public TestName testName = new TestName();

    @BeforeClass
    public static void setupReport() {
        ExtentManager.getReporter();
    }

    @Before
    public void setup() {

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("http://automationexercise.com");

        test = ExtentManager.createTest(testName.getMethodName());
    }

    @After
    public void teardown() {
        driver.quit();
    }

    @AfterClass
    public static void flushReport() {
        ExtentManager.flushReport();
    }
}