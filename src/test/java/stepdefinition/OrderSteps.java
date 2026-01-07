package stepdefinition;

import Pages.*;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class OrderSteps {

    private WebDriver driver;
    private HomePage homePage;
    private LoginPage loginPage;
    private ProductListPage productListPage;
    private ProductPage productPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;
    private OrderConfirmationPage orderConfirmationPage;

    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        homePage = new HomePage(driver);
        loginPage = new LoginPage(driver);
        productListPage = new ProductListPage(driver);
        productPage = new ProductPage(driver);
        cartPage = new CartPage(driver);
        checkoutPage = new CheckoutPage(driver);
        orderConfirmationPage = new OrderConfirmationPage(driver);
    }

    @After
    public void tearDown() {
        if (driver != null) driver.quit();
    }

    @Given("User opens {string}")
    public void user_opens(String url) {
        driver.get(url);
    }

    @When("User logs in with email {string} and password {string}")
    public void user_logs_in(String email, String password) {
        homePage.clickLogin();
        loginPage.login(email, password);
    }

    @When("User navigates to Computers -> Desktops")
    public void user_navigates_to_computers_desktops() {
        homePage.navigateToDesktops();
    }

    @When("User selects product {string}")
    public void user_selects_product(String productName) {
        productListPage.openProductByName(productName);
    }

    @When("User adds product to cart")
    public void user_adds_product_to_cart() {
        productPage.addToCart();
    }

    @When("User accepts Terms and Conditions and proceeds to checkout")
    public void user_accepts_terms_and_proceeds_to_checkout() {
        cartPage.acceptTermsAndCheckout();
    }

    @When("User completes billing and shipping details")
    public void user_completes_billing_and_shipping_details() {
        checkoutPage.completeBillingAndShippingIfPresent();
    }

    @When("User selects payment method {string}")
    public void user_selects_payment_method(String paymentMethod) {
        checkoutPage.selectPaymentMethodCODAndContinue();
    }

    @When("User confirms the order")
    public void user_confirms_the_order() {
        checkoutPage.confirmOrder();
    }

    @Then("Order number is captured and printed")
    public void order_number_is_captured_and_printed() {
        String orderNumber = orderConfirmationPage.captureOrderNumber();
        System.out.println("Captured Order Number: " + orderNumber);
        Assert.assertNotEquals("ORDER_NUMBER_NOT_FOUND", orderNumber);
    }
}
