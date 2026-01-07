Feature: Place order on Demo Web Shop

  Scenario: Login, add "Build your own cheap computer" to cart and checkout with CoD
    Given User opens "https://demowebshop.tricentis.com"
    When User logs in with email "princeb9302@gmail.com" and password "Password123"
    And User navigates to Computers -> Desktops
    And User selects product "Build your own cheap computer"
    And User adds product to cart
    And User accepts Terms and Conditions and proceeds to checkout
    And User completes billing and shipping details
    And User selects payment method "Cash On Delivery"
    And User confirms the order
    Then Order number is captured and printed