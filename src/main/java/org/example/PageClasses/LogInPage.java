package org.example.PageClasses;

import org.example.TestBase.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LogInPage  extends BasePage {


    public LogInPage(WebDriver driver) {
        super(driver);
    }
    @FindBy(xpath ="//img[@alt=\"Website for automation practice\"]")
    private WebElement e;
    @FindBy(xpath = "//input[@placeholder=\"Name\"]")
    WebElement name;
    @FindBy(xpath = "//input[@placeholder=\"Name\"]//following-sibling::input[@name='email']")
    WebElement email;
    @FindBy(xpath = "//button[text()='Signup']")
    WebElement signupbutton;

    public boolean isautomatipnpagedisplayed(){
        boolean flag=e.isDisplayed();
        return flag;
    }
    public void signup(String namee,String emailid){
        name.sendKeys(namee);
        email.sendKeys(emailid);
        signupbutton.click();

    }




}
