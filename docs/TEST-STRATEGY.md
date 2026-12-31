# Test strategy

## Who uses the shop

- **A new visitor** wants to log in without trouble.
- **A customer** wants to find a product, trust the price and get the order.
- **The next person on the same computer** must not see what the last one did.
- **The shop owner** wants every customer to be able to pay, with the right amount.

## Risks

We test what would hurt these people. Every test names its risk as a TestNG group, so `-Dgroups=R5-price` runs the tests of one risk.

| Risk | What could go wrong | How bad | Test class | Tests |
| --- | --- | --- | --- | --- |
| R1-login | A customer can't get in, or a wrong login gets in | High: no login, no sale | `LoginTest` | 6 |
| R2-privacy | Pages open without a login, or one customer sees the data of another | High: private data | `PrivacyTest` | 8 |
| R3-catalogue | Wrong price, wrong order or wrong picture in the list | Medium: the customer picks the wrong product | `CatalogueTest` | 7 |
| R4-cart | A product gets lost, or the wrong one is removed | High: the customer orders the wrong thing | `CartTest` | 5 |
| R5-price | The total or the tax is wrong | Very high: the customer pays the wrong amount | `PriceTest` | 4 |
| R6-order | An order can't be placed, or goes out without a name or an address | Very high: lost sale or lost parcel | `OrderTest` | 6 |
| R7-users | The shop works for most people but not for some | Medium: hard to notice, those customers just leave | `UsersTest` | 4 |

The total is 40. A row of a data table counts as one test.

## Techniques, with an example from this repo

- **Equivalence classes.** `LoginData.xlsx` has one row for each kind of wrong login: locked user, wrong password, unknown user, no user name, no password. A second wrong password would find nothing new.
- **Decision table.** `OrderTest.missingDetailStopsTheCheckout` leaves out one of the three details at a time, and each one must give its own message.
- **State changes.** The cart goes from empty to filled to empty. `CartTest` checks it after an add, a remove, a reload, and `OrderTest` after a cancel and an order.
- **An independent calculation.** `PriceRules` works out the tax and the total itself. If a test only added up numbers from the page, a wrong price on the page would pass.
- **A check on the whole list.** `CatalogueTest.productsAreSorted` checks the order and also that no product went missing.
- **Permissions.** `PrivacyTest.pageNeedsALogin` opens every page behind the login by its address.

## Test levels

These are all end-to-end tests in a browser, because we have only the public site. In your own shop, test the price rules and the messages in unit tests, which run in milliseconds, and keep only the main journeys for the browser.

Only `LoginTest` and one order journey use the login form. The others start with a session cookie. This saves time, and a broken login form shows up in 2 places and not in 40.

## What we don't test, and why

- **Payment and delivery:** the shop has none. The texts in the overview are fixed.
- **Speed under load:** Sauce Demo belongs to somebody else. Never send load to a site that isn't yours.
- **The look of the pages:** `visual_user` has layout faults. They need screenshot comparison, which is a different tool.
- **Accessibility:** worth adding, for example with [axe-core](https://github.com/dequelabs/axe-core-maven-html).
- **Safari and phones:** we run Chrome, and Edge and Firefox on request.

## Known issues

Sauce Demo has faults, most of them on purpose. The test says what should happen and has the mark `@KnownIssue`. While the fault is there, the test is reported as skipped. When the fault is fixed, the test fails and tells us to remove the mark. If the test breaks for another reason, such as a timeout, it fails as usual.

**KI-1: The next customer sees the cart of the last one.** `PrivacyTest.nextCustomerDoesNotSeeTheCart`
Log in as `standard_user`, add the backpack, log out, then log in as `visual_user`. Expected: an empty cart. Actual: the backpack is in the cart. The cart is stored in the browser and a logout doesn't clear it.

**KI-2: The item total is not always a price.** `PriceTest.itemTotalIsAPrice`
Order the Bike Light and the Fleece Jacket. Expected: `$59.98`. Actual: `$59.980000000000004`. The shop adds prices as floating point numbers.

**KI-3: An empty cart can be ordered.** `OrderTest.emptyCartCannotBeCheckedOut`
Open the empty cart. Expected: Checkout can't be pressed. Actual: it can, and the order goes through with a total of 0.

**KI-4: problem_user sees the same picture for every product.** `UsersTest.problemUserSeesTheRightPictures`
Expected: every product has its own picture. Actual: all six show the same wrong one.

**KI-5: error_user can't fill in the last name.** `UsersTest.errorUserCanFillInTheCheckout`
Expected: the field keeps what the customer types. Actual: it stays empty.

**KI-6: visual_user sees wrong prices.** `UsersTest.visualUserSeesTheRightPrices`
Expected: the backpack costs $29.99. Actual: every price in the list is a random number that changes with each visit.

**KI-7: The products page is slow for performance_glitch_user.** `UsersTest.slowUserSeesTheProductsInTime`
Expected: the products are there within 4 seconds. Actual: more than 5 seconds.

## When are we done

A change can be merged when `mvnw verify` passes: no failed test, no code rule broken, and every skipped test is a known issue from the list above. The same command runs on GitHub for each pull request.
