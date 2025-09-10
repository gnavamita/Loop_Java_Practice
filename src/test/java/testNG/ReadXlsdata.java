package testNG;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class ReadXlsdata {

    public static void main(String[] args) {

    }

    public void getData(String excelsheetname) throws IOException {

        File f = new File(System.getProperty("user.dir")+ "");

        FileInputStream fis = new FileInputStream(f);

        Workbook wb = WorkbookFactory.create(fis);

        Sheet sheetname = wb.getSheet(excelsheetname);



    }
}
