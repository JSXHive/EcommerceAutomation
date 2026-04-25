package com.ecommerce.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ExcelUtils {

    private Workbook workbook;
    private Sheet sheet;
    private String filePath;

    /**
     * Constructor to load Excel file
     */
    public ExcelUtils(String filePath, String sheetName) {
        this.filePath = filePath;
        try (FileInputStream fis = new FileInputStream(filePath)) {
            workbook = new XSSFWorkbook(fis);
            sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                throw new RuntimeException("Sheet not found: " + sheetName);
            }
        } catch (IOException e) {
            Log.error("Failed to load Excel file: " + e.getMessage());
            throw new RuntimeException("Excel file not found: " + filePath);
        }
    }

    /**
     * Get cell data as String
     */
    public String getCellData(int rowNum, int colNum) {
        Row row = sheet.getRow(rowNum);
        if (row == null) {
            return "";
        }
        Cell cell = row.getCell(colNum);
        if (cell == null) {
            return "";
        }
        return getCellValueAsString(cell);
    }

    /**
     * Get cell data as String (0-based index)
     */
    public String getCellData(int rowNum, String columnName) {
        int colNum = getColumnIndex(columnName);
        return getCellData(rowNum, colNum);
    }

    /**
     * Set cell data
     */
    public void setCellData(int rowNum, int colNum, String value) {
        Row row = sheet.getRow(rowNum);
        if (row == null) {
            row = sheet.createRow(rowNum);
        }
        Cell cell = row.getCell(colNum);
        if (cell == null) {
            cell = row.createCell(colNum);
        }
        cell.setCellValue(value);

        // Write to file
        try (FileOutputStream fos = new FileOutputStream(filePath)) {
            workbook.write(fos);
        } catch (IOException e) {
            Log.error("Failed to write to Excel: " + e.getMessage());
        }
    }

    /**
     * Get all test data as List of Maps
     */
    public List<Map<String, String>> getAllTestData() {
        List<Map<String, String>> testDataList = new ArrayList<>();
        int rowCount = getRowCount();
        if (rowCount <= 1) {
            return testDataList;
        }

        Row headerRow = sheet.getRow(0);
        for (int i = 1; i < rowCount; i++) {
            Map<String, String> rowData = new HashMap<>();
            Row dataRow = sheet.getRow(i);
            if (dataRow == null) continue;

            for (int j = 0; j < headerRow.getPhysicalNumberOfCells(); j++) {
                String key = getCellValueAsString(headerRow.getCell(j));
                String value = getCellValueAsString(dataRow.getCell(j));
                rowData.put(key, value);
            }
            testDataList.add(rowData);
        }
        return testDataList;
    }

    /**
     * Get test data for specific row
     */
    public Map<String, String> getTestData(int rowNum) {
        Map<String, String> testData = new HashMap<>();
        Row headerRow = sheet.getRow(0);
        Row dataRow = sheet.getRow(rowNum);

        if (dataRow == null) {
            return testData;
        }

        for (int i = 0; i < headerRow.getPhysicalNumberOfCells(); i++) {
            String key = getCellValueAsString(headerRow.getCell(i));
            String value = getCellValueAsString(dataRow.getCell(i));
            testData.put(key, value);
        }
        return testData;
    }

    /**
     * Get row count (excluding header)
     */
    public int getRowCount() {
        return sheet.getPhysicalNumberOfRows();
    }

    /**
     * Get column count
     */
    public int getColumnCount() {
        Row headerRow = sheet.getRow(0);
        if (headerRow == null) {
            return 0;
        }
        return headerRow.getPhysicalNumberOfCells();
    }

    /**
     * Get column index by name
     */
    public int getColumnIndex(String columnName) {
        Row headerRow = sheet.getRow(0);
        if (headerRow == null) {
            return -1;
        }

        for (int i = 0; i < headerRow.getPhysicalNumberOfCells(); i++) {
            String cellValue = getCellValueAsString(headerRow.getCell(i));
            if (cellValue.equalsIgnoreCase(columnName)) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Convert Cell to String value
     */
    private String getCellValueAsString(Cell cell) {
        if (cell == null) {
            return "";
        }

        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                } else {
                    // Handle numeric values (avoid scientific notation)
                    double numericValue = cell.getNumericCellValue();
                    if (numericValue == (long) numericValue) {
                        return String.valueOf((long) numericValue);
                    } else {
                        return String.valueOf(numericValue);
                    }
                }
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                return cell.getCellFormula();
            case BLANK:
                return "";
            default:
                return "";
        }
    }

    /**
     * Check if test should be executed (based on 'RunMode' column)
     */
    public boolean isTestExecutable(String testCaseName) {
        int testCaseColumn = getColumnIndex("TestCase");
        int runModeColumn = getColumnIndex("RunMode");

        if (testCaseColumn == -1 || runModeColumn == -1) {
            return true; // Run all if columns not found
        }

        for (int i = 1; i < getRowCount(); i++) {
            String testCase = getCellData(i, testCaseColumn);
            if (testCase.equalsIgnoreCase(testCaseName)) {
                String runMode = getCellData(i, runModeColumn);
                return runMode.equalsIgnoreCase("Yes");
            }
        }
        return false;
    }

    /**
     * Create new sheet
     */
    public void createSheet(String sheetName) {
        sheet = workbook.createSheet(sheetName);
    }

    /**
     * Close workbook
     */
    public void closeWorkbook() {
        try {
            if (workbook != null) {
                workbook.close();
            }
        } catch (IOException e) {
            Log.error("Failed to close workbook: " + e.getMessage());
        }
    }

    /**
     * Write test result to Excel
     */
    public void writeTestResult(String testCaseName, String status, String executionTime) {
        int statusColumn = getColumnIndex("Status");
        int timeColumn = getColumnIndex("ExecutionTime");

        if (statusColumn == -1 || timeColumn == -1) {
            return;
        }

        for (int i = 1; i < getRowCount(); i++) {
            String testCase = getCellData(i, getColumnIndex("TestCase"));
            if (testCase.equalsIgnoreCase(testCaseName)) {
                setCellData(i, statusColumn, status);
                setCellData(i, timeColumn, executionTime);
                break;
            }
        }
    }
}