import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.util.List;
import java.util.stream.Collectors;

public class Filter {

    static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");

        driver.findElement(By.id("search-field")).sendKeys("Rice");
        List<WebElement> elements = driver.findElements(By.xpath("//tr/td[1]"));
        List<WebElement> filterList = elements.stream().filter(veggie -> veggie.getText().contains("Rice")).
                collect(Collectors.toList());

        Assert.assertEquals(elements.size(), filterList.size());

        driver.quit();
    }
}
