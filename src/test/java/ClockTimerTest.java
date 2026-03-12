import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class ClockTimerTest {

    private AndroidDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    public void setUp() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName("android")
                .setPlatformVersion("9.0") // ודאי שזו הגרסה באמולטור שלך
                .setDeviceName("emulator-5554")
                .setAppPackage("com.google.android.deskclock")
                .setAppActivity("com.android.deskclock.DeskClock")
                .setAutomationName("UiAutomator2")
                .setNoReset(false)
                .setFullReset(false);

        // חיבור לשרת Appium
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    @DisplayName("משימה 1: בדיקת טיימר באפליקציית השעון")
    public void testTimerFunctionality() {
        // 1. ודאי שהאפליקציה עלתה (בדיקת נוכחות אלמנט ראשי)
        WebElement mainClock = wait.until(ExpectedConditions.presenceOfElementLocated(
                AppiumBy.id("com.google.android.deskclock:id/action_bar_root")));
        Assertions.assertTrue(mainClock.isDisplayed(), "האפליקציה לא עלתה בהצלחה");

        // 2. לחצי על טימר (Timer)
        WebElement timerTab = driver.findElement(AppiumBy.accessibilityId("Timer"));
        timerTab.click();

        // 3. הגדירי שעה (נקיש למשל 1, 0, 0 עבור דקה אחת)
        // הערה: המזהים עשויים להשתנות מעט, השתמשתי ב-ID הסטנדרטי של גוגל
        driver.findElement(AppiumBy.id("com.google.android.deskclock:id/timer_setup_digit_1")).click();
        driver.findElement(AppiumBy.id("com.google.android.deskclock:id/timer_setup_digit_0")).click();
        driver.findElement(AppiumBy.id("com.google.android.deskclock:id/timer_setup_digit_0")).click();

        // 4. ודאי שהספרות הנלחצות נקלטו בהצלחה בחלק העליון
        WebElement timerDisplay = driver.findElement(AppiumBy.id("com.google.android.deskclock:id/timer_setup_time_field"));
        String timeText = timerDisplay.getText();
        Assertions.assertTrue(timeText.contains("1") && timeText.contains("00"), "הזמן לא נקלט כראוי בתצוגה");

        // 5. לחצי על הפעלת הטימר (Start)
        WebElement startButton = driver.findElement(AppiumBy.accessibilityId("Start"));
        startButton.click();

        // וידוא שהטיימר התחיל לרוץ (בדיקת כפתור Pause/Stop)
        WebElement stopButton = wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.accessibilityId("Pause")));
        Assertions.assertTrue(stopButton.isDisplayed(), "הטיימר לא התחיל לפעול");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}