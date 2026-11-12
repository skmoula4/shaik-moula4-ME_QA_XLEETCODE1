package demo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.TimeoutException;
import java.util.logging.Level;
import io.github.bonigarcia.wdm.WebDriverManager;

public class TestCases {
    ChromeDriver driver;

    public TestCases() {
        System.out.println("Constructor: TestCases");

        WebDriverManager.chromedriver().timeout(30).setup();
        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        // Set log level and type
        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);

        // Set path for log file
        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "chromedriver.log");

        driver = new ChromeDriver(options);

        // Set browser to maximize and wait
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

    }

    public void endTest() {
        System.out.println("End Test: TestCases");
        driver.close();
        driver.quit();

    }

    public void testCase01() {
        /*
         * Open the browser.
         * Navigate to the LeetCode website using get("https://leetcode.com/") method.
         * Store the current URL in a String variable using getCurrentUrl() method.
         * Verify whether the current URL contains the word "leetcode".
         * If the URL contains "leetcode", then the test case is PASS.
         * Else, the test case is FAIL.
         */
        System.out.println("Start Test case: testCase01");
        driver.get("https://leetcode.com/");

        String CurrentURL = driver.getCurrentUrl();
        if (CurrentURL.contains("leetcode")) {
            System.out.println("Test Case 01 PASS");
        } else {
            System.out.println("Test Case 01 FAIL");
        }

        System.out.println("End Test case: testCase01");
    }

    public void testCase02() throws Exception {
        /*
         * Launch the Chrome browser.
         * Open the URL using the WebDriver get() method.
         * Scroll the page using JavaScript Executor and click on the View Questions
         * link using XPath://a[@href='/problemset/']
         * Wait for the next page to load and store the URL using the getCurrentUrl()
         * method.
         * Verify whether the current URL contains problemset.
         * Using a for loop, retrieve the first 5 questions using XPath://a[@id='"+i+"']
         * Print the name of each question using the getText() method.
         * Within the for loop, click on each question and get its title using the
         * getTitle() method.
         * Verify whether the question name is equal to the page title.
         * Navigate back to the previous page to click on the next question.
         * Repeat the same steps for the remaining questions.
         * Come out of the loop and close the browser.
         */
        System.out.println("Start Test case: testCase02");
        driver.get("https://leetcode.com/");
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement ViewQuestion = driver.findElement(By.xpath("//a[@href='/problemset/']"));
        js.executeScript("arguments[0].scrollIntoView(true);", ViewQuestion);
        ViewQuestion.click();
        Thread.sleep(2000);

        String CurrentUrl = driver.getCurrentUrl();
        if (CurrentUrl.contains("problemset")) {
            System.out.println("Current URL contains Probem set");
        } else {
            System.out.println("Current URL does not contains Problem set");
        }
        for (int i = 1; i <= 5; i++) {
            WebElement question = driver.findElement(By.xpath("//a[@id='" + i + "']"));
            String questionText = question.getText();

            System.out.println(questionText);
            question.click();
            Thread.sleep(2000);
            String problemTitle = driver.getTitle();
            String[] title = problemTitle.split(" - ", 2);
            System.out.println(title[0]);
            if (questionText.toLowerCase().contains(title[0].toLowerCase())) {
                System.out.println(i + " Question name is equal to the page title");
            } else {
                System.out.println(i + " Question name is not equal to the page title");
            }
            driver.navigate().back();
            Thread.sleep(2000);

        }
        System.out.println("End Test case: testCase02");

    }

    public void testCase03() throws Exception {
        /*
         * Open the browser.
         * Navigate to the LeetCode website using get("https://leetcode.com/") method.
         * Click on the "Questions" link on the homepage.
         * Locate the first problem, i.e., "Two Sum".
         * Click on the "Two Sum" problem.
         * Store the current URL in a String variable using getCurrentUrl() method.
         * Verify whether the current URL contains "two-sum".
         * If the URL contains "two-sum", then the test case is PASS.
         * Else, the test case is FAIL.
         */
        System.out.println("Start Test case: testCase03");
        driver.get("https://leetcode.com/");
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement ViewQuestion = driver.findElement(By.xpath("//a[@href='/problemset/']"));
        js.executeScript("arguments[0].scrollIntoView(true);", ViewQuestion);
        ViewQuestion.click();
        Thread.sleep(2000);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.xpath("//div[text()='1. Two Sum']"))));
        WebElement twoSum = driver.findElement(By.xpath("//div[text()='1. Two Sum']"));
        twoSum.click();
        String currentURL = driver.getCurrentUrl();
        if (currentURL.contains("two-sum")) {
            System.out.println("Current URL contains two-sum");
        } else {
            System.out.println("Current URL does not contains two-sum");
        }

        System.out.println("End Test case: testCase03");
    }

    public void testCase04() throws Exception {
        /*
         * Open the browser.
         * Navigate to the LeetCode website using get("https://leetcode.com/") method.
         * Click on the "Questions" link on the homepage.
         * Locate the first problem, i.e., "Two Sum".
         * Click on the "Two Sum" problem.
         * Click on the "Submissions" tab.
         * Locate the message displayed on the Submissions page.
         * Store the displayed text in a String variable using getText() method.
         * Verify whether the displayed text contains "Register or Login".
         * If the text contains "Register or Login", then the test case is PASS.
         * Else, the test case is FAIL.
         */
         System.out.println("Start Test case: testCase04");
        driver.get("https://leetcode.com/");
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement ViewQuestion = driver.findElement(By.xpath("//a[@href='/problemset/']"));
        js.executeScript("arguments[0].scrollIntoView(true);", ViewQuestion);
        ViewQuestion.click();
        Thread.sleep(2000);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.xpath("//div[text()='1. Two Sum']"))));
        WebElement twoSum = driver.findElement(By.xpath("//div[text()='1. Two Sum']"));
        twoSum.click();

        By submissionsTab = By.xpath("//*[self::div or self::a or self::span][normalize-space(.)='Submissions']");
        WebElement tab = wait.until(ExpectedConditions.presenceOfElementLocated(submissionsTab));
        try {
            wait.until(ExpectedConditions.elementToBeClickable(submissionsTab)).click();
        } catch (Exception e) {
            js.executeScript("arguments[0].click();", tab);
        }

        WebElement loginOrRegisterBtn = driver.findElement(By.xpath("//a[text()='Register or Log in']"));
        wait.until(ExpectedConditions.textToBePresentInElement(loginOrRegisterBtn, "//a[text()='Register or Log in']"));

        String ButtonText = loginOrRegisterBtn.getText();
        if (ButtonText.contains("Register or Log in")) {
            System.out.println("Register or Log in is displayed");
        } else {
            System.out.println("Register or Log in is not displayed");
        }
    }

}
