# Selenium Automation

A test framework for [Sauce Demo](https://www.saucedemo.com), a demo web shop. People come to a shop to find a product, put it in the cart and pay the right price. If one of those steps breaks, the shop loses the sale or the trust of the customer. These tests walk the same steps in a real browser and check the rules behind them.

You will practise planning tests from product risks, page objects, waits without sleeps, parallel runs, known issues and code rules that a tool checks.

## What you need

| Tool | Check it with |
| --- | --- |
| [Java JDK 17 or newer](https://adoptium.net) | `java -version` |
| [Git](https://git-scm.com/downloads) | `git --version` |
| [Google Chrome](https://www.google.com/chrome/) | open it once |

You don't need to install Maven or a browser driver. The Maven wrapper in this project downloads Maven, and Selenium finds the right driver.

## Quick start

Windows PowerShell:

```powershell
git clone https://github.com/Malitthh/selenium-automation.git
cd selenium-automation
.\mvnw.cmd verify
start target\report\index.html
```

macOS, Linux or Git Bash:

```bash
git clone https://github.com/Malitthh/selenium-automation.git
cd selenium-automation
./mvnw verify
```

Then open `target/report/index.html` in your browser.

The first run takes a few minutes because it downloads the libraries. Later runs take less than a minute. You should see:

```
Tests run: 40, Failures: 0, Errors: 0, Skipped: 7
BUILD SUCCESS
```

The 7 skipped tests are faults that the shop has today. They are listed as [known issues](docs/TEST-STRATEGY.md#known-issues).

## Walk the product first

Do this by hand once. Then you know what the tests do, and why.

1. Open [saucedemo.com](https://www.saucedemo.com) and press Login with empty fields. Read the message.
2. Log in as `standard_user` with the password `secret_sauce`.
3. Sort the products by price. Is the order right?
4. Add the Fleece Jacket and the Bike Light. Look at the number on the cart icon.
5. Open the cart, press Checkout and leave the postal code empty. What does the shop say?
6. Fill in all three fields and continue. Add up the prices yourself, then the 8% tax. Look closely at the item total.
7. Press Finish, then look at the cart icon again.
8. Log out and log in as `problem_user`. What is wrong with the pictures?

In step 6 you found known issue KI-2, and in step 8 KI-4.

## How it is laid out

```
src/main/java/org/test/       HOW to use the shop
  pages/       one class per page: where things are and what a person can do there
  browser/     BrowserFactory starts a browser, Ui clicks and types with a wait
  model/       small data types: Product, Customer, OrderTotals, Money, SortOrder
  config/      Config reads the settings
src/test/java/org/test/       WHAT is right
  tests/       one class per risk, and BaseTest, which gives every test its own browser
  data/        products, customers, the price rules, the risks
  report/      the HTML report and the known issues
src/test/resources/testdata/LoginData.xlsx   logins that must be refused, one test per row
config/checkstyle.xml                        the code rules
docs/                                        the test strategy and the code guide
```

A test calls a page, the page calls `Ui`, and `Ui` calls Selenium. A test never sees a locator, and a page never decides what is right.

## Daily commands

On macOS and Linux, use `./mvnw` in place of `.\mvnw.cmd`.

| I want to | Command |
| --- | --- |
| Run everything that GitHub runs | `.\mvnw.cmd verify` |
| Run only the tests | `.\mvnw.cmd test` |
| Run the 3 smoke tests | `.\mvnw.cmd test "-Dgroups=smoke"` |
| Run the tests of one risk | `.\mvnw.cmd test "-Dgroups=R5-price"` |
| Run one class | `.\mvnw.cmd test "-Dtest=CartTest"` |
| Run one test | `.\mvnw.cmd test "-Dtest=CartTest#cartHoldsTheChosenProducts"` |
| Watch the browser | `.\mvnw.cmd test "-Dtest=LoginTest" "-Dheadless=false"` |
| Use Microsoft Edge | `.\mvnw.cmd test "-Dgroups=smoke" "-Dbrowser=edge"` |
| Check only the code rules | `.\mvnw.cmd verify -DskipTests` |
| Fix the formatting | `.\mvnw.cmd spotless:apply` |

`-Dbrowser=firefox` is there too, if you have Firefox. All settings are in [`config.properties`](src/main/resources/config/config.properties).

## Write your first test

A customer has two products in the cart and removes one there. Which bug could hide here? The shop could remove the wrong one. Add this test to [`CartTest.java`](src/test/java/org/test/tests/CartTest.java), above the last `}`:

```java
    @Test(groups = Risk.CART, description = "Removing a product in the cart keeps the other one")
    public void removingInTheCartKeepsTheOthers() {
        var cart = shop().enter().add(BACKPACK.name(), ONESIE.name()).header().openCart();

        cart.remove(BACKPACK.name());

        assertThat(cart.products()).containsExactly(ONESIE);
    }
```

The three blocks are arrange, act and assert: prepare, do one thing, check. Run it:

```powershell
.\mvnw.cmd test "-Dtest=CartTest#removingInTheCartKeepsTheOthers"
```

Now make it fail on purpose: change `ONESIE` in the last line to `BACKPACK` and run it again. A test that you never saw fail proves nothing. Then change it back, and run `.\mvnw.cmd verify`.

## Learning path

From easy to hard. Each one adds a check that isn't there yet.

1. **A new login row.** Add `standard_user` with a space at the end to `LoginData.xlsx`. *Good looks like:* one new row, no change in the code, and you can say why this row is a different case from the others.
2. **Another cart.** Add a cart with four products to `carts()` in `PriceTest`. *Good looks like:* you know the right total before you run it. If it fails, you can say whether it is KI-2 or something new.
3. **An unknown product.** Open `/inventory-item.html?id=99` after a login. First decide what a customer should see, then write the test. *Good looks like:* a new method in `Shop`, and the check is about the customer, not about a CSS class.
4. **A new known issue.** Log in as `problem_user` and sort the list. *Good looks like:* a test that says what should happen, marked `@KnownIssue("KI-8")`, with a bug report in the strategy that a developer could work from.
5. **The shop on a phone.** Add a browser size to the settings. *Good looks like:* one new key in `config.properties`, one new field in `Config`, one change in `BrowserFactory`, and no change in any test.
6. **A new risk.** The menu has Reset App State. What could go wrong with it? *Good looks like:* a new row in the risk table first, then one or two tests that serve it.

## If something goes wrong

- **`java` is not found or `JAVA_HOME` is not set:** install the JDK, then open a new terminal.
- **`release version 17 not supported`:** your Java is older than 17. Check `java -version`.
- **`session not created`:** update Chrome and run again. Behind a company proxy, Selenium may not be able to download the driver.
- **`KI-... looks fixed`:** the shop repaired a known fault. Remove `@KnownIssue` from that test and the entry from the strategy.
- **`format violations`:** run `.\mvnw.cmd spotless:apply`.
- **`Failed to delete ... target`:** the report is open in another program. Close it and run again.
- **Timeouts on a slow connection:** set a higher `timeout.seconds` in `config.properties`.

## Read more

- [Test strategy](docs/TEST-STRATEGY.md): the risks, the techniques and the known issues
- [Code guide](docs/CODE-GUIDE.md): the principles, the rules, and weak code made better
- [Selenium documentation](https://www.selenium.dev/documentation/), with its [test practices](https://www.selenium.dev/documentation/test_practices/)
- [TestNG](https://testng.org), [AssertJ](https://assertj.github.io/doc/), [Checkstyle](https://checkstyle.org) and [Spotless](https://github.com/diffplug/spotless/tree/main/plugin-maven)

## Contributing

Pull requests are welcome. Please read [CONTRIBUTING.md](CONTRIBUTING.md) first. For a question or a problem, open an [issue](https://github.com/Malitthh/selenium-automation/issues).
