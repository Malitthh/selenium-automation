package org.test.tests;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Iterator;
import java.util.Map;

import org.test.util.files.ExcelReader;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/** Logins that must be refused. Every row in LoginData.xlsx is one test. */
public class TC_Excel_Login extends BaseTest {

	@DataProvider(name = "refusedLogins", parallel = true)
	public Iterator<Object[]> refusedLogins() {
		return ExcelReader.readRows("/testdata/LoginData.xlsx", "RefusedLogins").stream()
				.map(row -> new Object[] { row })
				.iterator();
	}

	@Test(dataProvider = "refusedLogins", description = "A wrong login is refused with a clear message")
	public void wrongLoginIsRefused(Map<String, String> row) {
		String error = openLoginPage()
				.submit(row.get("username"), row.get("password"))
				.getErrorMessage();

		assertThat(error).isEqualTo(row.get("expectedError"));
	}
}
