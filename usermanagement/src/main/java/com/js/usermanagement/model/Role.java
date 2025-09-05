package com.js.usermanagement.model;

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
@Table(name = "roles", schema = "user_management")
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
 
    @Column(name = "role_name", length = 50, nullable=false, unique = true)
    private String roleName;
 
    @Column(columnDefinition = "text")
    private String description;
 
    //relationship with users
    @OneToMany(mappedBy = "role", cascade = CascadeType.ALL, orphanRemoval = true)
    
    //avoids nullpointerException and represents all users assigned to this role
    private Set<UserRole> userRoles = new HashSet<>();
 
    //default constructor
    public Role() {}
    
    //parameterized constructor
    public Role(String roleName) { 
    	this.roleName = roleName;
    }
    
    //getter and setter for id
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	
	//getter and setter for roleName
	public String getRoleName() {
		return roleName;
	}
	public void setRoleName(String roleName) {
		this.roleName = roleName;
	}
	
	//getter and setter for description
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	
	//getter and setter for UserRole
	public Set<UserRole> getUserRoles() {
		return userRoles;
	}
	public void setUserRoles(Set<UserRole> userRoles) {
		this.userRoles = userRoles;
	}
    
    
}