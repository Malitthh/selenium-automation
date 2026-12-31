package org.test.util.files;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/**
 * Reads test data from an .xlsx file. The first row holds the column names.
 */
public final class ExcelReader {

	private ExcelReader() {
	}

	/** Returns one map per data row: column name to cell text. An empty cell becomes an empty string. */
	public static List<Map<String, String>> readRows(String resourcePath, String sheetName) {
		try (InputStream file = ExcelReader.class.getResourceAsStream(resourcePath)) {
			if (file == null) {
				throw new IllegalArgumentException("Excel file not found: " + resourcePath);
			}
			try (Workbook workbook = new XSSFWorkbook(file)) {
				Sheet sheet = workbook.getSheet(sheetName);
				if (sheet == null) {
					throw new IllegalArgumentException("Sheet '" + sheetName + "' not found in " + resourcePath);
				}
				return readSheet(sheet);
			}
		} catch (IOException e) {
			throw new UncheckedIOException("Could not read " + resourcePath, e);
		}
	}

	private static List<Map<String, String>> readSheet(Sheet sheet) {
		DataFormatter formatter = new DataFormatter();
		Row header = sheet.getRow(0);
		List<Map<String, String>> rows = new ArrayList<>();
		for (int i = 1; i <= sheet.getLastRowNum(); i++) {
			Row row = sheet.getRow(i);
			if (row == null) {
				continue;
			}
			Map<String, String> values = new LinkedHashMap<>();
			for (int column = 0; column < header.getLastCellNum(); column++) {
				values.put(formatter.formatCellValue(header.getCell(column)),
						formatter.formatCellValue(row.getCell(column)));
			}
			rows.add(values);
		}
		return rows;
	}
}
