package com.js.usermanagement.service;
 
import com.js.usermanagement.dto.UserRequest;
import com.js.usermanagement.dto.UserResponse;
import com.js.usermanagement.exception.ResourceNotFoundException;
import com.js.usermanagement.mapper.UserMapper;
import com.js.usermanagement.model.Role;
import com.js.usermanagement.model.User;
import com.js.usermanagement.model.UserRole;
import com.js.usermanagement.repository.RoleRepository;
import com.js.usermanagement.repository.UserRepository;
import org.springframework.stereotype.Service;

 
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
 
@Service
public class UserServiceImpl implements UserService {
 
    private final UserRepository userRepo;
    private final RoleRepository roleRepo;
 
    public UserServiceImpl(UserRepository userRepo, RoleRepository roleRepo) {
        this.userRepo = userRepo;
        this.roleRepo = roleRepo;
    }
 
    @Override
    public UserResponse createUser(UserRequest request) {
        if (userRepo.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email already in use");
        }
 
        // Build user (password kept as-is for now — not for production)
        User user = new User();
        UserMapper.updateUserFromRequest(request, user, request.getPassword());
        user.setStatus(Boolean.TRUE);
 
      
 
        // Assign roles if provided
        if (request.getRoles() != null && !request.getRoles().isEmpty()) {
            Set<Role> roles = request.getRoles().stream()
                    .map(name -> roleRepo.findByRoleName(name)
                            .orElseThrow(() -> new ResourceNotFoundException("Role not found: " + name)))
                    .collect(Collectors.toSet());

 
            for (Role r : roles) {
                // Use constructor that sets the embedded id correctly
                UserRole ur = new UserRole(user, r);
                user.getUserRoles().add(ur);
                r.getUserRoles().add(ur);
            }
            user = userRepo.save(user);
        }
 
        return UserMapper.toResponse(user);
    }
 
    @Override
    public UserResponse getUserById(Long id) {
        User u = userRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return UserMapper.toResponse(u);
    }
 
    @Override
    public List<UserResponse> getAllUsers() {
        return userRepo.findAll()
                .stream()
                .map(UserMapper::toResponse)
                .collect(Collectors.toList());
    }
 
    @Override
    public UserResponse updateUser(Long id, UserRequest request) {
        User user = userRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
 
        // Only overwrite password if a new one is sent; pass null to keep existing
        String newPassword = (request.getPassword() == null || request.getPassword().isBlank())
                ? null
                : request.getPassword();
 
        UserMapper.updateUserFromRequest(request, user, newPassword);
 
        // Update roles if roles field is present (null means ignore)
        if (request.getRoles() != null) {
            // Clear existing (orphanRemoval on the entity will handle delete of join rows)
            user.getUserRoles().clear();
 
            if (!request.getRoles().isEmpty()) {
                Set<Role> roles = request.getRoles().stream()
                        .map(name -> roleRepo.findByRoleName(name)
                                .orElseThrow(() -> new ResourceNotFoundException("Role not found: " + name)))
                        .collect(Collectors.toSet());
 
                for (Role r : roles) {
                    UserRole ur = new UserRole(user, r);
                    user.getUserRoles().add(ur);
                    r.getUserRoles().add(ur);
                }
            }
        }
 
        user = userRepo.save(user);
        return UserMapper.toResponse(user);
    }
 
    @Override
    public void deleteUser(Long id) {
        if (!userRepo.existsById(id)) {
            throw new ResourceNotFoundException("User not found");
        }
        userRepo.deleteById(id);
    }
}
 