
package com.tutorialsninja.qa.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.DataProvider;

public class Utilities {

    public static String generateEmailWithTimeStamp() {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS");

        String timestamp = LocalDateTime.now().format(formatter);

        return "abhi" + timestamp + "@gmail.com";
    }
    
    private static final String TEST_DATA_PATH = System.getProperty("user.dir")
            + File.separator + "src"
            + File.separator + "main"
            + File.separator + "java"
            + File.separator + "com"
            + File.separator + "tutorialsninja"
            + File.separator + "qa"
            + File.separator + "testData"
            + File.separator + "TutorialsNinjaTestData.xlsx";

    @DataProvider(name = "loginData")
    public Object[][] getLoginTestData() {
        return getTestDataFromExcel("Sheet1");
    }

    public Object[][] getTestDataFromExcel(String sheetName) {
        Object[][] data = null;

        try (FileInputStream fis = new FileInputStream(new File(TEST_DATA_PATH));
             XSSFWorkbook workbook = new XSSFWorkbook(fis)) {

            XSSFSheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                throw new IllegalArgumentException("Sheet '" + sheetName + "' not found in " + TEST_DATA_PATH);
            }

            int lastRowNum = sheet.getLastRowNum(); // 0-based index (row 1 = index 0, row 4 = index 3)
            int colCount = sheet.getRow(0).getLastCellNum();

            // Exclude header row (index 0)
            int rowCount = lastRowNum;
            data = new Object[rowCount][colCount];

            DataFormatter formatter = new DataFormatter();

            for (int i = 0; i < rowCount; i++) {
                XSSFRow row = sheet.getRow(i + 1); // start from row index 1 (Excel row 2)
                for (int j = 0; j < colCount; j++) {
                    if (row == null) {
                        data[i][j] = "";
                        continue;
                    }
                    XSSFCell cell = row.getCell(j);
                    if (cell == null || cell.getCellType() == CellType.BLANK) {
                        data[i][j] = "";
                    } else {
                        data[i][j] = formatter.formatCellValue(cell);
                    }
                }
            }

        } catch (IOException e) {
            throw new RuntimeException("Failed to read Excel test data from: " + TEST_DATA_PATH, e);
        }

        return data;
    }
    
    public static String captureScreenshot(WebDriver driver, String testName) {

        File srcScreenshot = ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.FILE);

        String destinationScreenshotPath =
                System.getProperty("user.dir")
                + "\\Screenshots\\" + testName + ".png";

        try {

            File destinationFile = new File(destinationScreenshotPath);

            // Create folder if it doesn't exist
            destinationFile.getParentFile().mkdirs();

            // Copy screenshot
            Files.copy(
                    srcScreenshot.toPath(),
                    destinationFile.toPath(),
                    StandardCopyOption.REPLACE_EXISTING
            );

        } catch (IOException e) {
            e.printStackTrace();
        }

        return destinationScreenshotPath;
    }
}
