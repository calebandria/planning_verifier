package com.caleb.desktop.planning_verifier.util;

import lombok.AllArgsConstructor;
import org.apache.poi.ss.usermodel.Workbook;

@AllArgsConstructor
public class ExcelUtils {
    public int getSheetIndex(String sheetName, Workbook workbook) throws Exception {
        int sheetIndex = workbook.getSheetIndex(sheetName);
        try {
            if (sheetIndex == -1) {
                throw new Exception("Sheet with name '" + sheetName + "' not found in the workbook.");
            }
            else {
                return sheetIndex;
            }
        } catch (Exception e) {
            // Handle the exception as needed, e.g., log it or rethrow it
            System.err.println(e.getMessage());
            throw e; // Rethrow the exception after logging
        }
    }
}
