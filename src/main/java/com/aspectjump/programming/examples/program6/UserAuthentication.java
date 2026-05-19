package com.aspectjump.programming.examples.program6;

import com.aspectjump.programming.examples.program6.good.User;
import com.aspectjump.programming.examples.program6.good.UserDTO;
import com.aspectjump.programming.examples.program6.good.ValidationException;

//Example demonstrating the three laws of readable code
public class UserAuthentication {

	private UserRepository userRepository;
	private AuthorizationService authService;
	private AuditLogger auditLogger;

	// 1. Avoiding Deep Nesting - Before
	public void processUserLoginBadExample(String username, String password) {
		if (username != null && !username.isEmpty()) {
			if (password != null && !password.isEmpty()) {
				User user = userRepository.findByUsername(username);
				if (user != null) {
					if (user.validatePassword(password)) {
						if (user.isActive()) {
							// Deeply nested login logic
							performLogin(user);
						}
					}
				}
			}
		}
	}

	private void performLogin(User user) {
		// Login implementation
	}


	// 2. Eliminating Code Duplication
	// Before: Duplicate validation logic spread across multiple methods
	public void registerUser(UserDTO userDTO) {
		// Duplicate validation logic
		if (userDTO.getEmail() == null || !userDTO.getEmail().contains("@")) {
			throw new ValidationException("Invalid email");
		}
		// More duplicate validation...
	}

	public void updateUser(UserDTO userDTO) {
		// Same validation logic duplicated
		if (userDTO.getEmail() == null || !userDTO.getEmail().contains("@")) {
			throw new ValidationException("Invalid email");
		}
		// More duplicate validation...
	}




}





