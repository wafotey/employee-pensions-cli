# Employee Pensions CLI

Java CLI application for managing Employees and Pension Plans per CS489 Lab2a requirements.

## Features
- Print all employees as JSON, including pension data if it exists, sorted by:
  - Yearly salary descending, then last name ascending.
- Print Quarterly Upcoming Enrollees report as JSON:
  - Employees not yet enrolled whose 3-year employment anniversary falls within the next quarter (inclusive).
  - Sorted by employment date descending.

## Build
Requires Java 17+. Build with Maven:

```bash
mvn -q -DskipTests package
```

This creates a fat jar at `target/employee-pensions-cli-1.0.0-shaded.jar`.

## Run
```bash
# List employees JSON
java -jar target/employee-pensions-cli-1.0.0-shaded.jar list-employees-json

# Upcoming enrollees JSON
java -jar target/employee-pensions-cli-1.0.0-shaded.jar upcoming-enrollees-json
```

## Data
In-memory data is defined in `DataStore` with the six employees from the lab handout.

## Screenshots
- Create a folder named `screenshots` in the project root and add PNG/JPG screenshots of:
  - Your IDE/editor with the project open
  - Successful `mvn package` build output
  - Output of both commands above
- Commit and push these images with your source code.

## CI/CD
A GitHub Actions workflow is included to build the project on each push and pull request.

## Notes
Only two entity classes represent the domain model: `Employee` and `PensionPlan`. Other classes are utility/infrastructure to meet CLI and data requirements.