import com.microsoft.playwright.*;
import com.microsoft.playwright.options.WaitForSelectorState;

public class FirstDemo {
    public static void main(String[] args) {
        try (Playwright playwright = Playwright.create()) {
            // Launch the browser
            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));

            // Create a new browser context (this fixes the issue)
            BrowserContext context = browser.newContext();

            // Open a new page in this context
            Page page = context.newPage();
            // Navigate to a webpage
         page.navigate("https://www.boisodai.com/product/sels-skelin-bluprintt/IPGq/");
        //    page.locator("(//button[contains(text(),'কার্টে যুক্ত হয়েছে')])").click();
            //   page.locator("((//a[contains(text(),'রেজিস্টার')])[1]").click();
         page.locator("((//button[@class='bponi-va bponi-la bponi-tn bponi-ka rounded bponi-jf bponi-ia flex bponi-ha bponi-z'])[1]").click();

          //  page.locator("(//input[@id='phone-number'])[2]").fill("01727003612");

//            page.locator("((//button[@class='bponi-wwa bponi-t bponi-pc bponi-fg bponi-mi bponi-dz bponi-hw bponi-ua bponi-pi bponi-lk bponi-kk'][normalize-space()='Continue'])[2]").click();


            //page.navigate("https://www.facebook.com/");


            //page.locator("(//body)[1]").click();

            //page.locator(".active-link bponi-jo bponi-af").waitFor();
          //  page.locator("((//a[contains(text(),'রেজিস্টার')])[1]").click();

          //  page.locator("//a[contains()text(, 'রেজিস্টার')]").click();

            page.waitForTimeout(2000);
          //page.locator("[placeholder='Email or phone']").click();
          page.locator("[placeholder='Email or phone']").fill("01727003612");

            //page.locator("[name='inputName']").fill("12345");
            // Wait for the phone number input field to be visible
           // page.locator("[name='phone-number']").waitFor();

            // Fill the phone number input field
            //page.locator("[name='phone-number']").fill("12345");
          //  page.locator("(//input[@id='phone-number'])[2]").fill("01727003612");
          //  page.locator("(//input[@id='phone-number'])[2]").fill("12345");
            //page.locator("//input[@id='phone-number']").fill("12345");

            // Wait a few seconds before closing (optional)


         //   page.waitForSelector("[placeholder='Email_or_phone']", new Page.WaitForSelectorOptions().setState(WaitForSelectorState.VISIBLE));
         //   Locator phoneInput = page.locator("[placeholder='Email_or_phone']");
         //   phoneInput.click();
         //   phoneInput.fill("01727003612");

            page.locator("//button[normalize-space()='Continue']").click();

            // Close the browser
            browser.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
