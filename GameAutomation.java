package game;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Keys;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;

import org.openqa.selenium.WebElement;




public class GameAutomation {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://elgoog.im/t-rex/");

        Thread.sleep(5000);

        WebElement body = driver.findElement(By.tagName("body"));

        // Start the game
        body.sendKeys(Keys.SPACE);

        JavascriptExecutor js = (JavascriptExecutor) driver;

        while (true) {

            // Check if an obstacle exists
            Long obstacleDistance = ((Number) js.executeScript(
                    "if(Runner.instance_.horizon.obstacles.length>0)"
                  + "{return Runner.instance_.horizon.obstacles[0].xPos;}"
                  + "else{return 1000;}")).longValue();

            // Jump when obstacle is near
            if (obstacleDistance < 120) {
                body.sendKeys(Keys.SPACE);
            }

            // Read score
            String score = (String) js.executeScript(
                    "return Runner.instance_.distanceMeter.digits.join('');");

            System.out.println("Score : " + score);

            // Check Game Over
            Boolean crashed = (Boolean) js.executeScript(
                    "return Runner.instance_.crashed;");

            if (crashed) {

                System.out.println("GAME OVER");
         
                    Thread.sleep(2000);

                    driver.quit();   // Close the browser

                    break;           // Exit the while loop
                }

              
        }}}

    

       