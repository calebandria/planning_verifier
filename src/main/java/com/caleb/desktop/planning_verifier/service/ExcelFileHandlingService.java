package com.caleb.desktop.planning_verifier.service;

import com.caleb.desktop.planning_verifier.model.ExcelDataModels;
import com.caleb.desktop.planning_verifier.util.ExcelUtils;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class ExcelFileHandlingService {
    public List<ExcelDataModels> readExcelFileSeparatedByBlankLines(File file) throws Exception {
        List<ExcelDataModels> dataList = new ArrayList<>();
        ExcelUtils utils;
        try (Workbook workbook = WorkbookFactory.create(file)){
            Sheet sheet = workbook.getSheetAt(utils.getSheetIndex(dataList.sheetName, workbook));
        }
    }
}
