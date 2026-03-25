package com.symbiosis;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.Alert;
import org.openqa.selenium.NoSuchElementException;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

import java.time.Duration;

/**
 * Selenium Automation Test Suite for Symbiosis Admission Registration Form
 * 
 * This test class contains comprehensive test cases for the admission form:
 * - Positive test: Fill all fields with valid data and submit
 * - Negative test: Submit with invalid email
 * - Negative test: Submit with mismatched passwords
 * 
 * Prerequisites:
 * - ChromeDriver or FirefoxDriver must be available
 * - WebDriverManager handles driver management automatically
 * - Form should be accessible at the specified URL
 * 
 * @author QA Team
 * @version 1.0
 */
public class TestForm {
    
    private WebDriver driver;
    private WebDriverWait wait;
    
    // Test data constants
    private static final String VALID_NAME = "John Doe";
    private static final String VALID_EMAIL = "john.doe@example.com";
    private static final String INVALID_EMAIL = "john.doeemail";
    private static final String VALID_PASSWORD = "SecurePass123";
    private static final String INVALID_PASSWORD = "Pass12";
    private static final String VALID_GENDER = "Male";
    private static final String VALID_COURSE = "BCA";
    
    // Locators for form elements
    private static final By NAME_INPUT = By.id("name");
    private static final By EMAIL_INPUT = By.id("email");
    private static final By PASSWORD_INPUT = By.id("password");
    private static final By CONFIRM_PASSWORD_INPUT = By.id("confirmPassword");
    private static final By MALE_CHECKBOX = By.id("male");
    private static final By FEMALE_CHECKBOX = By.id("female");
    private static final By OTHER_CHECKBOX = By.id("other");
    private static final By COURSE_SELECT = By.id("course");
    private static final By SUBMIT_BUTTON = By.id("submitBtn");
    private static final By RESET_BUTTON = By.id("resetBtn");
    private static final By SUCCESS_MESSAGE = By.id("successMessage");
    private static final By NAME_ERROR = By.id("nameError");
    private static final By EMAIL_ERROR = By.id("emailError");
    private static final By PASSWORD_ERROR = By.id("passwordError");
    private static final By CONFIRM_PASSWORD_ERROR = By.id("confirmPasswordError");
    private static final By GENDER_ERROR = By.id("genderError");
    private static final By COURSE_ERROR = By.id("courseError");
    
    /**
     * Setup method - Runs before each test
     * Initializes WebDriver and navigates to the form
     */
    @Before
    public void setUp() {
        // Setup ChromeDriver automatically using WebDriverManager
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        
        // Initialize WebDriverWait with 10 second timeout
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // Maximize browser window
        driver.manage().window().maximize();
        
        // Navigate to the form (update URL based on your setup)
        // For local testing: file:// protocol
        String formPath = "file:///" + System.getProperty("user.dir")
                .replace("\\", "/") + "/../../web/index.html";
        driver.navigate().to(formPath);
        
        System.out.println("✓ Browser opened and form loaded");
        System.out.println("  URL: " + driver.getCurrentUrl());
    }
    
    /**
     * Teardown method - Runs after each test
     * Closes the browser
     */
    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("✓ Browser closed\n");
        }
    }
    
    /**
     * TEST 1: Positive Test Case
     * Fill all fields with valid data and successfully submit the form
     */
    @Test
    public void testPositiveFormSubmission() {
        System.out.println("\n========================================");
        System.out.println("TEST 1: POSITIVE TEST - Valid Form Submission");
        System.out.println("========================================");
        
        try {
            // Step 1: Fill Name field
            WebElement nameField = driver.findElement(NAME_INPUT);
            nameField.clear();
            nameField.sendKeys(VALID_NAME);
            System.out.println("✓ Name entered: " + VALID_NAME);
            
            // Step 2: Fill Email field
            WebElement emailField = driver.findElement(EMAIL_INPUT);
            emailField.clear();
            emailField.sendKeys(VALID_EMAIL);
            System.out.println("✓ Email entered: " + VALID_EMAIL);
            
            // Step 3: Fill Password field
            WebElement passwordField = driver.findElement(PASSWORD_INPUT);
            passwordField.clear();
            passwordField.sendKeys(VALID_PASSWORD);
            System.out.println("✓ Password entered: " + VALID_PASSWORD);
            
            // Step 4: Fill Confirm Password field
            WebElement confirmPasswordField = driver.findElement(CONFIRM_PASSWORD_INPUT);
            confirmPasswordField.clear();
            confirmPasswordField.sendKeys(VALID_PASSWORD);
            System.out.println("✓ Confirm Password entered: " + VALID_PASSWORD);
            
            // Step 5: Select Gender
            WebElement genderCheckbox = driver.findElement(MALE_CHECKBOX);
            if (!genderCheckbox.isSelected()) {
                genderCheckbox.click();
            }
            System.out.println("✓ Gender selected: " + VALID_GENDER);
            
            // Step 6: Select Course
            WebElement courseDropdown = driver.findElement(COURSE_SELECT);
            Select select = new Select(courseDropdown);
            select.selectByValue(VALID_COURSE);
            System.out.println("✓ Course selected: " + VALID_COURSE);
            
            // Step 7: Verify no validation errors are shown
            assertFalse("Name error should not be visible", 
                    driver.findElement(NAME_ERROR).getAttribute("class").contains("show"));
            assertFalse("Email error should not be visible", 
                    driver.findElement(EMAIL_ERROR).getAttribute("class").contains("show"));
            System.out.println("✓ No validation errors displayed");
            
            // Step 8: Click Submit button
            WebElement submitButton = driver.findElement(SUBMIT_BUTTON);
            submitButton.click();
            System.out.println("✓ Submit button clicked");
            
            // Step 9: Wait for alert dialog and verify message
            Alert alert = wait.until(d -> {
                try {
                    return driver.switchTo().alert();
                } catch (Exception e) {
                    return null;
                }
            });
            
            String alertText = alert.getText();
            assertTrue("Alert should contain success message", 
                    alertText.contains("successfully") || alertText.contains(VALID_EMAIL));
            System.out.println("✓ Success alert displayed: " + alertText);
            
            // Accept the alert
            alert.accept();
            System.out.println("✓ Alert accepted");
            
            // Step 10: Verify success message is displayed on page
            WebElement successMsg = driver.findElement(SUCCESS_MESSAGE);
            String successClass = successMsg.getAttribute("class");
            assertTrue("Success message should be shown", 
                    successClass.contains("show"));
            System.out.println("✓ Success message visible on page");
            
            System.out.println("\n✓✓✓ TEST 1 PASSED ✓✓✓");
            System.out.println("Form submitted successfully with all valid data\n");
            
        } catch (Exception e) {
            System.out.println("\n✗✗✗ TEST 1 FAILED ✗✗✗");
            System.out.println("Error: " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * TEST 2: Negative Test Case - Invalid Email
     * Attempt to submit form with invalid email format
     */
    @Test
    public void testNegativeFormSubmissionInvalidEmail() {
        System.out.println("\n========================================");
        System.out.println("TEST 2: NEGATIVE TEST - Invalid Email");
        System.out.println("========================================");
        
        try {
            // Fill all fields with valid data
            fillFormValidData();
            
            // Step 1: Clear and enter invalid email
            WebElement emailField = driver.findElement(EMAIL_INPUT);
            emailField.clear();
            emailField.sendKeys(INVALID_EMAIL);
            System.out.println("✓ Invalid email entered: " + INVALID_EMAIL);
            
            // Step 2: Trigger blur event to validate
            emailField.sendKeys(" ");
            emailField.sendKeys("\u0008"); // Backspace
            Thread.sleep(500);
            
            // Step 3: Click Submit button
            WebElement submitButton = driver.findElement(SUBMIT_BUTTON);
            submitButton.click();
            System.out.println("✓ Submit button clicked");
            
            // Step 4: Verify email error message is displayed
            WebElement emailError = driver.findElement(EMAIL_ERROR);
            String errorClass = emailError.getAttribute("class");
            assertTrue("Email error message should be displayed", 
                    errorClass.contains("show"));
            String errorText = emailError.getText();
            System.out.println("✓ Email error message displayed: " + errorText);
            
            // Step 5: Verify no alert is shown (form not submitted)
            assertNoAlertPresent();
            System.out.println("✓ No success alert displayed (form not submitted)");
            
            System.out.println("\n✓✓✓ TEST 2 PASSED ✓✓✓");
            System.out.println("Form submission blocked with invalid email\n");
            
        } catch (Exception e) {
            System.out.println("\n✗✗✗ TEST 2 FAILED ✗✗✗");
            System.out.println("Error: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }
    
    /**
     * TEST 3: Negative Test Case - Mismatched Passwords
     * Attempt to submit form with password and confirm password mismatch
     */
    @Test
    public void testNegativeFormSubmissionMismatchedPassword() {
        System.out.println("\n========================================");
        System.out.println("TEST 3: NEGATIVE TEST - Mismatched Passwords");
        System.out.println("========================================");
        
        try {
            // Fill all fields with valid data initially
            fillFormValidData();
            
            // Step 1: Clear and enter mismatched confirm password
            WebElement confirmPasswordField = driver.findElement(CONFIRM_PASSWORD_INPUT);
            confirmPasswordField.clear();
            confirmPasswordField.sendKeys("DifferentPass123");
            System.out.println("✓ Password and Confirm Password mismatch set");
            System.out.println("  Password: " + VALID_PASSWORD);
            System.out.println("  Confirm Password: DifferentPass123");
            
            // Step 2: Trigger blur event to validate
            confirmPasswordField.sendKeys(" ");
            confirmPasswordField.sendKeys("\u0008"); // Backspace
            Thread.sleep(500);
            
            // Step 3: Click Submit button
            WebElement submitButton = driver.findElement(SUBMIT_BUTTON);
            submitButton.click();
            System.out.println("✓ Submit button clicked");
            
            // Step 4: Verify confirm password error message is displayed
            WebElement confirmPasswordError = driver.findElement(CONFIRM_PASSWORD_ERROR);
            String errorClass = confirmPasswordError.getAttribute("class");
            assertTrue("Confirm password error message should be displayed", 
                    errorClass.contains("show"));
            String errorText = confirmPasswordError.getText();
            System.out.println("✓ Confirm password error message: " + errorText);
            
            // Step 5: Verify no alert is shown (form not submitted)
            assertNoAlertPresent();
            System.out.println("✓ No success alert displayed (form not submitted)");
            
            System.out.println("\n✓✓✓ TEST 3 PASSED ✓✓✓");
            System.out.println("Form submission blocked with mismatched passwords\n");
            
        } catch (Exception e) {
            System.out.println("\n✗✗✗ TEST 3 FAILED ✗✗✗");
            System.out.println("Error: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }
    
    /**
     * Helper method: Fill form with all valid data
     */
    private void fillFormValidData() {
        // Fill Name
        WebElement nameField = driver.findElement(NAME_INPUT);
        nameField.clear();
        nameField.sendKeys(VALID_NAME);
        
        // Fill Email
        WebElement emailField = driver.findElement(EMAIL_INPUT);
        emailField.clear();
        emailField.sendKeys(VALID_EMAIL);
        
        // Fill Password
        WebElement passwordField = driver.findElement(PASSWORD_INPUT);
        passwordField.clear();
        passwordField.sendKeys(VALID_PASSWORD);
        
        // Fill Confirm Password
        WebElement confirmPasswordField = driver.findElement(CONFIRM_PASSWORD_INPUT);
        confirmPasswordField.clear();
        confirmPasswordField.sendKeys(VALID_PASSWORD);
        
        // Select Gender
        WebElement genderCheckbox = driver.findElement(MALE_CHECKBOX);
        if (!genderCheckbox.isSelected()) {
            genderCheckbox.click();
        }
        
        // Select Course
        WebElement courseDropdown = driver.findElement(COURSE_SELECT);
        Select select = new Select(courseDropdown);
        select.selectByValue(VALID_COURSE);
    }
    
    /**
     * Helper method: Assert no alert is present
     */
    private void assertNoAlertPresent() {
        try {
            driver.switchTo().alert();
            fail("Alert should not be present");
        } catch (Exception e) {
            // Expected - no alert should be present
        }
    }
    
    /**
     * TEST 4: Verify Reset Button Functionality (Optional)
     * Test that reset button clears all fields
     */
    @Test
    public void testResetButtonFunctionality() {
        System.out.println("\n========================================");
        System.out.println("TEST 4: Reset Button Functionality");
        System.out.println("========================================");
        
        try {
            // Fill form with data
            fillFormValidData();
            System.out.println("✓ Form filled with data");
            
            // Click Reset button
            WebElement resetButton = driver.findElement(RESET_BUTTON);
            resetButton.click();
            System.out.println("✓ Reset button clicked");
            
            // Verify all fields are cleared
            assertTrue("Name field should be empty", 
                    driver.findElement(NAME_INPUT).getAttribute("value").isEmpty());
            assertTrue("Email field should be empty", 
                    driver.findElement(EMAIL_INPUT).getAttribute("value").isEmpty());
            assertTrue("Password field should be empty", 
                    driver.findElement(PASSWORD_INPUT).getAttribute("value").isEmpty());
            assertTrue("Course should be reset", 
                    driver.findElement(COURSE_SELECT).getAttribute("value").isEmpty());
            
            System.out.println("✓ All fields cleared successfully");
            System.out.println("\n✓✓✓ TEST 4 PASSED ✓✓✓\n");
            
        } catch (Exception e) {
            System.out.println("\n✗✗✗ TEST 4 FAILED ✗✗✗");
            System.out.println("Error: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }
    
    /**
     * Main method for running tests directly (without Maven)
     * Usage: java -cp "selenium-jar-files/*" com.symbiosis.TestForm
     */
    public static void main(String[] args) {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║  SYMBIOSIS ADMISSION FORM - SELENIUM AUTOMATION TESTS      ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.println("\nNote: Run tests using Maven: mvn test");
        System.out.println("      Or use JUnit runner in your IDE");
    }
}
