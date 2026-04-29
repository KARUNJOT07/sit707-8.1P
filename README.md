## How to Run

1. Import as a Maven project in Eclipse
2. Run `MyServer.java` as a Java Application
3. Open `http://127.0.0.1:8080/login` in a browser
4. Login credentials: `ahsan` / `ahsan_pass`
5. Solve Q1 (e.g., 2 + 3 = 5), Q2 (e.g., 10 − 4 = 6), Q3 (e.g., 3 × 4 = 12)

## Running Tests

### Unit Tests (19 tests)
Right-click `TestMathQuestionService.java` → Run As → JUnit Test

### Functional Tests (8 tests, requires ChromeDriver)
1. Ensure `MyServer` is running
2. Right-click `TestFunctional.java` → Run As → JUnit Test

## Test Results

- **Unit tests:** 19/19 passing ✅
- **Functional tests:** 8/8 passing ✅

## Author

Karunjot — Deakin University, SIT707 Software Quality and Testing
EOF

git add README.md
git commit -m "Add README.md"
git push
