package dushyant.testmu;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Scenario2Test extends BaseTest {

    @Test
    public void sliderTest() throws InterruptedException {

        // Step 1: Open TestMu AI Selenium Playground
        driver.get("https://www.testmuai.com/selenium-playground/");
        Thread.sleep(5000); 
        
        // Step 2: Click “Drag & Drop Sliders”
        driver.findElement(By.linkText("Drag & Drop Sliders")).click();

        Thread.sleep(5000);

        // Locator: Select the slider “Default value 15”
        WebElement slider = driver.findElement(
            By.cssSelector("input[type='range'][value='15']"));

        // Output element
        WebElement output = driver.findElement(By.id("rangeSuccess"));

        int targetValue = 95;

        // Initial rough drag
        Actions actions = new Actions(driver);
        actions.dragAndDropBy(slider, 200, 0).perform();

        Thread.sleep(2000);

        // Fine-tuning loop using arrow keys
        while (true) {
            String currentText = output.getText().trim();
            int currentValue = Integer.parseInt(currentText);

            System.out.println("Current slider value: " + currentValue);

            if (currentValue == targetValue) {
                break;
            }

            if (currentValue < targetValue) {
                slider.sendKeys(Keys.ARROW_RIGHT);
            } else {
                slider.sendKeys(Keys.ARROW_LEFT);
            }

            Thread.sleep(300); 
        }

        // Final assertion
        String finalValue = output.getText().trim();
        System.out.println("🔍 Final displayed value = [" + finalValue + "]");

        Assert.assertEquals(finalValue, "95",
                "Slider value did not reach 95! Actual value was: " + finalValue);
    }
}