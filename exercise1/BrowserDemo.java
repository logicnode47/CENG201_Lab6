/**
 * Name Surname: Furkan Bozkurt
 * Date: 23.11.2026
 */
package exercise1;

public class BrowserDemo {
    public static void main(String[] args) {
        BrowserHistory browser = new BrowserHistory();
        //Visit webpages
        browser.visit("google.com");
        browser.visit("youtube.com");
        browser.goBack();
        browser.visit("Facebook.com");
        browser.goBack();
        browser.goForward();
        browser.visit("stackoverflow.com");
        //Display the current page
        browser.displayCurrentPage();
        //Display browser history
        browser.displayHistory();
    }
}
