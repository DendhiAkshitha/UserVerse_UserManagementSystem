package com.js.usermanagement.dto;

import java.util.Set;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UserRequest {
	
	@NotBlank(message = "First name is required")
	@Size(min = 4, max = 50, message = "First name must be 6-50 characters")
    private String firstName;
    
	@NotBlank(message = "Last name is required")
	@Size(min = 4, max = 50, message = "Last name must be 6-50 characters")
    private String lastName;
    
    @NotBlank(message = "Email is required") 
    @Email 
    @Size(max=150, message = "Email must be in the format ex:adc@gmail.com")
    private String email;
    
    @NotBlank 
    @Size(min=8, max=255, message = "Password must be 8-255 characters ")
    private String password;
    
    private String phoneNumber;
    
    private Set<String> roles;
    
    //getter and setter for firstName
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	//getter and setter for lastName
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	//getter and setter for email
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}

	//getter and setter for password
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}

	//getter and setter for phoneNumber
	public String getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	//getter and setter for roles
	public Set<String> getRoles() {
		return roles;
	}
	public void setRoles(Set<String> roles) {
		this.roles = roles;
	} 
    
}
 