package pages;

import com.microsoft.playwright.Page;

public class LoginPage {
    private final Page page;

    public LoginPage(Page page){
        this.page = page;
    }
    public void openLoginPage(){
        page.navigate("https://opensource-demo.orangehrmlive.com/");
    }
    public void login( String username, String password){
        page.locator("input[name='username']").fill(username);
        page.locator("input[name='password']").fill(password);
        page.locator("button[type='submit']").click();
        page.waitForURL(url -> url.contains("dashboard"));
    }

}
