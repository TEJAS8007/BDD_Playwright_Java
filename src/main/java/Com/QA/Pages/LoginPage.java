package Com.QA.Pages;

import java.util.List;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import Com.QA.Endpoints.Routes;

public class LoginPage extends Routes{

	Page page;
	
	
	public LoginPage(Page page) {
		this.page=page;
	}
	
	public String VerifyLoginPageTitle() {
		String title= page.title();
		return title;
	}
	
	public String VerifyLoginPageUrl() {
		String url= page.url();
		return url;
	}
	
	public boolean VerifyUserNamePassword() {
		Locator userpass= page.locator(AcceptedUsernamePassword);
		
		boolean found;
		if(userpass.isVisible()) {
			found=true;
			if(found==true) {
				List<String> userpasslist= userpass.allInnerTexts();
				userpasslist.forEach(ele -> System.out.println(ele));
					
			}
		}
		else {
			found=false;
		}
		return found;
	}
	
	public void performLogin(String un, String ps) {
		page.locator(usernameBox).fill(un);
		page.locator(passwordBox).fill(ps);
	}
	
	public void clickOnLoginButton() {
		page.click(loginButton);
	}
}
