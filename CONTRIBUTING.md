# Contributing

Thank you for helping. Small pull requests are the easiest to review.

1. Fork this repository and clone your fork.
2. Create a branch: `git checkout -b my-change`
3. Make your change. For a new test, follow "Add your own test" in the [README](README.md).
4. Run all tests: `.\mvnw.cmd test` on Windows, `./mvnw test` on macOS and Linux. They must pass.
5. Commit with a short message that says what you did, for example `test: sort products from Z to A`.
6. Push your branch and open a pull request to `main`.

## Rules for tests

- A test must not need another test to run first.
- No `Thread.sleep`. The methods in `CommonActions` already wait for the page.
- Locators belong in the page classes (`PG_...`), checks belong in the test classes (`TC_...`).
- Test only [Sauce Demo](https://www.saucedemo.com), which is made for practice.
