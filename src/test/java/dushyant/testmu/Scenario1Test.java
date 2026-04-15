package dushyant.testmu;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Scenario1Test extends BaseTest {

    @Test
    public void simpleFormTest() throws InterruptedException {

        // Step 1: Open TestMu AI Selenium Playground
        driver.get("https://www.testmuai.com/selenium-playground/");
        Thread.sleep(5000); 
        
        // Step 2: Click “Simple Form Demo” (using link text locator)
        WebElement simpleFormLink = driver.findElement(By.linkText("Simple Form Demo"));
        simpleFormLink.click();
        Thread.sleep(5000); 
        
        // Step 3: Validate URL contains “simple-form-demo”
        Assert.assertTrue(driver.getCurrentUrl().contains("simple-form-demo"),
                "URL does not contain 'simple-form-demo'");

        // Step 4: Create string variable (as per PDF)
        String messageToSend = "Welcome to TestMu AI";

        // Step 5: Enter message (Locator 1: ID)
        WebElement messageInput = driver.findElement(By.id("user-message"));
        messageInput.clear();
        messageInput.sendKeys(messageToSend);

        // Step 6: Click Get Checked Value (Locator 2: CSS Selector)
        WebElement getCheckedBtn = driver.findElement(By.cssSelector("#showInput"));
        getCheckedBtn.click();
        Thread.sleep(5000); 
        
        // Step 7: Validate output (Locator 3: XPath)
        WebElement outputMessage = driver.findElement(By.xpath("//p[@id='message']"));
        String displayedText = outputMessage.getText();
        System.out.println("🔍 Message is displayed = [" + displayedText + "]");
        Assert.assertEquals(displayedText, messageToSend,
                "Displayed message does not match input!");
    }
}