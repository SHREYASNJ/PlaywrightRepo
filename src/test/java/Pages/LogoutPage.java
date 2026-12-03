package Pages;

import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LogoutPage
{
    Page page;
    FrameLocator rightFrame;
    FrameLocator leftFrame;

    private static final String logoutButton="#logout-btn";
    private static final String logoutText=".logouttxt";
    private static final String rightframe = "iframe[name='right']";
    private static final String leftframe = "#Left-frame";
    private static final String chLinkText="Click here";

    public LogoutPage(Page page)
    {
     this.page= page;
     this.rightFrame= page.frameLocator(rightframe);
     this.leftFrame= page.frameLocator(leftframe);
    }
    public void Logout_Buyer_Vendor()
    {
       Locator lo_Button= leftFrame.locator(logoutButton);
        assertThat(lo_Button).isVisible();
        assertThat(lo_Button).isEnabled();
        lo_Button.click();

        Locator lo_Text= page.locator(logoutText);
        assertThat(lo_Text).isVisible();

        Locator clickHereLink = page.getByRole(
                AriaRole.LINK,
                new Page.GetByRoleOptions()
                        .setName(chLinkText)
                        .setExact(true));
        assertThat(clickHereLink).isVisible();
        assertThat(clickHereLink).isEnabled();
        clickHereLink.click();
    }
}
