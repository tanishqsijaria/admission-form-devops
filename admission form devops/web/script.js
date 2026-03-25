/**
 * Form Validation Script for Symbiosis Admission Registration Form
 * Handles client-side validation and form submission
 */

// Form Elements
const form = document.getElementById('registrationForm');
const nameInput = document.getElementById('name');
const emailInput = document.getElementById('email');
const passwordInput = document.getElementById('password');
const confirmPasswordInput = document.getElementById('confirmPassword');
const genderCheckboxes = document.querySelectorAll('input[name="gender"]');
const courseSelect = document.getElementById('course');
const submitBtn = document.getElementById('submitBtn');
const resetBtn = document.getElementById('resetBtn');
const successMessage = document.getElementById('successMessage');

// Error message elements
const errors = {
    name: document.getElementById('nameError'),
    email: document.getElementById('emailError'),
    password: document.getElementById('passwordError'),
    confirmPassword: document.getElementById('confirmPasswordError'),
    gender: document.getElementById('genderError'),
    course: document.getElementById('courseError')
};

/**
 * Validation Rules and Utility Functions
 */

// Email validation using regex pattern
const validateEmail = (email) => {
    const emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    return emailPattern.test(email.trim());
};

// Name validation - should not be empty and minimum 3 characters
const validateName = (name) => {
    return name.trim().length >= 3;
};

// Password validation - minimum 6 characters
const validatePassword = (password) => {
    return password.length >= 6;
};

// Confirm password validation - must match password
const validateConfirmPassword = (password, confirmPassword) => {
    return password === confirmPassword && confirmPassword.length >= 6;
};

// Gender validation - at least one checkbox must be selected
const validateGender = () => {
    return Array.from(genderCheckboxes).some(checkbox => checkbox.checked);
};

// Course validation - must select a course
const validateCourse = () => {
    return courseSelect.value !== '';
};

/**
 * Display/Hide Error Messages
 */

// Show error message for a specific field
const showError = (fieldName, message = null) => {
    const errorElement = errors[fieldName];
    if (errorElement) {
        if (message) {
            errorElement.textContent = message;
        }
        errorElement.classList.add('show');
    }
};

// Hide error message for a specific field
const hideError = (fieldName) => {
    const errorElement = errors[fieldName];
    if (errorElement) {
        errorElement.classList.remove('show');
    }
};

// Add visual indication to input field
const addErrorClass = (element) => {
    if (element) {
        element.classList.add('error');
        element.classList.remove('success');
    }
};

// Add success class to input field
const addSuccessClass = (element) => {
    if (element) {
        element.classList.add('success');
        element.classList.remove('error');
    }
};

/**
 * Individual Field Validation Functions
 */

// Validate name field
const validateNameField = () => {
    const value = nameInput.value.trim();
    
    if (value === '') {
        showError('name', 'Name is required');
        addErrorClass(nameInput);
        return false;
    } else if (value.length < 3) {
        showError('name', 'Name must be at least 3 characters');
        addErrorClass(nameInput);
        return false;
    } else if (!/^[a-zA-Z\s'-]+$/.test(value)) {
        showError('name', 'Name should contain only letters, spaces, hyphens, or apostrophes');
        addErrorClass(nameInput);
        return false;
    } else {
        hideError('name');
        addSuccessClass(nameInput);
        return true;
    }
};

// Validate email field
const validateEmailField = () => {
    const value = emailInput.value.trim();
    
    if (value === '') {
        showError('email', 'Email is required');
        addErrorClass(emailInput);
        return false;
    } else if (!validateEmail(value)) {
        showError('email', 'Please enter a valid email address (e.g., user@example.com)');
        addErrorClass(emailInput);
        return false;
    } else {
        hideError('email');
        addSuccessClass(emailInput);
        return true;
    }
};

// Validate password field
const validatePasswordField = () => {
    const value = passwordInput.value;
    
    if (value === '') {
        showError('password', 'Password is required');
        addErrorClass(passwordInput);
        return false;
    } else if (!validatePassword(value)) {
        showError('password', 'Password must be at least 6 characters');
        addErrorClass(passwordInput);
        return false;
    } else if (!/(?=.*[a-z])/.test(value)) {
        showError('password', 'Password should contain at least one lowercase letter');
        addErrorClass(passwordInput);
        return false;
    } else if (!/(?=.*[A-Z])/.test(value)) {
        showError('password', 'Password should contain at least one uppercase letter');
        addErrorClass(passwordInput);
        return false;
    } else if (!/(?=.*\d)/.test(value)) {
        showError('password', 'Password should contain at least one digit');
        addErrorClass(passwordInput);
        return false;
    } else {
        hideError('password');
        addSuccessClass(passwordInput);
        return true;
    }
};

// Validate confirm password field
const validateConfirmPasswordField = () => {
    const value = confirmPasswordInput.value;
    
    if (value === '') {
        showError('confirmPassword', 'Please confirm your password');
        addErrorClass(confirmPasswordInput);
        return false;
    } else if (!validateConfirmPassword(passwordInput.value, value)) {
        showError('confirmPassword', 'Passwords do not match');
        addErrorClass(confirmPasswordInput);
        return false;
    } else {
        hideError('confirmPassword');
        addSuccessClass(confirmPasswordInput);
        return true;
    }
};

// Validate gender selection
const validateGenderField = () => {
    if (!validateGender()) {
        showError('gender', 'Please select a gender');
        return false;
    } else {
        hideError('gender');
        return true;
    }
};

// Validate course selection
const validateCourseField = () => {
    if (!validateCourse()) {
        showError('course', 'Please select a course');
        addErrorClass(courseSelect);
        return false;
    } else {
        hideError('course');
        addSuccessClass(courseSelect);
        return true;
    }
};

/**
 * Main Validation Function
 */

// Validate entire form
const validateForm = () => {
    const isNameValid = validateNameField();
    const isEmailValid = validateEmailField();
    const isPasswordValid = validatePasswordField();
    const isConfirmPasswordValid = validateConfirmPasswordField();
    const isGenderValid = validateGenderField();
    const isCourseValid = validateCourseField();
    
    return isNameValid && isEmailValid && isPasswordValid && 
           isConfirmPasswordValid && isGenderValid && isCourseValid;
};

/**
 * Event Listeners for Real-time Validation
 */

// Name field - validate on blur
nameInput.addEventListener('blur', validateNameField);
nameInput.addEventListener('input', () => {
    if (nameInput.classList.contains('error')) {
        validateNameField();
    }
});

// Email field - validate on blur
emailInput.addEventListener('blur', validateEmailField);
emailInput.addEventListener('input', () => {
    if (emailInput.classList.contains('error')) {
        validateEmailField();
    }
});

// Password field - validate on blur
passwordInput.addEventListener('blur', validatePasswordField);
passwordInput.addEventListener('input', () => {
    if (passwordInput.classList.contains('error') || confirmPasswordInput.classList.contains('error')) {
        validatePasswordField();
        if (confirmPasswordInput.value) {
            validateConfirmPasswordField();
        }
    }
});

// Confirm password field - validate on blur
confirmPasswordInput.addEventListener('blur', validateConfirmPasswordField);
confirmPasswordInput.addEventListener('input', () => {
    if (confirmPasswordInput.classList.contains('error')) {
        validateConfirmPasswordField();
    }
});

// Gender checkboxes - validate on change
genderCheckboxes.forEach(checkbox => {
    checkbox.addEventListener('change', () => {
        if (errors.gender.classList.contains('show')) {
            validateGenderField();
        }
    });
});

// Course select - validate on change
courseSelect.addEventListener('change', () => {
    if (courseSelect.classList.contains('error')) {
        validateCourseField();
    }
});

/**
 * Form Submission Handler
 */

form.addEventListener('submit', (e) => {
    e.preventDefault();
    
    // Hide success message from previous submission
    successMessage.classList.remove('show');
    
    // Validate entire form
    if (validateForm()) {
        // Form is valid - collect data
        const selectedGender = Array.from(genderCheckboxes)
            .find(checkbox => checkbox.checked)
            .value;
        
        const formData = {
            name: nameInput.value.trim(),
            email: emailInput.value.trim(),
            password: passwordInput.value,
            gender: selectedGender,
            course: courseSelect.value
        };
        
        console.log('Form submitted successfully with data:', formData);
        
        // Display success message
        successMessage.classList.add('show');
        
        // Simulate server submission - you can replace this with actual API call
        submitBtn.disabled = true;
        submitBtn.textContent = 'Submitting...';
        
        // Simulate server delay
        setTimeout(() => {
            console.log('Form successfully submitted to server');
            
            // Show alert to user (for Selenium automation testing)
            alert('Registration submitted successfully! No: ' + formData.email);
            
            // Reset button states
            submitBtn.disabled = false;
            submitBtn.textContent = 'Submit';
            
            // Optional: Reset form after successful submission
            // form.reset();
            // clearAllErrors();
        }, 1000);
        
    } else {
        console.log('Form validation failed - Please check all fields');
        // Form validation failed - errors are displayed in their respective fields
    }
});

/**
 * Reset Button Handler
 */

resetBtn.addEventListener('click', () => {
    form.reset();
    clearAllErrors();
    successMessage.classList.remove('show');
});

/**
 * Clear All Errors Function
 */

const clearAllErrors = () => {
    // Clear all error messages
    Object.values(errors).forEach(errorElement => {
        errorElement.classList.remove('show');
    });
    
    // Clear all error classes from inputs
    nameInput.classList.remove('error', 'success');
    emailInput.classList.remove('error', 'success');
    passwordInput.classList.remove('error', 'success');
    confirmPasswordInput.classList.remove('error', 'success');
    courseSelect.classList.remove('error', 'success');
};

/**
 * Form Initialization
 */

// Initialize form on page load
document.addEventListener('DOMContentLoaded', () => {
    console.log('Symbiosis Admission Form initialized successfully');
    
    // You can add initialization code here if needed
    // For example: Load saved form data from localStorage
    // loadFormData();
});

/**
 * Optional: Save Form Data to localStorage
 */

const saveFormData = () => {
    const selectedGender = Array.from(genderCheckboxes)
        .find(checkbox => checkbox.checked);
    
    const data = {
        name: nameInput.value,
        email: emailInput.value,
        gender: selectedGender ? selectedGender.value : '',
        course: courseSelect.value
    };
    
    localStorage.setItem('admissionFormData', JSON.stringify(data));
};

const loadFormData = () => {
    const savedData = localStorage.getItem('admissionFormData');
    
    if (savedData) {
        const data = JSON.parse(savedData);
        nameInput.value = data.name || '';
        emailInput.value = data.email || '';
        courseSelect.value = data.course || '';
        
        if (data.gender) {
            const genderCheckbox = Array.from(genderCheckboxes)
                .find(checkbox => checkbox.value === data.gender);
            if (genderCheckbox) {
                genderCheckbox.checked = true;
            }
        }
    }
};

// Auto-save form data on input (optional)
form.addEventListener('input', saveFormData);
