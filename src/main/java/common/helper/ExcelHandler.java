package common.helper;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class ExcelHandler {
    static FileInputStream fis = null;

    private FileInputStream getFileInput()
    {
        String filePath = System.getProperty("user.dir") + "/src/test/java/data/LoginData.xlsx";
        System.out.println(filePath);
        File file = new File(filePath);

        try {
            fis = new FileInputStream(file);
        } catch (FileNotFoundException e) {
            System.out.println("File not found! Check file path");
            throw new RuntimeException(e);
        }
        return fis;

    }

    public Object[][] getExcelData() throws IOException {
        fis = getFileInput();
        XSSFWorkbook wb = new XSSFWorkbook(fis);
        XSSFSheet sheet = wb.getSheetAt(0);
        int rows = sheet.getPhysicalNumberOfRows();
        int cols = sheet.getRow(0).getPhysicalNumberOfCells();

        Object[][] data = new Object[rows - 1][cols];

        for(int i = 1; i < rows; i++){
            Row row = sheet.getRow(i);
            for(int j = 0; j < cols; j++){
                data[i - 1][j] = row.getCell(j).toString();
            }
        }
        wb.close();
        fis.close();
        return data;


    }




}
