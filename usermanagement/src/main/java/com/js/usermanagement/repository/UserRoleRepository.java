package com.js.usermanagement.repository;
 
import com.js.usermanagement.model.UserRole;
import com.js.usermanagement.model.UserRoleId;
import org.springframework.data.jpa.repository.JpaRepository;
 
public interface UserRoleRepository extends JpaRepository<UserRole, UserRoleId> {
}