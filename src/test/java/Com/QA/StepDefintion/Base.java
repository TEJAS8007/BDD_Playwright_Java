package Com.QA.StepDefintion;

import java.util.Properties;

import org.apache.logging.log4j.Logger;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import Com.QA.Pages.AddressPage;
import Com.QA.Pages.ConfirmedOrderPage;
import Com.QA.Pages.LoginPage;
import Com.QA.Pages.PaymentPage;
import Com.QA.Pages.ProductPage;

public class Base {

	protected Playwright playwright;
	protected BrowserContext context;
	protected Browser browser;
	protected Page page;
	protected static LoginPage login;
	protected static ProductPage product;
	protected static AddressPage address;
	protected static Properties pro;
	protected static Properties prop;
	protected static PaymentPage payment;
	protected static ConfirmedOrderPage confirm;
	protected static Logger log;

}
