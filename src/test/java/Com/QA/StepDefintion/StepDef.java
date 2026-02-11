package Com.QA.StepDefintion;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;

import com.microsoft.playwright.*;
import Com.QA.Pages.AddressPage;
import Com.QA.Pages.ConfirmedOrderPage;
import Com.QA.Pages.LoginPage;
import Com.QA.Pages.PaymentPage;
import Com.QA.Pages.ProductPage;
import Com.QA.Utilities.AddressDataReader;
import Com.QA.Utilities.PropertyReader;
import io.cucumber.java.en.*;

public class StepDef extends Base{

	@Given("user should naviagate to {string}")
	public void user_should_naviagate_to(String url) {
		pro=PropertyReader.init_prop();
		String browserName= pro.getProperty("browser").toLowerCase().trim();
		if(browserName.equals("chromium")) {
			playwright=Playwright.create();
			browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
			context=browser.newContext();
			page=context.newPage();
		}
		else if(browserName.equals("firefox")) {
			playwright=Playwright.create();
			browser=playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
			context=browser.newContext();
			page=context.newPage();
		}
		else if(browserName.equals("safari")) {
			playwright=Playwright.create();
			browser=playwright.webkit().launch(new BrowserType.LaunchOptions().setHeadless(false));
			context=browser.newContext();
			page=context.newPage();
		}

		login=new LoginPage(page);
		product=new ProductPage(page);
		address=new AddressPage(page);
		payment=new PaymentPage(page);
		confirm=new ConfirmedOrderPage(page);
		prop=AddressDataReader.init_properties();
		log=LogManager.getLogger(this.getClass());
		page.navigate(url);
		log.info("Url Passed...");
	}

	@When("user validate title of LoginPage {string}")
	public void user_validate_title_of_login_page(String title) {
		String ExpectedTitle= login.VerifyLoginPageTitle();
		System.out.println("Title : "+ExpectedTitle);

		if(ExpectedTitle.equals(title)) {
			Assert.assertTrue(true);
			log.info("Login title Matched");
		}
		else {
			Assert.assertTrue(false);
			log.warn("Login title not matched");
		}
	}

	@When("user validate url of LoginPage {string}")
	public void user_validate_url_of_login_page(String url) {
		String Expectedurl= login.VerifyLoginPageUrl();
		System.out.println("url : "+Expectedurl);

		if(Expectedurl.equals(url)) {
			Assert.assertTrue(true);
			log.info("Login url Matched");
		}
		else {
			Assert.assertTrue(false);
			log.info("Login url not Matched");
		}
	}

	@Then("user Should verify Accepted username and password")
	public void user_should_verify_accepted_username_and_password() {
		boolean found= login.VerifyUserNamePassword();

		if(found==true) {
			Assert.assertTrue(true);
			log.info("Login username password Matched");
		}
		else {
			Assert.assertTrue(false);
			log.warn("Login username password not Matched");
		}
	}
	@When("user should perform login")
	public void user_sould_perform_login() {
		login.performLogin(pro.getProperty("username"), pro.getProperty("password"));
		log.info("Succesfully Passed login details");
	}

	@When("user should send {string} and {string}")
	public void user_should_send_and(String string, String string2) {
	  login.performLogin(string, string2);
	}



	
	@Then("click on login button")
	public void click_on_login_button() {
		login.clickOnLoginButton();
		log.info("Clicked on login button");
	}

	@Given("user should validate Product page title {string}")
	public void user_should_validate_product_page_title(String title) {
		String ExpectedTitle= product.getTitleProductPage();

		if(ExpectedTitle.equals(title)) {
			Assert.assertTrue(true);
			log.info("Product Page title Matched");
		}
		else {
			Assert.assertTrue(false);
			log.warn("Login username password not Matched");
		}
	}

	@When("user should validate Product page url as {string}")
	public void user_should_validate_product_page_url_as(String url) {
		String Expectedurl= product.geturlProductPage();
		System.out.println("url : "+Expectedurl);

		if(Expectedurl.equals(url)) {
			Assert.assertTrue(true);
			log.info("Product Page url Matched");
		}
		else {
			Assert.assertTrue(false);
			log.warn("product page url not Matched");
		}
	}

	@When("user should validate product page logo")
	public void user_should_validate_product_page_logo() {
		boolean logofound= product.VerifyProductPageLogo();
		if(logofound==true) {
			Assert.assertTrue(true);
			log.info("product page logo Matched");
		}
		else {
			Assert.assertTrue(false);
			log.warn("product page logo not Matched");
		}
	}

	@When("user check Product Filter text")
	public void user_check_product_filter_text() {
		List<String>filterText= product.getProductFiterTexts();
		for(String text :filterText) {
			System.out.println(text);
		}
		log.info("validated all product filter text");
	}

	@Then("user check footer links")
	public void user_check_footer_links() {
		List<String> footerLinks=product.VerifyFooterLinks();
		System.out.println("Total Links in Footer : "+footerLinks.size());

		for(String link :footerLinks) {
			System.out.println(link);
		}
		log.info("validated all product footer text");
	}

	@When("user check products on page")
	public void user_check_products_on_page() {
		boolean productfound= product.VerifyProductLink();

		if(productfound==true) {
			Assert.assertTrue(true);
			log.info("product page products Matched");
		}
		else {
			Assert.assertTrue(false);
			log.warn("product page products not Matched");
		}
	}

	@When("user will click on product")
	public void user_will_click_on_product() {
		product.clickonProductLink();
		log.info("click on product link");
	}

	@When("user user will verify product price")
	public void user_user_will_verify_product_price() {
		String price= product.VerifyProductPrice();

		if(price.equals("$29.99")) {
			Assert.assertTrue(true);
			log.info("product price matched");
		}
		else {
			Assert.assertTrue(false);
			log.info("product price not matched");
		}
	}

	@Then("user click on continueShooping button")
	public void user_click_on_continue_shooping_button() {
		product.clickOnContinueShoppingButton();
		log.info("click on continue shopping button");
	}

	@When("user verify product in cart")
	public void user_verify_product_in_cart() {
		boolean productInCartFound= product.VerifyProductInCart();

		if(productInCartFound==true) {
			Assert.assertTrue(true);
			log.info("product in cart Matched");
		}
		else {
			Assert.assertTrue(false);
			log.warn("product in cart not Matched");
		}
	}

	@Then("user click on checkout button")
	public void user_click_on_checkout_button() {
		product.clickOnCheckoutButton();
		log.info("click on checkout button");
	}

	@Given("user verify AddressPage title {string}")
	public void user_verify_address_page_title(String title) {
		String ExpectedTitle= address.getTitleAddressPage();

		if(ExpectedTitle.equals(title)) {
			Assert.assertTrue(true);
			log.info("Address Page title Matched");
		}
		else {
			Assert.assertTrue(false);
			log.warn("Address Page title not Matched");
		}
	}
	@When("user verify AddressPage url as {string}")
	public void user_verify_address_page_url_as(String url) {
		String Expectedurl= address.geturlAddressPage();

		if(Expectedurl.equals(url)) {
			Assert.assertTrue(true);
			log.info("Address url title Matched");
		}
		else {
			Assert.assertTrue(false);
			log.warn("Address Page url not Matched");
		}
	}
	@When("user verify AddressPage Logo")
	public void user_verify_address_page_logo() {
		boolean logofound= address.verifyAddressPageLogo();

		if(logofound==true) {
			Assert.assertTrue(true);
			log.info("Address Page logo found");
		}
		else {
			Assert.assertTrue(false);
			log.warn("Address page logo not found");
		}
	}
	@When("user  verify AddressPage Header")
	public void user_verify_address_page_header() {
		boolean headerfound=address.verifyAddressPageHeader();

		if(headerfound==true) {
			Assert.assertTrue(true);
			log.info("Address Page header found");
		}
		else {
			Assert.assertTrue(false);
			log.warn("Address page Header not found");
		}
	}
	@Then("user verify Address page Footer links")
	public void user_verify_address_page_footer_links() {
		List<String>footerlinks= address.getfooterlinks();

		for(String link:footerlinks) {
			System.out.println(link);
		}
		log.info("validated footer links");
	}
	@Then("user should enter Address Details")
	public void user_should_enter_address_details() {
		address.EnterAddressData(prop.getProperty("fn"), prop.getProperty("ln"), prop.getProperty("add"));
		log.info("Succesfully validated address Details");
	}

	@Given("user verify PaymentPage title {string}")
	public void user_verify_payment_page_title(String title) {
		String Expectedtitle =payment.VerifyPaymentPageTitle();

		if(Expectedtitle.equals(title)) {
			Assert.assertTrue(true);
			log.info("Payment Page title Matched");
		}
		else {
			Assert.assertTrue(false);
			log.warn("Payment Page title not Matched");
		}
	}
	@When("user verify PaymentPage url as {string}")
	public void user_verify_payment_page_url_as(String url) {
		String Expectedurl =payment.VerifyPaymentPageUrl();

		if(Expectedurl.equals(url)) {
			Assert.assertTrue(true);
			log.info("Payment Page url Matched");
		}
		else {
			Assert.assertTrue(false);
			log.warn("Payment Page url not Matched");
		}
	}
	@When("user verify PaymentPage Logo")
	public void user_verify_payment_page_logo() {
		boolean logofound=payment.verifyPaymentPageLogo();

		if(logofound==true) {
			Assert.assertTrue(true);
			log.info("Payment Page logo found");
		}
		else {
			Assert.assertTrue(false);
			log.warn("Payment page logo not found");
		}
	}
	@When("user  verify PaymentPage Header")
	public void user_verify_payment_page_header() {
		boolean headerFound=payment.verifyPaymentPageHeader();

		if(headerFound==true) {
			Assert.assertTrue(true);
			log.info("Payment Page Header found");
		}
		else {
			Assert.assertTrue(false);
			log.warn("Payment page logo not found");
		}
	}
	@Then("user verify PaymentPage  Footer links")
	public void user_verify_payment_page_footer_links() {
		List<String> paymentfooter=payment.getPaymentfooterlinks();
		for(String text :paymentfooter) {
			System.out.println(text);
		}
		log.info("validated payment page footer links");
	}
	@When("user verify Payment information")
	public void user_verify_payment_information() {
		boolean payinfo= payment.VerifyPaymentInformationText();

		if(payinfo==true) {
			Assert.assertTrue(true);
			log.info("Payment Page information found");
		}
		else {
			Assert.assertTrue(false);
			log.warn("Payment page information not found");
		}
	}
	@When("user verify shipping information")
	public void user_verify_shipping_information() {
		boolean Shipinfo= payment.VerifyshippingInformationText();

		if(Shipinfo==true) {
			Assert.assertTrue(true);
			log.info("Payment Page Shippinginformation found");
		}
		else {
			Assert.assertTrue(false);
			log.warn("Payment page Shippinginformation not found");
		}
	}
	@Then("user verify payment price on page")
	public void user_verify_payment_price_on_page() {
		String priceinfo= payment.VerifyPaymentPrice();

		if(priceinfo.equals("Total: $32.39")) {
			Assert.assertTrue(true);
			log.info("Payment Page price Matched");
		}
		else {
			Assert.assertTrue(false);
			log.warn("Payment Page price not Matched");
		}
	}

	@Given("user verify ConfirmOrderPage title {string}")
	public void user_verify_confirm_order_page_title(String title) {
		String ExpectedTitle= confirm.getTitle();

		if(ExpectedTitle.equals(title)) {
			Assert.assertTrue(true);
			log.info("ConfirmOrder Page title Matched");
		}
		else {
			Assert.assertTrue(false);
			log.warn("ConfirmOrder Page title not Matched");
		}
	}
	@When("user verify ConfirmOrderPage url as {string}")
	public void user_verify_confirm_order_page_url_as(String url) {
		String Expectedurl= confirm.geturl();

		if(Expectedurl.equals(url)) {
			Assert.assertTrue(true);
			log.info("ConfirmOrder url  Matched");
		}
		else {
			Assert.assertTrue(false);
			log.warn("ConfirmOrder Page url not Matched");
		}
	}

	@When("user verify ConfirmOrderPage Logo")
	public void user_verify_confirm_order_page_logo() {
		boolean logoFound= confirm.VerifyconfirmOrderPageLogo();

		if(logoFound==true) {
			Assert.assertTrue(true);
			log.info("ConfirmOrder page logo Matched");
		}
		else {
			Assert.assertTrue(false);
			log.warn("ConfirmOrder Page logo not Matched");
		}
	}

	@When("user  verify ConfirmOrderPage Header")
	public void user_verify_confirm_order_page_header() {
		boolean header= confirm.VerifyconfirmOrderPageHeader();

		if(header==true) {
			Assert.assertTrue(true);
			log.info("ConfirmOrder page header Matched");
		}
		else {
			Assert.assertTrue(false);
			log.warn("ConfirmOrder Page header not Matched");
		}
	}

	@Then("user verify ConfirmOrderPage  Footer links")
	public void user_verify_confirm_order_page_footer_links() {
		List<String> footerLinks= confirm.VerifyFooterLinks();

		for(String link :footerLinks) {
			System.out.println(link);
		}
		log.info("validated footer links");
	}

	@When("user verify ConfirmOrderPage message")
	public void user_verify_confirm_order_page_message() {
		boolean msgFound= confirm.VerifyconfirmOrderMessage();

		if(msgFound==true) {
			Assert.assertTrue(true);
			log.info("ConfirmOrder page message Matched");
		}
		else {
			Assert.assertTrue(false);
			log.warn("ConfirmOrder Page message not Matched");
		}
	}

	@Then("user verify ConfirmOrderPage Delievery message")
	public void user_verify_confirm_order_page_delievery_message() {
		boolean msgFound= confirm.VerifyconfirmDeleiveryMessage();

		if(msgFound==true) {
			Assert.assertTrue(true);
			log.info("ConfirmOrder page delievery message Matched");
		}
		else {
			Assert.assertTrue(false);
			log.warn("ConfirmOrder Page deleivery message not Matched");
		}
	}

}
