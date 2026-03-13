package com.revconnect.socialservice.util;

import com.revconnect.socialservice.model.User;
import com.revconnect.socialservice.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

public class AuthUtil {

    public static User getLoggedInUser(UserRepository userRepository) {
        String identifier = getLoggedInUsername();
        if (identifier == null) return null;
        return userRepository.findByUsername(identifier);
    }

    public static String getLoggedInUsername() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()
                || "anonymousUser".equals(auth.getPrincipal())) {
            return null;
        }
        return auth.getName();
    }
}
