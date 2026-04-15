package dushyant.testmu;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import java.net.URI;
import java.util.HashMap;

public class BaseTest {

    protected WebDriver driver;

    // Credentials from Eclipse Environment Variables
    String username = System.getenv("LT_USERNAME");
    String accessKey = System.getenv("LT_ACCESS_KEY");

    String gridURL = "https://" + username + ":" + accessKey
                   + "@hub.lambdatest.com/wd/hub";

    @BeforeMethod
    @Parameters({"browser", "version", "os"})
    public void setUp(String browser, String version, String os) throws Exception {

        if (username == null || username.isEmpty() || accessKey == null || accessKey.isEmpty()) {
            throw new RuntimeException("LT_USERNAME or LT_ACCESS_KEY environment variable is missing!");
        }

        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("browserName", browser);
        caps.setCapability("browserVersion", version);

        HashMap<String, Object> ltOptions = new HashMap<>();
        ltOptions.put("username", username);
        ltOptions.put("accessKey", accessKey);
        ltOptions.put("os", os);
        ltOptions.put("project", "TestMu Certification");
        ltOptions.put("build", "TestMu-Build-1");
        ltOptions.put("network", true);
        ltOptions.put("video", true);
        ltOptions.put("visual", true);
        ltOptions.put("console", true);        
        ltOptions.put("w3c", true);
        //ltOptions.put("resolution", "1280x960");

        caps.setCapability("LT:Options", ltOptions);

        System.out.println("Connecting to TestMu AI → " + os + " + " + browser);

        driver = new RemoteWebDriver(new URI(gridURL).toURL(), caps);
        System.out.println("Session started successfully on " + os + " + " + browser);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}