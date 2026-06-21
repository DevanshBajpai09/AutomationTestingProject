package com.FrameWorkTestCases;

import java.sql.ResultSet;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.Utility.DatabaseDataProvider;
import com.pages.BaseClass;
import com.pages.DataEntryFormPage;

public class TestPracticeAutomationTest extends BaseClass {

    @Test
    public void TestPracticeAutomation() throws Exception {

        DataEntryFormPage page =
                PageFactory.initElements(driver, DataEntryFormPage.class);

        if(config.getDataSource().equalsIgnoreCase("Excel")) {

            int rows = excel.getRowCount("sheet1");

            for(int i=1;i<=rows;i++) {

                page.DataEntryForm(
                        excel.getCellData("sheet1", i, 0),
                        excel.getCellData("sheet1", i, 1),
                        excel.getCellData("sheet1", i, 2),
                        excel.getCellData("sheet1", i, 3),
                        excel.getCellData("sheet1", i, 4),
                        excel.getCellData("sheet1", i, 5),
                        excel.getCellData("sheet1", i, 6),
                        excel.getCellData("sheet1", i, 7),
                        excel.getCellData("sheet1", i, 8),
                        excel.getCellData("sheet1", i, 9),
                        excel.getCellData("sheet1", i, 10),
                        excel.getCellData("sheet1", i, 11),
                        excel.getCellData("sheet1", i, 12)
                        
                );
                Thread.sleep(3000); // wait 3 seconds

                driver.navigate().refresh();

                Thread.sleep(3000); // wait after refresh
            }

        } else {

            DatabaseDataProvider db = new DatabaseDataProvider();

            ResultSet rs = db.getData();

            while(rs.next()) {

                page.DataEntryForm(
                        rs.getString("Name"),
                        rs.getString("Email"),
                        rs.getString("Phone"),
                        rs.getString("Address"),
                        rs.getString("Gender"),
                        rs.getString("Day"),
                        rs.getString("Country"),
                        rs.getString("Color"),
                        rs.getString("Animal"),
                        rs.getString("DatePicker1"),
                        rs.getString("DatePicker2"),
                        rs.getString("StartDate"),
                        rs.getString("EndDate")
                );
                Thread.sleep(3000); // wait 3 seconds

                driver.navigate().refresh();

                Thread.sleep(3000); // wait after refresh
            }
        }
    }
}