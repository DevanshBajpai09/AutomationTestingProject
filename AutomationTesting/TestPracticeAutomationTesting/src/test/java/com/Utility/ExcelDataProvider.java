package com.Utility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelDataProvider {

    XSSFWorkbook wb;

    String filePath =
            "C:\\AutomationTesting\\TestPracticeAutomationTesting\\src\\test\\resources\\TestPracticeAutomationData.xlsx";

    public ExcelDataProvider() throws FileNotFoundException {

        try {

            FileInputStream file = new FileInputStream(filePath);

            wb = new XSSFWorkbook(file);

        } catch (Exception e) {

            System.out.println("The error occurred in ExcelDataProvider : "
                    + e.getMessage());
        }
    }

    // Read any type of cell (String, Number, Date, etc.)
    public String getCellData(String sheetName, int row, int column) {

        DataFormatter formatter = new DataFormatter();

        return formatter.formatCellValue(
                wb.getSheet(sheetName)
                        .getRow(row)
                        .getCell(column));
    }

    // Read sheet by index
    public String getCellData(int sheetIndex, int row, int column) {

        DataFormatter formatter = new DataFormatter();

        return formatter.formatCellValue(
                wb.getSheetAt(sheetIndex)
                        .getRow(row)
                        .getCell(column));
    }

    // Numeric value if needed separately
    public Double getNumericalData(String sheetName, int row, int column) {

        return wb.getSheet(sheetName)
                .getRow(row)
                .getCell(column)
                .getNumericCellValue();
    }
    public int getRowCount(String sheetName) {

        return wb.getSheet(sheetName).getLastRowNum();
    }

}