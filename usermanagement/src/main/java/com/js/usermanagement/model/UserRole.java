package com.js.usermanagement.model;

import java.time.OffsetDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;

@Entity
@Table(name = "user_roles", schema = "user_management")
public class UserRole {
    @EmbeddedId
    private UserRoleId id = new UserRoleId();
 
    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("userId")
    private User user;
 
    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("roleId")
    private Role role;
 
    @Column(name = "assigned_at", columnDefinition = "timestamp with time zone")
    private OffsetDateTime assignedAt = OffsetDateTime.now();
 
    //default constructor
    public UserRole() {}
    
    //parameterized constructor
    public UserRole(User user, Role role) {
        this.user = user;
        this.role = role;
        this.id = new UserRoleId(user.getId(), role.getId());
    }

    //getter and setter for UserRoleId
	public UserRoleId getId() {
		return id;
	}
	public void setId(UserRoleId id) {
		this.id = id;
	}

	//getter and setter for user
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}

	//getter and setter for role
	public Role getRole() {
		return role;
	}
	public void setRole(Role role) {
		this.role = role;
	}

	//getter and setter for assignedAt
	public OffsetDateTime getAssignedAt() {
		return assignedAt;
	}
	public void setAssignedAt(OffsetDateTime assignedAt) {
		this.assignedAt = assignedAt;
	}
 
}

