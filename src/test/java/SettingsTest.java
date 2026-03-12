import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Collections;

public class SettingsTest {

    private AndroidDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    public void setUp() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName("android")
                .setPlatformVersion("9.0")
                .setDeviceName("emulator-5554")
                .setAppPackage("com.android.settings") // Capability מהמשימה
                .setAppActivity("com.android.settings.Settings") // Capability מהמשימה
                .setAutomationName("UiAutomator2");

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    @DisplayName("משימה 2: בדיקת אפליקציית Settings")
    public void testSettingsNavigation() {
        // 1. ודאי שהאפליקציה עלתה
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("com.android.settings:id/settings_homepage_container")));

        // 2. גללי עד System ולחצי עליו
        String systemText = SettingsMenu.SYSTEM.getMenuText();
        scrollToText(systemText);

        WebElement systemItem = driver.findElement(AppiumBy.androidUIAutomator(
                "new UiSelector().text(\"" + systemText + "\")"));
        systemItem.click();

        // 3. ודאי שנכנסנו לתפריט SYSTEM (לפי כותרת הדף)
        WebElement systemHeader = wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.androidUIAutomator("new UiSelector().text(\"System\")")));
        Assertions.assertTrue(systemHeader.isDisplayed(), "לא נכנסנו לתפריט System");

        // 4. לחצי על About Emulated Device (לפי המזהה במשימה)
        // הערה: בגרסאות מסוימות זה מופיע כ "About phone" או "About emulated device"
        scrollToText("About emulated device");
        WebElement aboutDevice = driver.findElement(AppiumBy.androidUIAutomator(
                "new UiSelector().textContains(\"About emulated device\")"));
        aboutDevice.click();

        // 5. ודאי שעלה דף About
        WebElement aboutHeader = wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.androidUIAutomator("new UiSelector().textContains(\"About\")")));
        Assertions.assertTrue(aboutHeader.isDisplayed(), "דף About לא נפתח");
    }

    // פונקציית עזר לגלילה - מבוססת על הקוד מהמצגת (עמוד 11-12)
    private void scrollToText(String text) {
        boolean found = false;
        int maxSwipes = 5;
        for (int i = 0; i < maxSwipes; i++) {
            try {
                if (driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"" + text + "\")")).isDisplayed()) {
                    found = true;
                    break;
                }
            } catch (Exception e) {
                swipeDown(); // קריאה לפונקציית הגלילה מהמצגת
            }
        }
    }

    // פונקציית ה-swipe המדויקת מהמצגת (עמ' 11-12)
    private void swipeDown() {
        Dimension size = driver.manage().window().getSize();
        Point start = new Point(size.getWidth() / 2, (int) (size.getHeight() * 0.75));
        Point end = new Point(size.getWidth() / 2, (int) (size.getHeight() * 0.25));

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence sequence = new Sequence(finger, 0);

        sequence.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), start.x, start.y));
        sequence.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        sequence.addAction(new Pause(finger, Duration.ofMillis(200)));
        sequence.addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), end.x, end.y));
        sequence.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(sequence));
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}