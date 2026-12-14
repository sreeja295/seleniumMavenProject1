import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ExampleDomainTest {

    @Test
    public void openWebsite() {

        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://example.com");

            String title = driver.getTitle();

            System.out.println("Website Title: " + title);

            assertEquals("Example Domain", title);

        } finally {
            driver.quit();
        }
    }
}