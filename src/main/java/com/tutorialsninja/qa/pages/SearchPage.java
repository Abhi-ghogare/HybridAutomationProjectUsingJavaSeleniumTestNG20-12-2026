
package com.tutorialsninja.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchPage {

	public WebDriver driver;

    public SearchPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//input[@name='search']")
    WebElement searchBox;

    @FindBy(xpath = "//button[@class='btn btn-default btn-lg']")
    WebElement searchButton;

    @FindBy(xpath = "//a[normalize-space()='HP LP3065']")
    WebElement hpLaptop;

    @FindBy(xpath = "//input[@id='button-search']/following-sibling::p")
    WebElement noResultMsg;


    public void enterSearchProduct(String productName) {
        searchBox.sendKeys(productName);
    }

    public void clickSearchButton() {
        searchButton.click();
    }

    public String getHPLaptopName() {
        return hpLaptop.getText();
    }

    public String getNoResultMessage() {
        return noResultMsg.getText();
    }
}
