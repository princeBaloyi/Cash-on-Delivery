package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderConfirmationPage {

    private WebDriver driver;
    private WebDriverWait wait;
    private By orderNumberLabel = By.xpath("//div[@class='order-number']/strong");

    public OrderConfirmationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public String captureOrderNumber() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(orderNumberLabel)).getText();
    }
}
