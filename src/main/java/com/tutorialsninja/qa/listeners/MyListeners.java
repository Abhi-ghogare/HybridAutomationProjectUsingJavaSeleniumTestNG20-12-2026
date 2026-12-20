
package com.tutorialsninja.qa.listeners;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import com.tutorialsninja.qa.utils.ExtentReporter;
import com.tutorialsninja.qa.utils.Utilities;

public class MyListeners implements ITestListener {

    ExtentReports extentReport;
    ExtentTest extentTest;

    @Override
    public void onStart(ITestContext context) {

        extentReport = ExtentReporter.generateExtentReport();
    }

    @Override
    public void onTestStart(ITestResult result) {

        extentTest = extentReport.createTest(result.getName());

        extentTest.log(Status.INFO,
                result.getName() + " started executing");
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        extentTest.log(Status.PASS,
                result.getName() + " got successfully executed");
    }

    // Retrieve WebDriver from test class or its parent class
    private WebDriver getDriver(ITestResult result) {

        Object testInstance = result.getInstance();

        Class<?> clazz = testInstance.getClass();

        while (clazz != null) {

            try {

                Field field = clazz.getDeclaredField("driver");

                field.setAccessible(true);

                return (WebDriver) field.get(testInstance);

            } catch (NoSuchFieldException e) {

                clazz = clazz.getSuperclass();

            } catch (IllegalAccessException e) {

                e.printStackTrace();
                return null;
            }
        }

        return null;
    }

    @Override
    public void onTestFailure(ITestResult result) {

        WebDriver driver = getDriver(result);

        if (driver != null) {

            try {

                String destinationScreenshotPath =
                        Utilities.captureScreenshot(driver, result.getName());

                extentTest.addScreenCaptureFromPath(
                        destinationScreenshotPath);

            } catch (Exception e) {

                e.printStackTrace();
            }

        } else {

            extentTest.log(Status.WARNING,
                    "WebDriver is null. Screenshot could not be captured.");
        }

        extentTest.log(Status.INFO, result.getThrowable());

        extentTest.log(Status.FAIL,
                result.getName() + " got failed");
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        extentTest.log(Status.INFO, result.getThrowable());

        extentTest.log(Status.SKIP,
                result.getName() + " got skipped");
    }

    @Override
    public void onFinish(ITestContext context) {

        extentReport.flush();

        String pathOfExtentReport =
                System.getProperty("user.dir")
                + "\\test-output\\ExtentReports\\extentReport.html";

        File extentReportFile = new File(pathOfExtentReport);

        try {

            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().browse(extentReportFile.toURI());
            }

        } catch (IOException e) {

            e.printStackTrace();
        }
    }
}
