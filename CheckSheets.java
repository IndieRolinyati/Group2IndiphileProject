import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileInputStream;

public class CheckSheets {
    public static void main(String[] args) throws Exception {
        String filePath = "C:\\Users\\indiphile\\Documents\\NdosiAutomationProjects\\Group2IndiphileProject\\src\\test\\java\\TestData\\TestData.xlsx";
        FileInputStream fs = new FileInputStream(filePath);
        XSSFWorkbook workbook = new XSSFWorkbook(fs);

        System.out.println("Available sheets in TestData.xlsx:");
        int sheetCount = workbook.getNumberOfSheets();
        for (int i = 0; i < sheetCount; i++) {
            System.out.println("  Sheet " + (i+1) + ": \"" + workbook.getSheetName(i) + "\"");
        }

        workbook.close();
        fs.close();
    }
}

