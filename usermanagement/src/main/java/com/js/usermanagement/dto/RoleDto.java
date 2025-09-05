package com.js.usermanagement.dto;

public class RoleDto {
	
	private Long id;
	private String roleName;
	private String description;
	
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
	
	

}
