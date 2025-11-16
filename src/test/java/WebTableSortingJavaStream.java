import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.util.List;
import java.util.stream.Collectors;

public class WebTableSortingJavaStream {

    static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");

        Thread.sleep(3000);

        //click on the column
        driver.findElement(By.xpath("//tr/th[1]")).click();

        Thread.sleep(3000);

        //capture all the web elements to list

        List<WebElement> productList = driver.findElements(By.xpath("//tbody/tr/td[1]"));


        //capture text of all web element into new list

        List<String> newProductList = productList.stream().map(s -> s.getText()).collect(Collectors.toList());

        //sort in the list of step 3->sorted list

        List<String> sortNewProductList = newProductList.stream().sorted().collect(Collectors.toList());

        //compare original list vs sorted list

        Assert.assertTrue(newProductList.equals(sortNewProductList));
        List<String> price;
        //scan the name column with getText() ->Beans -> ask to print the price of the Beans
        do {
            List<WebElement> rows = driver.findElements(By.xpath("//tbody/tr/td[1]"));
            price = rows.stream().filter(s -> s.getText().contains("Rice")).map(s -> getPriceVeg(s)).collect(Collectors.toList());
            price.forEach(a -> System.out.println(a));
            if (price.size() < 1) {
                driver.findElement(By.cssSelector("[aria-label='Next']")).click();
            }

        } while (price.size() < 1);


        driver.quit();


    }

    private static String getPriceVeg(WebElement s) {
        String priceValue = s.findElement(By.xpath("following-sibling::td[1]")).getText();
        return priceValue;
    }
}
