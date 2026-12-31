package org.test.browser;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

/** The few things a person does on a page. Each one waits for its element first, so no test needs a sleep. */
public final class Ui {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public Ui(WebDriver driver, Duration timeout) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, timeout);
    }

    public WebElement waitFor(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    public void type(By locator, String text) {
        WebElement field = waitFor(locator);
        field.clear();
        field.sendKeys(text);
    }

    public void choose(By locator, String optionText) {
        new Select(waitFor(locator)).selectByVisibleText(optionText);
    }

    public String textOf(By locator) {
        return waitFor(locator).getText();
    }

    /** Doesn't wait, because "nothing there" can be the right answer. Wait for the page before you call this. */
    public List<WebElement> all(By locator) {
        return driver.findElements(locator);
    }
}
