package org.example.TestCases;

import com.beust.ah.A;
import org.example.PageClasses.BaseClass;
import org.example.PageClasses.LogInPage;
import org.example.PageClasses.RegistrationPage;
import org.example.PageClasses.Sidebarpage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.*;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import static org.example.PageClasses.BaseClass.driver;

public class TestClass {
    BaseClass base = new BaseClass();
      String email=base.randomString()+"@gmail.com";
      String name11=base.randomString();
    @BeforeClass
    public void setUp() throws IOException {
        base.setup("chrome");
    }

    @Test(priority = 1)
    public void testAutomationPageDisplayed() {
        LogInPage lp = new LogInPage(driver);
        boolean isDisplayed = lp.isautomatipnpagedisplayed(); // corrected name
        Assert.assertTrue(isDisplayed, "Automation page should be displayed!");
    }

    @Test(priority = 2)
    public void signup(){
        LogInPage lp = new LogInPage(driver);
        lp.signup("conand",email);
    }
    @Test(priority = 3)
    public void FillSignUp() throws InterruptedException {
        RegistrationPage rp=new RegistrationPage(driver);
        rp.signupdetail("Mr", name11, base.randomString(), name11,base.randomString(),
                "Sumasoft","Hinjewadi","maharashtra",
                "Pune", "411057", base.randomNumber());
        boolean flag=rp.validatesuccess();
        Assert.assertTrue(flag);


    }

    @Test(priority = 4,dependsOnMethods = "FillSignUp")
    public void validateBrandsCategories() {
        LogInPage lp = new LogInPage(driver);
        Sidebarpage sp = new Sidebarpage(driver);
        sp.printCategories();  // for debugging
        sp.assertCategoriesVisible(Arrays.asList("MEN", "WOMEN", "KIDS"));
    }
@Test(priority = 5,dependsOnMethods = "validateBrandsCategories")
public void validatecountofbrands(){
    LogInPage lp = new LogInPage(driver);
    Sidebarpage sp = new Sidebarpage(driver);
   int expected= sp.countbrands("BABYHUG");
   int Actual=sp.getproductcount();
    System.out.println("actual is "+Actual+"expeted is "+expected);
   Assert.assertEquals(expected,Actual ,"Not Matching");

}
    @Test(priority = 6,dependsOnMethods = "validatecountofbrands")
    public void findmaxprice(){
        LogInPage lp = new LogInPage(driver);
        Sidebarpage sp = new Sidebarpage(driver);
        int actualpricemax=sp.getHighestCount();
        int Expectepricemax=499;
        Assert.assertEquals(Expectepricemax,actualpricemax ,"Not Matching");

    }



   // @AfterClass
    public void tearDown() {
        base.tearDown();
    }


}
