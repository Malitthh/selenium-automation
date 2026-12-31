# Code guide

How the code in this repo is written, and why. The examples called "weak" come from the first version of this project.

## Principles, and where to see them

| Principle | In one sentence | See it in |
| --- | --- | --- |
| Single responsibility | A class has one reason to change. A page changes when the site changes, a test when the rule changes. | `CartPage` and `CartTest` |
| Don't repeat yourself | The product box looks the same on four pages, so one class reads it. | `ProductTiles` |
| Keep it simple | No base page and no factory for pages, because plain constructors do the job. | `pages/` |
| Build only what you need | `Ui` has six methods, and each one is used. | `Ui` |
| Composition over inheritance | A page has a `Ui` and a `ShopHeader`. It doesn't inherit from them. | `ProductsPage` |
| Pass things in | `Shop` gets the browser and the settings. It never looks for them in a static field, so tests can run side by side. | `Shop`, `BaseTest` |
| Data doesn't change | Records can't be changed after they are made, so one test can't spoil the data of another. | `Product`, `OrderTotals` |
| Fail fast and say why | A wrong setting stops the run at once, with the name of the setting. | `Config.setting` |
| No magic numbers | The tax rate has a name and stands in one place. | `PriceRules` |
| Arrange, act, assert | A test prepares, does one thing, then checks. Empty lines show the parts. | `CartTest` |
| FIRST tests | Fast, independent, repeatable, self-checking, and written in time. Each test has its own browser and its own cart. | `BaseTest` |

## Weak code made better

### 1. A test must check something

Weak:

```java
@Test(description = "Login TC")
public void Test() throws InterruptedException {
    login.login(config.getuser(), config.getpassword);
}
```

This test is green when the login fails, because it never looks at the result. The name says nothing either.

Better, from `LoginTest`:

```java
public void customerLogsIn() {
    var products = shop().openLogin().login(config().username(), config().password());

    assertThat(products.products()).isNotEmpty();
}
```

### 2. Say no to a wrong input

Weak:

```java
} else if (browserName.equals("FireFox")) {

} else {
    System.out.println("We do not support this browser");
}
driver.manage().timeouts().pageLoadTimeout(420, TimeUnit.SECONDS);
```

For Firefox nothing happens at all. In both cases the code goes on without a browser and crashes on the next line with a `NullPointerException`, far from the real reason.

Better, from `BrowserFactory`:

```java
default -> throw new IllegalArgumentException(
        "Unknown browser '" + config.browser() + "'. Use chrome, edge or firefox.");
```

### 3. Wait for the thing you need

Weak:

```java
driver.manage().timeouts().implicitlyWait(420, TimeUnit.SECONDS);

public void enterText(String text, By textobj) {
    driver.findElement(textobj).sendKeys(text);
}
```

One wrong locator blocks the run for 7 minutes. And it only waits until the field exists, not until a person can see it.

Better, from `Ui`:

```java
public WebElement waitFor(By locator) {
    return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
}
```

The wait takes 10 seconds at most, and the error names the locator.

### 4. Find files on every computer

Weak:

```java
String filepath2 = System.getProperty("user.dir");
String ss = filepath2 + "\\excels_Testdata\\Testdata.xlsx";
String u = exceldata2.getCellData(1, 1); // Row & Column
```

The path works only on Windows and only from one folder. `(1, 1)` needs a comment to be understood.

Better, from `LoginSheet`:

```java
LoginSheet.class.getResourceAsStream("/testdata/LoginData.xlsx")

public record RefusedLogin(String username, String password, String expectedError) {}
```

Java finds the file on every system, and the names explain themselves.

### 5. Delete what you don't use

Weak:

```java
/*public void warningMessage() {
    ...
        Thread.sleep(7000);
        System.out.println("Button Clicked");
}*/
```

Nobody knows if this code still works or why it is here. Git remembers it, so the file doesn't have to. The build now stops on code in comments and on `Thread.sleep`.

### 6. Money is not a double

Weak, and this is what the shop does today (see KI-2):

```java
double total = 9.99 + 49.99; // 59.980000000000004
```

Better, from `Money`:

```java
return new BigDecimal(text.substring(dollar + 1));
```

`BigDecimal` counts in decimals, as people do. That is how the test could find the fault.

## Comments

Good names come first. A comment is for what the code can't say: a reason, a trap, or a strange answer of the site.

- A comment has at most 2 lines of 120 characters. The header above a class may have 5.
- It says why, not what.
- No history, no names, no dates, no code in comments, no notes for later.

Weak: `// click the login button`. The code already says so.

Better, from `BrowserFactory`: `// The demo password is on public leak lists. Without this, the browser covers the page with a warning.` Without this comment, somebody would delete that line one day.

## Rules that the build checks

Run all of them with `.\mvnw.cmd verify`, or without the tests: `.\mvnw.cmd verify -DskipTests`. A broken rule stops the build.

| Rule | Checked by |
| --- | --- |
| The format of the code. Fix it with `.\mvnw.cmd spotless:apply` | Spotless |
| No line above 120 characters | Checkstyle |
| Comments: at most 2 lines, headers 5, no code in comments, no notes for later | Checkstyle |
| No `Thread.sleep`, no `printStackTrace`, no empty or too general `catch` | Checkstyle |
| Methods up to 30 lines, 5 parameters and 8 paths | Checkstyle |
| No unused imports or variables, no numbers without a name in the main code | Checkstyle |
| No compiler warnings | the compiler, with `-Xlint:all` |

The rules are in [`config/checkstyle.xml`](../config/checkstyle.xml). Try it: write a comment with three lines and run the check.
