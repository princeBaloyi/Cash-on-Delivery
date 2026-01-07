package Pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By loginLink = By.linkText("Log in");
    private By computersMenu = By.xpath("//ul[@class='top-menu']//a[contains(text(),'Computers')]");
    private By desktopsLink = By.xpath("//ul[@class='top-menu']//a[contains(text(),'Desktops')]");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(loginLink)).click();
    }

    public void navigateToDesktops() {
        WebElement computers = wait.until(ExpectedConditions.visibilityOfElementLocated(computersMenu));
        Actions actions = new Actions(driver);
        actions.moveToElement(computers).perform();
        wait.until(ExpectedConditions.elementToBeClickable(desktopsLink)).click();
    }
}
