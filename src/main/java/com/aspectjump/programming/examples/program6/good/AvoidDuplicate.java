package com.aspectjump.programming.examples.program6.good;

import com.aspectjump.programming.examples.program6.UserRepository;

public class AvoidDuplicate {
	
	private UserRepository userRepository;
	
	// 1. Avoiding Deep Nesting - After
		public void processUserLogin(String username, String password) {
			// Early returns for invalid inputs
			if (!isValidInput(username, password)) {
				return;
			}

			User user = userRepository.findByUsername(username);
			if (user == null || !user.isActive()) {
				return;
			}

			if (!user.validatePassword(password)) {
				return;
			}

			performLogin(user);
		}
		
		private void performLogin(User user) {
			// Login implementation
		}
	
	// After: Extracted common validation
	private void validateUserDTO(UserDTO userDTO) {
		validateEmail(userDTO.getEmail());
		validateUsername(userDTO.getUsername());
		validatePassword(userDTO.getPassword());
	}

	public void registerUser(UserDTO userDTO) {
		validateUserDTO(userDTO);
		// Registration specific logic
	}

	public void updateUser(UserDTO userDTO) {
		validateUserDTO(userDTO);
		// Update specific logic
	}

	private void validateEmail(String email) {
		if (email == null || !email.contains("@")) {
			throw new ValidationException("Invalid email format");
		}
	}

	private void validateUsername(String username) {
		if (!isValidString(username)) {
			throw new ValidationException("Username cannot be empty");
		}
	}

	private void validatePassword(String password) {
		if (!isValidString(password) || password.length() < 8) {
			throw new ValidationException("Password must be at least 8 characters");
		}
	}
	
	// 3. Using Meaningful Names
	// Before: Poor naming
	public boolean chk(String str) {
		return str != null && str.length() > 0;
	}

	// After: Clear, descriptive naming
	public boolean isValidString(String input) {
		return input != null && !input.trim().isEmpty();
	}

	// Helper methods with clear, descriptive names
	private boolean isValidInput(String username, String password) {
		return isValidString(username) && isValidString(password);
	}
}
