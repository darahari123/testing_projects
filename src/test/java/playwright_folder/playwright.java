package playwright_folder;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;

public class playwright {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 try (Playwright playwright = Playwright.create()) {
		      Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
		        .setHeadless(false));
		      BrowserContext context = browser.newContext();
		      Page page = context.newPage();
		      page.navigate("https://www.autorabit.com/");
		      page.waitForTimeout(1000);
		      page.getByRole(AriaRole.NAVIGATION).getByRole(AriaRole.LINK, new Locator.GetByRoleOptions().setName("Insights")).click();
		      page.getByLabel("Menu", new Page.GetByLabelOptions().setExact(true)).getByRole(AriaRole.LINK, new Locator.GetByRoleOptions().setName("Videos")).click();
		      page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Events and Webinars")).click();
		      page.locator(".jet-listing-grid__item.jet-listing-dynamic-post-21693 > .elementor > .elementor-element.elementor-element-433fbb4 > .e-con-inner > .elementor-element.elementor-element-5d3e6db > .elementor-widget-container > .elementor-button-wrapper > .elementor-button").click();
		      page.getByRole(AriaRole.NAVIGATION).getByRole(AriaRole.LINK, new Locator.GetByRoleOptions().setName("Insights")).click();
		    }
	}

}
