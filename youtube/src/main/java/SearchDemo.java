import com.microsoft.playwright.*;

public class SearchDemo {
    public static void main(String[] args) {
        try (Playwright playwright = Playwright.create()) {

            Browser browser = playwright.chromium()
                    .launch(new BrowserType.LaunchOptions().setHeadless(false));

            BrowserContext context = browser.newContext();
            Page page = context.newPage();

            page.navigate("https://www.youtube.com/");

            // Wait for search bar and search a keyword
            page.locator("[placeholder='Search']").waitFor();
            page.locator("[placeholder='Search']").fill("Cocomelon");
           // page.locator("button#search-icon-legacy").click();



            // Option 1: Press ENTER
             page.keyboard().press("Enter");


            // Wait for search results to load
            System.out.println("Waiting for search results...");
            page.waitForSelector("ytd-video-renderer");

            //  Select and click the FIRST video
            System.out.println("Clicking the first video...");
            page.locator("ytd-video-renderer a#thumbnail").first().click();

            // Optional: Wait few seconds to watch the video play
            page.waitForTimeout(10000);

            // Play/Pause toggle

/*
// Play
            Object ytPage;
            ytPage.playVideo();
            Thread.sleep(3000); // wait 3 seconds

// Check playing
            assertTrue(ytPage.isVideoPlaying(), "Video should be playing");

// Pause
            ytPage.pauseVideo();
            Thread.sleep(2000);

// Check paused
            assertFalse(ytPage.isVideoPlaying(), "Video should be paused");
*/

            browser.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
