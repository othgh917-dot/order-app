# Testing and CI Report

> Complete the observation fields after running the tests yourself. Do not guess timings or invent GitHub links.

## 1. Defects found and fixes

- **Zero quantity:** The original service accepted quantity `0` because it checked only whether quantity was less than zero. The unit test `zeroQuantityIsRejectedWithoutCallingGateway` exposed the defect. The condition was corrected to reject values less than or equal to zero.
- **Discount boundary:** The original service applied the 10% discount when the subtotal was exactly `100`. The boundary unit test exposed the defect. The condition was corrected so the discount applies only when the subtotal is greater than `100`, as stated in the README.

## 2. Fastest and slowest feedback

- Unit test duration observed locally: **[write your measured time]**
- API test duration observed locally: **[write your measured time]**
- Fastest level: **[Unit or API, based on your measurements]**
- Slowest level: **[Unit or API, based on your measurements]**

## 3. Why API tests run after unit tests

The unit tests run first because they test the service logic directly and usually finish faster. The API job depends on the unit job, so API tests are skipped if unit tests fail. This avoids starting the application and spending extra time on API tests when a unit-level problem already exists.

## 4. Changes needed for CI

The workflow installs Java 25 and Node.js, installs the Playwright npm dependencies and Chromium, starts the Spring Boot application in the background, and waits for the application to respond on port `8080` before running the API tests. The Playwright configuration and Spring Boot application both use port `8080`.

## 5. Flaky or unexpected test

**[Describe a real unexpected failure you encountered, what caused it, and how you investigated or fixed it. If you did not encounter one, say so honestly.]**

## 6. Evidence and submission links

- Public repository: https://github.com/othgh917-dot/order-app
- Last green GitHub Actions run: **[paste the URL after a successful run]**
- Deliberate red run: **[paste the URL after the required deliberate-failure exercise]**
- Merged pull request: **[paste the URL after creating and merging the pull request]**
