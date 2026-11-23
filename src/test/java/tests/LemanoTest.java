package tests;


import org.junit.jupiter.api.Test;
import com.codeborne.selenide.Configuration;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;

public class LemanoTest {
       @Test
       void checkSiteAvailability() {
           Configuration.browser = "chrome";
           Configuration.holdBrowserOpen = true;
           Configuration.headless = false;
           Configuration.timeout = 15000;


           open("https://fix-price.com/");

           System.out.println("URL: " +
                   webdriver().driver()
                           .getWebDriver().getCurrentUrl());

           System.out.println("Title: " + title());

           String pageText = $("body").getText();

           System.out.println("Page text: " +
                   pageText.substring(
                           0,
                           Math.min(500, pageText.length())
                   ));

           screenshot("lemana-home");
       }
}
