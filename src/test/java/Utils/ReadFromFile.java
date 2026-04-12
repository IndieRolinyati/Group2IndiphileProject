package Utils;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class ReadFromFile {
    private static final String testData = System.getProperty("user.dir") + "\\src\\test\\java\\TestData\\TestData.xlsx";

    public static DataFormatter dataFormatter = new DataFormatter(); // create a data formatter object to convert cell values to string

    static FileInputStream fs;

    //Java opens the Excelsheet
    static {
        try { //java handle errors
            fs = new FileInputStream(testData);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    static XSSFWorkbook workbook;

    static {
        try {
            workbook = new XSSFWorkbook(fs);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    static XSSFSheet sheetLogin = workbook.getSheet("login");

    public static String email = sheetLogin.getRow(1).getCell(0).getStringCellValue(); //the row and collumn are interms of indexis

    public static String password = dataFormatter.formatCellValue(sheetLogin.getRow(1).getCell(1));

    static XSSFSheet sheetOrderDetails = workbook.getSheet("OrderDetails");

    public static String quantity = sheetOrderDetails.getRow(1).getCell(0).getStringCellValue();

    public static String address = dataFormatter.formatCellValue(sheetOrderDetails.getRow(1).getCell(1));

    public static String discountCode = dataFormatter.formatCellValue(sheetOrderDetails.getRow(1).getCell(2));


}
