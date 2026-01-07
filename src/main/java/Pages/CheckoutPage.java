package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By billingContinue = By.xpath("//input[@onclick='Billing.save()']");
    private By shippingContinue = By.xpath("//input[@onclick='Shipping.save()']");
    private By paymentMethodCOD = By.id("paymentmethod_0");
    private By paymentInfoContinue = By.xpath("//input[@onclick='PaymentInfo.save()']");
    private By confirmOrderBtn = By.xpath("//input[@onclick='ConfirmOrder.save()']");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void completeBillingAndShippingIfPresent() {
        wait.until(ExpectedConditions.elementToBeClickable(billingContinue)).click();
        wait.until(ExpectedConditions.elementToBeClickable(shippingContinue)).click();
    }

    public void selectPaymentMethodCODAndContinue() {
        wait.until(ExpectedConditions.elementToBeClickable(paymentMethodCOD)).click();
        driver.findElement(paymentInfoContinue).click();
    }

    public void confirmOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(confirmOrderBtn)).click();
    }
}
