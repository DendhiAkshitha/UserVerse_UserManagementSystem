package com.js.usermanagement.mapper;
 
import com.js.usermanagement.dto.UserRequest;
import com.js.usermanagement.dto.UserResponse;
import com.js.usermanagement.model.User;
 
import java.util.stream.Collectors;
 
public class UserMapper { 
    public static UserResponse 
    toResponse(User u) {
        if (u == null) return null;
        UserResponse r = new UserResponse();
        r.setId(u.getId());
        r.setFirstName(u.getFirstName());
        r.setLastName(u.getLastName());
        r.setEmail(u.getEmail());
        r.setPhoneNumber(u.getPhoneNumber());
        r.setStatus(u.getStatus());
        r.setCreatedAt(u.getCreatedAt());
        r.setUpdatedAt(u.getUpdatedAt());
        r.setRoles(
            u.getUserRoles().stream()
                .map(ur -> ur.getRole().getRoleName())
                .collect(Collectors.toSet())
        );
        return r;
    }
 
    public static void updateUserFromRequest(UserRequest req, User user, String hashedPassword) {
        user.setFirstName(req.getFirstName());
        user.setLastName(req.getLastName());
        user.setEmail(req.getEmail());
        if (hashedPassword != null) user.setPassword(hashedPassword);
        user.setPhoneNumber(req.getPhoneNumber());
        user.setUpdatedAt(java.time.OffsetDateTime.now());
    }
}
 