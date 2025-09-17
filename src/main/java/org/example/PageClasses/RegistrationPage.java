package org.example.PageClasses;

import org.example.TestBase.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class RegistrationPage  extends BasePage {
    public RegistrationPage(WebDriver driver) {
        super(driver);
    }


    @FindBy(xpath = "//input[@type='radio' and @value='Mr']")
    private WebElement titleMr;//button[@data-qa="create-account"]

    @FindBy(xpath = "//input[@type='radio' and @value='Mrs']")
    private WebElement titleMrs;

    @FindBy(name = "name")
    private WebElement namee;

    @FindBy(name = "password")
    private WebElement passwordd;

    @FindBy(xpath = "//div[@class=\"selector\"]//select[@id=\"days\"]")
    WebElement day;
    @FindBy(xpath = "//div[@class=\"selector\"]//select[@id=\"months\"]")
    WebElement month;
    @FindBy(xpath = "//div[@class=\"selector\"]//select[@id=\"years\"]")
    WebElement year;

    @FindBy(name = "first_name")
    private WebElement firstName;

    @FindBy(id = "last_name")
    private WebElement lastName;

    @FindBy(id = "company")
    private WebElement companyy;

    @FindBy(name = "address1")
    private WebElement address1;

    @FindBy(id = "state")
    private WebElement statee;

    @FindBy(id = "city")
    private WebElement cityy;

    @FindBy(id = "zipcode")
    private WebElement zipcodee;
    @FindBy (xpath = "//b[text()='Account Created!']")
    WebElement success;

    @FindBy(id = "mobile_number")
    private WebElement mobileNumber;

   @FindBy(xpath = "//button[@data-qa=\"create-account\"]")
    private WebElement createaccount;
   @FindBy(xpath = "//a[text()='Continue']")
   private WebElement continuebutton;

    public void selectdate(WebElement e,String text){
        Select s=new Select(e);
        s.selectByValue(text);
    }
    public void signupdetail(String Mr,String name,String password,String fname,String lname,String company,String address,String state,String city,String zipcode,String mnumber)
    {
        namee.sendKeys(fname);
        passwordd.sendKeys(password);
        firstName.sendKeys(fname);
        lastName.sendKeys(lname);
        companyy.sendKeys(company);
        address1.sendKeys(address);
        statee.sendKeys(state);
        cityy.sendKeys(city);
        zipcodee.sendKeys(zipcode);
        mobileNumber.sendKeys(mnumber);
if(Mr.contains("Mr")){
    titleMr.click();
}
else{
    titleMrs.click();
}

        selectdate(day,"10");
        selectdate(month,"5");
        selectdate(year,"2010");

        createaccount.click();

    }
    public boolean validatesuccess() throws InterruptedException {
        boolean status=success.isDisplayed();
        Thread.sleep(2000);
        continuebutton.click();
        return status;

    }
}
