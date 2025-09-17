package org.example.PageClasses;

import org.example.TestBase.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;
import java.util.TreeSet;

public class Sidebarpage extends BasePage {

    public Sidebarpage(WebDriver driver) {
        super(driver);
    }

    // Capture all categories in sidebar
    @FindBy(xpath = "//h4[@class='panel-title']//a")
    private List<WebElement> categories;
    //
     @FindBy(xpath = "//a[contains(@href,\"/brand_products/Polo\")]//span")
       private WebElement Brandname;

    @FindBy(xpath = "//a[contains(@href,\"/brand_products\")]")
    private List<WebElement> Bnames;  //
    @FindBy(xpath="//div[@class=\"single-products\"]")
    private List<WebElement> countproducts;
    @FindBy (xpath = "//img[@alt=\"ecommerce website products\"]//following-sibling::h2")
    private  List<WebElement> prices;

    // ✅ Prints all categories
    public void printCategories() {
        for (WebElement category : categories) {
            System.out.println("Found category: " + category.getText().trim());
        }
    }


    // ✅ Verify expected categories are visible
    public void assertCategoriesVisible(List<String> expectedCategories) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOfAllElements(categories));

        for (String expected : expectedCategories) {
            boolean found = categories.stream()
                    .anyMatch(el -> el.getText().trim().equalsIgnoreCase(expected));
            Assert.assertTrue(found, expected + " should be visible but was not found!");
        }
    }

    public int countbrands(String brandsNametobechecked){
        String Expectedcount1="";
        for (WebElement e :Bnames){
            if(e.getText().contains(brandsNametobechecked)){
                WebElement spanElement = e.findElement(By.xpath(".//span"));
                System.out.println("spaneleemnt"+spanElement);
                Expectedcount1 = spanElement.getText().replaceAll("[()]", "");
                System.out.println("expcountis"+Expectedcount1);
                System.out.println("list size isn "+countproducts.size());
                spanElement.click();
                break;
            }
        }
        return Integer.parseInt(Expectedcount1.trim());
    }
    public int getproductcount(){
        return countproducts.size();
    }
    public int getHighestCount(){
        TreeSet<Integer>t=new TreeSet<>();
        for(WebElement w:prices){
            String maxprice=w.getText().trim().replaceAll("[^0-9]","");
           t.add(Integer.valueOf(maxprice));
            //t.add(Integer.parseInt(maxprice));
        }
        System.out.println("max is"+t.last());
        return t.last();
    }



}
