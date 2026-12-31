# Selenium Automation

A small Selenium framework to practise web UI testing with Java. It tests [Sauce Demo](https://www.saucedemo.com), a demo shop made for test automation practice.

You will practise:

- the Page Object Model
- login tests with data from a config file and from an Excel file
- waiting for the page the right way, without sleeps
- running tests at the same time, each in its own browser
- an HTML report with a screenshot of every failure

## What you need

| Tool | Check it with |
| --- | --- |
| [Java JDK 17 or newer](https://adoptium.net) | `java -version` |
| [Git](https://git-scm.com/downloads) | `git --version` |
| [Google Chrome](https://www.google.com/chrome/) | open it once |

You don't need to install Maven or a browser driver. The Maven wrapper in this project downloads Maven, and Selenium finds the right driver for your browser.

## Quick start

Windows PowerShell:

```powershell
git clone https://github.com/Malitthh/selenium-automation.git
cd selenium-automation
.\mvnw.cmd test
start target\report\index.html
```

macOS, Linux or Git Bash:

```bash
git clone https://github.com/Malitthh/selenium-automation.git
cd selenium-automation
./mvnw test
```

Then open `target/report/index.html` in your browser.

The first run takes a few minutes because it downloads the libraries. Later runs take about 20 seconds. You should see:

```
Tests run: 14, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

## Other ways to run

On macOS and Linux, use `./mvnw` in place of `.\mvnw.cmd`.

| I want to | Command |
| --- | --- |
| Watch the browser | `.\mvnw.cmd test -Dheadless=false` |
| Run only the quick smoke tests | `.\mvnw.cmd test -Dsuite=Smoke` |
| Run one test class | `.\mvnw.cmd test -Dtest=TC_Cart` |
| Run one test | `.\mvnw.cmd test "-Dtest=TC_Cart#removedProductIsNotInTheCart"` |
| Use Microsoft Edge | `.\mvnw.cmd test -Dbrowser=edge` |

`-Dbrowser=firefox` is there too, if you have Firefox.

The default settings are in [`config.properties`](src/main/resources/config/config.properties). A `-D` option changes a setting for one run only.

You can also open the project in IntelliJ IDEA or Eclipse as a Maven project, and run a test class with the TestNG plugin.

## Project layout

```
src/main/java/org/test/
  pages/                 one class per page: locators and actions (PG_Login, PG_Products, ...)
  util/files/
    BrowserFactory       starts and stops the browser
    CommonActions        click, type and read text, always with a wait
    ConfigDataProvider   reads config.properties and the -D options
    ExcelReader          reads test data from Excel
src/main/resources/config/config.properties
src/test/java/org/test/
  tests/                 the tests (TC_...), and BaseTest, which opens and closes the browser
  util/                  the HTML report and the screenshots
src/test/resources/
  testdata/LoginData.xlsx   logins that must be refused, one test per row
  testplan/                 which tests run: Regression.xml (all) and Smoke.xml
```

## Add your own test

Add this test to [`TC_Products.java`](src/test/java/org/test/tests/TC_Products.java), above the last `}`:

```java
	@Test(description = "Products can be sorted from high to low price")
	public void sortByPriceHighToLow() {
		PG_Products products = loginWithConfigUser();

		products.sortBy("Price (high to low)");

		assertThat(products.getProductPrices()).isSortedAccordingTo(Comparator.reverseOrder());
	}
```

Run it:

```powershell
.\mvnw.cmd test "-Dtest=TC_Products#sortByPriceHighToLow"
```

If you create a new test class, also add it to `src/test/resources/testplan/Regression.xml`.

## Practice exercises

1. Add a row to `LoginData.xlsx` for a user name with a space at the end. What does the site do?
2. Test the logout link in the menu. You need a new method in a page class.
3. Create a page class for the product details page, and check that its price matches the price in the list.
4. Log in as `problem_user` and run the sorting tests. Which ones fail, and what does the screenshot show?
5. Test that the Continue Shopping button in the cart goes back to the products.
6. Add a browser size to `config.properties`, and run the tests at the size of a phone.

## If something goes wrong

- **`JAVA_HOME` is not set or `java` is not found:** install the JDK, then open a new terminal.
- **`release version 17 not supported`:** your Java is older than 17. Check `java -version`.
- **`session not created` or no browser starts:** update Chrome and run again. Behind a company proxy, Selenium may not be able to download the driver.
- **`Failed to delete ... target`:** the report is open in another program. Close it and run again.
- **A test fails now and then on a slow connection:** set a higher `timeout.seconds` in `config.properties`.

## Learn more

- [Selenium documentation](https://www.selenium.dev/documentation/)
- [Selenium: test practices](https://www.selenium.dev/documentation/test_practices/)
- [TestNG documentation](https://testng.org)
- [AssertJ documentation](https://assertj.github.io/doc/)
- [Apache POI, for Excel files](https://poi.apache.org/components/spreadsheet/quick-guide.html)

## Contributing

Pull requests are welcome. Please read [CONTRIBUTING.md](CONTRIBUTING.md) first. For a question or a problem, open an [issue](https://github.com/Malitthh/selenium-automation/issues).
