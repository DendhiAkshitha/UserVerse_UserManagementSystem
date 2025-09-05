package com.js.usermanagement.model;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Embeddable;

@Embeddable
public class UserRoleId implements Serializable {
	private static final long serialVersionUID = 1L;
    private Long userId;
    private Long roleId;
 
    //default constructor
    public UserRoleId() {}
    
    //parameterized constructor
    public UserRoleId(Long userId, Long roleId) { 
    	this.userId = userId; 
    	this.roleId = roleId; 
    }
 
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof UserRoleId)) return false;
        UserRoleId that = (UserRoleId) o;
        return Objects.equals(userId, that.userId) && Objects.equals(roleId, that.roleId);
    }
    @Override
    public int hashCode() { 
    	return Objects.hash(userId, roleId); 
    }
    
    //getter and setter for UserId
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	
	//getter and setter for RoleId
	public Long getRoleId() {
		return roleId;
	}
	public void setRoleId(Long roleId) {
		this.roleId = roleId;
	}
 
    
}

 