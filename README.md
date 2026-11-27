# OrangeHRM Automation (Selenium + TestNG + POM)

## Run
    mvn clean test
    mvn test -Dbrowser=firefox -Dheadless=true     # overrides config.properties

## Allure report (commit `allure-report/`, never `allure-results/`)
    allure generate allure-results --clean -o allure-report
    allure open allure-report

## Layout
- `src/test/resources`: config.properties, testdata.json, testng.xml, log4j2.xml, allure.properties
- `base/`: DriverFactory (ThreadLocal<WebDriver>), BaseTest
- `pages/`: Page Objects (explicit waits only, no Thread.sleep)
- `listeners/`: RetryAnalyzer (2 retries), RetryListener, TestListener (logging + failure screenshot)
- `tests/`: Login, PIM, Admin, UI test classes (TC1-TC11)
- Logs: `logs/test.log`
