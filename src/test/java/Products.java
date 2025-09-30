import org.example.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

public class Products {

    WebDriver driver= new ChromeDriver();
    Utility utility= new Utility();
    @Test
    public void countProducts() {
        driver.get("http://books.toscrape.com/");
        List<WebElement> items= driver.findElements(By.xpath("//div[@class='image_container']/following-sibling::h3/a"));
        for(WebElement item: items){
            if (item.getText().equalsIgnoreCase("The Requiem Red")){
                System.out.printf(item.getAttribute("href"));
            }
            WebElement detail= driver.findElement(By.cssSelector("div[class='page-header action']"));
            utility.waitforElementVisibility(driver, detail, 10);


        }


    }




}
