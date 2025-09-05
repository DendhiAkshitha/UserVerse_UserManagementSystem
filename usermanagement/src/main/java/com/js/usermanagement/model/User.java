package com.js.usermanagement.model;

import java.time.OffsetDateTime;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "users", schema = "user_management")
public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "first_name", length = 50, nullable = false)
	private String firstName;
	
	@Column(name = "last_name", length = 50, nullable = false)
	private String lastName;
	
	@Column(length = 150, nullable = false, unique = true)
	private String email;
	
	@Column(length = 255, nullable = false)
	private String password;
	
	@Column(name = "phone_number", length = 20)
	private String phoneNumber;
	
	@Column(nullable = false)
	private Boolean status = true;
	
	@Column(name = "created_at", columnDefinition = "timestamp with time zone")
	private OffsetDateTime createdAt = OffsetDateTime.now();
	
	@Column(name = "updated_at", columnDefinition = "timestamp with time zone")
	private OffsetDateTime updatedAt = OffsetDateTime.now();
	
	//relationship with role
	@OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
	
	//avoids nullpointerException when adding roles
	private Set<UserRole> userRoles = new HashSet<>();
	
	//default constructor
	public User() {}
	
	//all-args constructor
	public User (Long id, String firstName, String lastName, String email, 
			String password, String phoneNumber, Boolean status, 
			OffsetDateTime createdAt, OffsetDateTime updatedAt ) {
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName; 
		this.email = email;
		this.password = password;
		this.phoneNumber = phoneNumber;
		this.status = status;
		this.createdAt = createdAt != null ? createdAt : OffsetDateTime.now();
		this.updatedAt = updatedAt != null ? updatedAt :OffsetDateTime.now();
	}
	
	//parameterized constructor
	public User(String firstName, String lastName, String email, 
			String password, String phoneNumber) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
		this.password = password;
		this.phoneNumber = phoneNumber;
		this.status = true;
		this.createdAt = OffsetDateTime.now();
		this.updatedAt = OffsetDateTime.now();
	}
	
	//creates a userRole object linking the user to a given role
	public void addRole(Role role) {
		UserRole ur = new UserRole(this, role);
		userRoles.add(ur);
		role.getUserRoles().add(ur);
	}
	
	//removes the userRole link from both user and role
	public void removeRole(Role role) {
		userRoles.removeIf(ur -> ur.getRole().equals(role) && ur.getUser().equals(this));
		
		role.getUserRoles().removeIf(ur -> ur.getUser().equals(this));
	}
	
	//getter and setter for Id
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	
	//getter and setter for FirstName
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	
	//getter and setter for LastName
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
		this.password= password;
	}
	
	//getter and setter for phoneNumber
	public String getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	
	//getter and setter for status
	public Boolean getStatus() {
		return status;
	}
	public void setStatus(Boolean status) {
		this.status = status;
	}
	
	//getter and setter for createdAt
	public OffsetDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(OffsetDateTime createdAt) {
		this.createdAt = createdAt;
	}
	
	//getter and setter for updatedAt
	public OffsetDateTime getUpdatedAt() {
		return updatedAt;
	}
	public void setUpdatedAt(OffsetDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}
	
	//getter and setter for Set<UserRole>
	public Set<UserRole> getUserRoles(){
		return userRoles;
	}
	public void setUserRoles(Set<UserRole> userRoles) {
		this.userRoles = userRoles;
	}
}
