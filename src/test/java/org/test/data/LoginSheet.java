package org.test.data;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.List;
import java.util.stream.IntStream;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/** Reads the logins that must be refused from LoginData.xlsx, so a tester can add one without touching the code. */
public final class LoginSheet {

    private static final String FILE = "/testdata/LoginData.xlsx";
    private static final String SHEET = "RefusedLogins";

    /** One row of the sheet. */
    public record RefusedLogin(String username, String password, String expectedError) {}

    private LoginSheet() {}

    public static List<RefusedLogin> refusedLogins() {
        try (InputStream file = LoginSheet.class.getResourceAsStream(FILE);
                Workbook workbook = new XSSFWorkbook(file)) {
            Sheet sheet = workbook.getSheet(SHEET);
            return IntStream.rangeClosed(1, sheet.getLastRowNum())
                    .mapToObj(sheet::getRow)
                    .map(LoginSheet::toLogin)
                    .toList();
        } catch (IOException e) {
            throw new UncheckedIOException("Could not read " + FILE, e);
        }
    }

    private static RefusedLogin toLogin(Row row) {
        DataFormatter cell = new DataFormatter();
        return new RefusedLogin(
                cell.formatCellValue(row.getCell(0)),
                cell.formatCellValue(row.getCell(1)),
                cell.formatCellValue(row.getCell(2)));
    }
}
