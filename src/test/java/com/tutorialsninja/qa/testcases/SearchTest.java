package com.tutorialsninja.qa.testcases;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.tutorialsninja.qa.base.BaseClass;
import com.tutorialsninja.qa.pages.SearchPage;

public class SearchTest extends BaseClass {

    SearchPage sp;

    public SearchTest() {
        super();
    }

    @BeforeMethod
    public void setupPages() {
        sp = new SearchPage(driver);
    }

    @Test(priority = 1)
    public void serchElement() {

        sp.enterSearchProduct("HP");
        sp.clickSearchButton();

        String actualProductName = sp.getHPLaptopName();
        System.out.println("Actual Product Name: " + actualProductName);

        // Forcefully fail this test
        Assert.fail("Intentionally failing this test for practice");

//        Assert.assertEquals(actualProductName, "HPLP8888873065"); //HP LP3065
    }

    @Test(priority = 2, dependsOnMethods= {"serchElement"})
    public void serchInvalidElement() {

        sp.enterSearchProduct("oreo");
        sp.clickSearchButton();

        String actualMessage = sp.getNoResultMessage();

        Assert.assertEquals(
            actualMessage,
            "There is no product that matches the search criteria."
        );
    }
}
//--------------------------------------


//package com.tutorialsninja.qa.testcases;
//
//import org.testng.Assert;
//import org.testng.annotations.BeforeMethod;
//import org.testng.annotations.Test;
//
//import com.tutorialsninja.qa.base.BaseClass;
//import com.tutorialsninja.qa.pages.SearchPage;
//
//public class SearchTest extends BaseClass {
//
//    SearchPage sp;
//
//    public SearchTest() {
//        super();
//    }
//
//    @BeforeMethod
//    public void setupPages() {
//        sp = new SearchPage(driver);
//    }
//
//    // Test Case 1: Intentionally Failed
//    @Test(priority = 1)
//    public void searchElement() {
//
//        sp.enterSearchProduct("HP");
//        sp.clickSearchButton();
//
//        String actualProductName = sp.getHPLaptopName();
//
//        System.out.println("Actual Product Name: " + actualProductName);
//
//        // Intentionally fail the test
//        Assert.fail("This test is intentionally failed");
//    }
//
//    // Test Case 2: Automatically Skipped
//    @Test(priority = 2, dependsOnMethods = {"searchElement"})
//    public void searchInvalidElement() {
//
//        sp.enterSearchProduct("oreo");
//        sp.clickSearchButton();
//
//        String actualMessage = sp.getNoResultMessage();
//
//        Assert.assertEquals(
//            actualMessage,
//            "There is no product that matches the search criteria."
//        );
//    }
