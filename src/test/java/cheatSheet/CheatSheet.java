package cheatSheet;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert; // TestNG assertions
import org.testng.SkipException;

import java.io.File;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.apache.commons.io.FileUtils;

/**
 * ============================================
 * CheatSheet Utility Class for Selenium QA
 * All methods are static for easy reference
 * Use in any project by importing:
 * import com.example.qa.utils.CheatSheet;
 * ============================================
 */
public class CheatSheet {

    // ===============================
    // 1️⃣ Click an element safely
    // ===============================
    public static void clickElement(WebElement element) {
        element.click();
    }

    // ===============================
    // 2️⃣ Type text into an input
    // ===============================
    public static void typeText(WebElement element, String text) {
        element.clear();
        element.sendKeys(text);
    }

    // ===============================
    // 3️⃣ Dropdown selection helpers
    // ===============================
    public static void selectByText(WebElement element, String text) {
        Select dropdown = new Select(element);
        dropdown.selectByVisibleText(text);
    }

    public static void selectByIndex(WebElement element, int index) {
        Select dropdown = new Select(element);
        dropdown.selectByIndex(index);
    }

    public static void selectByValue(WebElement element, String value) {
        Select dropdown = new Select(element);
        dropdown.selectByValue(value);
    }

    // ===============================
    // 4️⃣ Assertions
    // ===============================
    public static void assertEquals(String actual, String expected) {
        Assert.assertEquals(actual, expected);
    }

    public static void assertTrue(boolean condition, String message) {
        Assert.assertTrue(condition, message);
    }

    public static void assertFalse(boolean condition, String message) {
        Assert.assertFalse(condition, message);
    }

    public static void assertNotNull(Object object, String message) {
        Assert.assertNotNull(object, message);
    }

    // ===============================
    // 5️⃣ Wait helpers
    // ===============================
    // Implicit wait
    public static void setImplicitWait(WebDriver driver, int seconds) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
    }

    // Explicit wait
    public static WebElement waitForVisibility(WebDriver driver, By locator, int seconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    // ===============================
    // 6️⃣ Conditional test skipping
    // ===============================
    public static void skipTestIf(boolean condition, String message) {
        if (condition) {
            throw new SkipException(message);
        }
    }

    // ===============================
    // 7️⃣ Stop current test early
    // ===============================
    public static void stopTestIf(boolean condition) {
        if (condition) return;
    }

    // ===============================
    // 8️⃣ Alerts handling
    // ===============================
    public static void acceptAlert(WebDriver driver) {
        driver.switchTo().alert().accept();
    }

    public static void dismissAlert(WebDriver driver) {
        driver.switchTo().alert().dismiss();
    }

    public static void typeAlert(WebDriver driver, String text) {
        driver.switchTo().alert().sendKeys(text);
    }

    public static String getAlertText(WebDriver driver) {
        return driver.switchTo().alert().getText();
    }

    // ===============================
    // 9️⃣ Frames handling
    // ===============================
    public static void switchToFrame(WebDriver driver, String frameNameOrId) {
        driver.switchTo().frame(frameNameOrId);
    }

    public static void switchToDefaultContent(WebDriver driver) {
        driver.switchTo().defaultContent();
    }

    // ===============================
    // 🔟 Windows / Tabs
    // ===============================
    public static void switchToWindow(WebDriver driver, String windowHandle) {
        driver.switchTo().window(windowHandle);
    }

    public static void switchToNewWindow(WebDriver driver) {
        for (String handle : driver.getWindowHandles()) {
            driver.switchTo().window(handle);
        }
    }

    // ===============================
    // 11️⃣ Screenshots
    // ===============================
    public static void takeScreenshot(WebDriver driver, String folderPath) throws Exception {
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        File dest = new File(folderPath + "/screenshot_" + timestamp + ".png");
        FileUtils.copyFile(src, dest);
    }

    // ===============================
    // 12️⃣ Scroll into view
    // ===============================
    public static void scrollIntoView(WebDriver driver, WebElement element) {
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }

    // ===============================
    // 13️⃣ Check if element exists
    // ===============================
    public static boolean isElementPresent(WebDriver driver, By locator) {
        List<WebElement> elements = driver.findElements(locator);
        return elements.size() > 0;
    }

    // ===============================
    // 14️⃣ Loop with conditional stop
    // ===============================
    public static void clickStepsUntilIndex(List<WebElement> steps, int stopIndex) {
        for (int i = 0; i < steps.size(); i++) {
            if (i == stopIndex) {
                System.out.println("Stopping at step " + stopIndex);
                break;
            }
            steps.get(i).click();
        }
    }

    // ===============================
    // 15️⃣ Sleep helper (use only if necessary)
    // ===============================
    public static void sleep(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // ===============================
    // 16️⃣ Daily QA workflow tips (comments)
    // ===============================
    /*
        1. Always write assertions for validations.
        2. Prefer explicit waits over Thread.sleep().
        3. Use .git in project root for version control.
        4. Stage → Commit → Push often.
        5. Skip tests temporarily using skipTestIf() or enabled=false/@Ignore.
        6. Stop tests dynamically with stopTestIf().
        7. Take screenshots for debugging.
        8. Use Page Object Model (POM) for maintainable tests.
    */
}
