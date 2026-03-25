# QUICK START GUIDE
# Symbiosis Admission Registration Form

## 5-Minute Quick Start

### Option A: Run Web Form Immediately (No Installation)

1. **Open File Explorer**
   - Navigate to: `web` folder
   - Double-click `index.html`
   - Form opens in default browser ✓

2. **Test the Form**
   - Fill all fields with test data
   - Click Submit button
   - See success alert ✓

---

### Option B: Run Selenium Tests (Requires Setup)

#### Prerequisites Check
```bash
# Open Command Prompt or Terminal

# Check Java (should show version 11+)
java -version

# Check Maven (should show version 3.6+)
mvn -version

# If either is missing, install from:
# - Java: https://www.oracle.com/java/technologies/downloads/
# - Maven: https://maven.apache.org/
```

#### Run Tests
```bash
# Open Command Prompt in project directory
# Navigate to: selenium-tests folder

cd selenium-tests

# Download dependencies and run tests
mvn test

# Wait for "BUILD SUCCESS" message ✓
```

---

## Detailed Setup Instructions

### STEP 1: Install Prerequisites (Windows)

#### Install Java JDK 11
1. Go to: https://www.oracle.com/java/technologies/downloads/
2. Download Java SE 11 (LTS) for Windows
3. Run installer and follow prompts
4. Add to PATH:
   - Right-click "This PC" → Properties
   - Click "Advanced system settings"
   - Click "Environment Variables"
   - Under "System variables", click "New"
   - Variable name: `JAVA_HOME`
   - Variable value: `C:\Program Files\Java\jdk-11` (or your installation path)
   - Click OK

#### Install Maven
1. Go to: https://maven.apache.org/download.cgi
2. Download "Binary zip archive"
3. Extract to: `C:\Program Files\Maven` (or your preferred location)
4. Add to PATH:
   - Right-click "This PC" → Properties
   - Click "Advanced system settings"
   - Click "Environment Variables"
   - Under "System variables", select "Path" and click "Edit"
   - Click "New"
   - Add: `C:\Program Files\Maven\bin`
   - Click OK

#### Verify Installation
```bash
# Close and reopen Command Prompt

java -version
# Should display: openjdk version "11.0.x" ...

mvn -version
# Should display: Apache Maven 3.x.x ...
```

---

### STEP 2: Prepare Web Files

1. Verify files exist:
   ```
   web/
   ├── index.html
   ├── styles.css
   └── script.js
   ```

2. Verify files are NOT empty (important!)
   - Right-click each file → Properties
   - Size should not be 0 bytes

3. Open `index.html` in browser to test form

---

### STEP 3: Prepare Test Files

1. Verify structure:
   ```
   selenium-tests/
   ├── pom.xml
   └── src/test/java/com/symbiosis/TestForm.java
   ```

2. **Important**: In `TestForm.java`, verify the file path:
   - Find this line: `String formPath = "file:///" + ...`
   - This should point to your `index.html` location
   - Default: Works relative to project structure

---

### STEP 4: Run Web Form

#### Method 1: Direct File Open (Simplest)
```
1. Open File Explorer
2. Navigate to: web folder
3. Double-click: index.html
4. Form opens in browser
5. Try filling and submitting
```

#### Method 2: Using Python Server (Recommended)
```bash
# Open Command Prompt

# Navigate to web folder
cd path\to\web

# Start server
python -m http.server 8000

# Open browser and go to:
# http://localhost:8000/index.html

# Stop server: Press Ctrl+C
```

#### Method 3: Using Node.js
```bash
# Open Command Prompt

# Install http-server (one time only)
npm install -g http-server

# Navigate to web folder
cd path\to\web

# Start server
http-server

# Open browser (usually: http://localhost:8080)
```

---

### STEP 5: Run Selenium Tests

#### From Command Prompt

```bash
# 1. Navigate to selenium-tests folder
cd path\to\selenium-tests

# 2. First run - Download all dependencies
mvn clean install

# WAIT - This may take 2-5 minutes first time
# Downloads: Selenium, Java libraries, Chrome driver, etc.
# Messages appear in console - don't interrupt

# When done, you'll see: BUILD SUCCESS

# 3. Run tests
mvn test

# WATCH - Browser opens automatically!
# You'll see:
# - Browser window opens
# - Form fills automatically
# - Success alert appears
# - Browser closes
# - Test results in console

# Expected output:
# ========================================
# TEST 1: POSITIVE TEST - Valid Form Submission
# ========================================
# ✓ Browser opened and form loaded
# ✓ Name entered: John Doe
# ✓ Email entered: john.doe@example.com
# ... more logs ...
# ✓✓✓ TEST 1 PASSED ✓✓✓
# ... more tests ...
# BUILD SUCCESS
```

#### View Detailed Results

```bash
# After running "mvn test", view reports:

# Windows Command Prompt
cd target\surefire-reports
dir

# Or open test report HTML:
# target\surefire-reports\index.html
```

---

## Form Testing - Manual Steps

### Valid Submission Test

```
1. Name: John Doe
2. Email: john.doe@example.com
3. Password: SecurePass123
4. Confirm Password: SecurePass123
5. Gender: Select "Male"
6. Course: Select "BCA"
7. Click "Submit"

Expected: Success alert with message
```

### Invalid Email Test

```
1. Fill all fields as above
2. Change email to: john.doe
3. Click "Submit"

Expected: Red error message under Email field
```

### Mismatched Password Test

```
1. Fill all fields as above
2. Change Confirm Password to: DifferentPass123
3. Click "Submit"

Expected: Red error message under Confirm Password field
```

---

## Troubleshooting

### Problem: "Command not found: java or mvn"
```
Solution:
1. Ensure Java and Maven are installed
2. Check PATH environment variables
3. Restart Command Prompt
4. Try again
```

### Problem: "WebDriver not found"
```
Solution:
1. Run: mvn clean
2. Run: mvn install
3. First run downloads drivers automatically
4. Try tests again
```

### Problem: "Form not loading in browser"
```
Solution:
1. Check file path is correct
2. Verify index.html exists and is not empty
3. Try opening with different browser
4. Check browser console (F12) for errors
```

### Problem: "Tests fail with timeout"
```
Solution:
1. Increase wait time in TestForm.java:
   Duration.ofSeconds(10) → Duration.ofSeconds(20)
2. Check if browser opens
3. Verify internet connection (for driver download)
```

### Problem: "Port 8000 already in use"
```
Solution:
# If running another server:
# Option 1: Use different port
python -m http.server 9000

# Option 2: Find and stop existing server
# Windows: netstat -ano | findstr :8000
# Then: taskkill /PID <number> /F
```

---

## File Directory Structure

```
admission form devops/
│
├── web/                          # Web application folder
│   ├── index.html                # Main form (open this!)
│   ├── styles.css                # Styling
│   └── script.js                 # Validation logic
│
├── selenium-tests/               # Test automation folder
│   ├── pom.xml                   # Maven configuration
│   ├── src/
│   │   └── test/java/
│   │       └── com/symbiosis/
│   │           └── TestForm.java # Test cases
│   │
│   └── target/                   # Created after: mvn install
│       ├── classes/              # Compiled Java files
│       └── surefire-reports/     # Test results
│
├── README.md                     # Complete documentation
├── .gitignore                    # Git ignore file
└── QUICKSTART.md                 # This file
```

---

## Form Features

✅ **Validation**
   - Name: Min 3 chars, letters only
   - Email: Valid format (user@domain.com)
   - Password: Min 6 chars, upper, lower, digit
   - Confirm Password: Must match
   - Gender: Must select one
   - Course: Must select one

✅ **User Experience**
   - Real-time error messages
   - Success message on submit
   - Field highlighting (red=error, green=success)
   - Responsive on mobile, tablet, desktop
   - Smooth animations

✅ **Testing**
   - Positive test: Valid data submission
   - Negative tests: Invalid data rejection
   - Reset button functionality test

---

## Test Cases Summary

| # | Test Name            | Purpose                    | Expected Result |
|---|----------------------|----------------------------|-----------------|
| 1 | Positive Submission  | Valid form submission      | Success alert   |
| 2 | Invalid Email        | Reject bad email format    | Error displayed |
| 3 | Mismatch Password    | Reject different passwords | Error displayed |
| 4 | Reset Button         | Clear all fields           | Form cleared    |

---

## Common Tasks

### How to: Open Form in Browser
```
Option 1: Double-click index.html
Option 2: Right-click → Open with → Browser
Option 3: Drag index.html to browser
Option 4: Browser → File → Open → Select index.html
```

### How to: Open Command Prompt
```
Windows:
1. Press: Windows + R
2. Type: cmd
3. Press: Enter

Or:
1. Search: "Command Prompt"
2. Click: Open
```

### How to: Check Installation
```bash
java -version     # Should show Java version
mvn -version      # Should show Maven version
npm -version      # Should show Node version (if installed)
```

### How to: Stop Running Tests
```bash
Ctrl + C          # In terminal/command prompt
```

### How to: View Form in Different Browsers
```
Chrome:   http://localhost:8000/index.html
Firefox:  http://localhost:8000/index.html
Safari:   http://localhost:8000/index.html
Edge:     http://localhost:8000/index.html
```

---

## Next Steps

1. ✓ Extract/download project
2. ✓ Install Java and Maven
3. ✓ Open index.html in browser
4. ✓ Test form manually
5. ✓ Run Selenium tests
6. ✓ View test results
7. → Customize for your needs

---

## Support

- **HTML/CSS Issues**: Open browser → F12 → Console
- **JavaScript Issues**: Browser F12 → Console tab
- **Maven Issues**: Ensure Java 11+ and Maven 3.6+
- **Selenium Issues**: Check WebDriver in target/drivers/

---

**Last Updated**: March 24, 2024
**Version**: 1.0.0
**Status**: Ready for Use ✓

---

## Need Help?

Refer to README.md for:
- Detailed installation steps
- Troubleshooting guide
- Form validation rules
- Browser compatibility
- Performance metrics
- Security considerations
