Feature:Testing login functionality 
@login
Scenario:Login Common for all scenarios
Given user should naviagate to "https://www.saucedemo.com/"
When user validate title of LoginPage "Swag Labs"
When user validate url of LoginPage "https://www.saucedemo.com/"
Then user Should verify Accepted username and password
When user should perform login 
Then click on login button

@product
Scenario:Product Page validattion
Given user should validate Product page title "Swag Labs"
When user should validate Product page url as "https://www.saucedemo.com/inventory.html"
When user should validate product page logo
And user check Product Filter text
Then user check footer links
When user check products on page
And user will click on product
And user user will verify product price
Then user click on continueShooping button
When user verify product in cart
Then user click on checkout button

@address
Scenario:Address Page Validation
Given user verify AddressPage title "Swag Labs"
When user verify AddressPage url as "https://www.saucedemo.com/checkout-step-one.html"
And user verify AddressPage Logo
And user  verify AddressPage Header
Then user verify Address page Footer links
Then user should enter Address Details  

@payment
Scenario:Payment Page Validation
Given user verify PaymentPage title "Swag Labs"
When user verify PaymentPage url as "https://www.saucedemo.com/checkout-step-two.html"
And user verify PaymentPage Logo
And user  verify PaymentPage Header
Then user verify PaymentPage  Footer links
When user verify Payment information
And user verify shipping information
Then user verify payment price on page

@confirmOrder
Scenario:Confirm Order Page Validation
Given user verify ConfirmOrderPage title "Swag Labs"
When user verify ConfirmOrderPage url as "https://www.saucedemo.com/checkout-complete.html"
And user verify ConfirmOrderPage Logo
And user  verify ConfirmOrderPage Header
Then user verify ConfirmOrderPage  Footer links
When user verify ConfirmOrderPage message
Then user verify ConfirmOrderPage Delievery message


