# Testing and CI Report

> Replace the bracketed notes with your own observations after running the tests.
> Do not submit invented execution times or links.

## 1. Defects found and fixes

- **Zero quantity defect:** `OrderService` originally rejected only quantities below zero, so a quantity of zero was accepted. The unit test `zeroQuantityIsRejectedWithoutCallingGateway` exposed it. I changed the condition from `quantity < 0` to `quantity <= 0`.
- **Discount boundary defect:** the original code applied the 10% discount when subtotal was exactly 100. The boundary unit test exposed it. I changed `subtotal >= 100` to `subtotal > 100`, matching the README business rule.

## 2. Fastest and slowest feedback

- Fastest test level: [write Unit or API and the time you observed]
- Slowest test level: [write Unit or API and the time you observed]

## 3. Why API tests run after unit tests

Unit tests run first because they are fast and isolate business logic. If they fail, the API job is skipped because it depends on `unit-tests`. This avoids spending time starting the backend and running slower API tests when a basic business-rule test is already failing.

## 4. Changes needed for CI

[Describe what you observed. Typical items to discuss: installing Java 25 and Node.js in the runner, installing Playwright Chromium, starting the backend as a background process, waiting until the home page responds, and using localhost:8080.]

## 5. Flaky or unexpected test

[Describe one real failure you observed, its cause, and how you fixed or investigated it. If you did not experience a flaky test, say so honestly.]

## 6. Evidence and submission links

- Public repository: [paste link]
- Last green GitHub Actions run: [paste link]
- Deliberate red run: [paste link]
- Merged pull request: [paste link]
