package utilities;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.*;

public class ExcelUtility {

    private String filePath;
    private FileInputStream fis;
    private FileOutputStream fos;
    private XSSFWorkbook workbook;
    private XSSFSheet sheet;
    private XSSFRow row;
    private XSSFCell cell;

    public ExcelUtility(String filePath) {
        this.filePath = filePath;
    }

    // -----------------------------
    // Get total number of rows
    // -----------------------------
    public int getRowCount(String sheetName) throws IOException {
        fis = new FileInputStream(filePath);
        workbook = new XSSFWorkbook(fis);
        sheet = workbook.getSheet(sheetName);
        int rowCount = sheet.getLastRowNum();
        workbook.close();
        fis.close();
        return rowCount;
    }

    // -----------------------------
    // Get total number of cells in a row
    // -----------------------------
    public int getCellCount(String sheetName, int rowNum) throws IOException {
        fis = new FileInputStream(filePath);
        workbook = new XSSFWorkbook(fis);
        sheet = workbook.getSheet(sheetName);
        row = sheet.getRow(rowNum);
        int cellCount = row.getLastCellNum();
        workbook.close();
        fis.close();
        return cellCount;
    }

    // -----------------------------
    // Get cell data as String
    // -----------------------------
    public String getCellData(String sheetName, int rowNum, int colNum) throws IOException {
        fis = new FileInputStream(filePath);
        workbook = new XSSFWorkbook(fis);
        sheet = workbook.getSheet(sheetName);
        row = sheet.getRow(rowNum);
        cell = row.getCell(colNum);

        DataFormatter formatter = new DataFormatter();
        String data = formatter.formatCellValue(cell);

        workbook.close();
        fis.close();
        return data;
    }

    // -----------------------------
    // Set cell data
    // -----------------------------
    public void setCellData(String sheetName, int rowNum, int colNum, String data) throws IOException {
        fis = new FileInputStream(filePath);
        workbook = new XSSFWorkbook(fis);
        sheet = workbook.getSheet(sheetName);

        row = sheet.getRow(rowNum);
        if (row == null) row = sheet.createRow(rowNum);

        cell = row.getCell(colNum);
        if (cell == null) cell = row.createCell(colNum);

        cell.setCellValue(data);

        fos = new FileOutputStream(filePath);
        workbook.write(fos);

        workbook.close();
        fis.close();
        fos.close();
    }

    // -----------------------------
    // Fill cell with GREEN color
    // -----------------------------
    public void fillGreenColor(String sheetName, int rowNum, int colNum) throws IOException {
        setColor(sheetName, rowNum, colNum, IndexedColors.BRIGHT_GREEN);
    }

    // -----------------------------
    // Fill cell with RED color
    // -----------------------------
    public void fillRedColor(String sheetName, int rowNum, int colNum) throws IOException {
        setColor(sheetName, rowNum, colNum, IndexedColors.RED);
    }

    // -----------------------------
    // Internal helper for coloring
    // -----------------------------
    private void setColor(String sheetName, int rowNum, int colNum, IndexedColors color) throws IOException {
        fis = new FileInputStream(filePath);
        workbook = new XSSFWorkbook(fis);
        sheet = workbook.getSheet(sheetName);

        row = sheet.getRow(rowNum);
        if (row == null) row = sheet.createRow(rowNum);

        cell = row.getCell(colNum);
        if (cell == null) cell = row.createCell(colNum);

        CellStyle style = workbook.createCellStyle();
        style.setFillForegroundColor(color.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        cell.setCellStyle(style);

        fos = new FileOutputStream(filePath);
        workbook.write(fos);

        workbook.close();
        fis.close();
        fos.close();
    }
}
