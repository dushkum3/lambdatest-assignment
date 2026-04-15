package dushyant.testmu;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class Scenario3Test extends BaseTest {

    @Test
    public void inputFormTest() throws InterruptedException {

        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        driver.get("https://www.testmuai.com/selenium-playground/");
        Thread.sleep(5000);
        
        driver.findElement(By.linkText("Input Form Submit")).click();
        Thread.sleep(5000);
        // First Submit (empty form) - pure JavaScript
        		driver.findElement(By.xpath("//button[contains(text(),'Submit')]")).click();
       
        System.out.println("✅ First Submit (empty) clicked");

        // Validation
        String validationMsg = driver.findElement(By.id("name")).getAttribute("validationMessage");
        System.out.println("🔍 Validation = [" + validationMsg + "]");
		String lowercase =  validationMsg.toLowerCase();
        System.out.println("🔍 Validation = [" + lowercase + "]");
        Assert.assertTrue(lowercase.contains("fill out this field"));

        // Fill form using JavaScript
        js.executeScript("document.getElementById('name').value = 'Dushyant Kumar';");
        js.executeScript("document.getElementById('inputEmail4').value = 'dushyant@test.com';");
        js.executeScript("document.getElementsByName('password')[0].value = 'Test@12345';");
        js.executeScript("document.getElementById('company').value = 'TestMu AI';");
        js.executeScript("document.getElementById('websitename').value = 'https://testmuai.com';");

        new Select(driver.findElement(By.name("country"))).selectByVisibleText("United States");

        js.executeScript("document.getElementById('inputCity').value = 'New York';");
        js.executeScript("document.querySelector(\"input[placeholder='Address 1']\").value = '123 Main Street';");
        js.executeScript("document.querySelector(\"input[placeholder='Address 2']\").value = 'Apt 4B';");
        js.executeScript("document.getElementById('inputState').value = 'New York';");
        js.executeScript("document.getElementById('inputZip').value = '10001';");

        System.out.println("✅ Form filled using JavaScript");

        // Final Submit 
        Thread.sleep(5000);
        		driver.findElement(By.xpath("//button[contains(text(),'Submit')]")).click();
        System.out.println("✅ Form submitted using form.submit()");

        // Success message
        WebElement successMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//p[contains(text(),'Thanks for contacting us')]")));

        String successText = successMsg.getText().trim();
        System.out.println("🔍 Success message = [" + successText + "]");

        Assert.assertTrue(successText.contains("Thanks for contacting us"));
    }
}