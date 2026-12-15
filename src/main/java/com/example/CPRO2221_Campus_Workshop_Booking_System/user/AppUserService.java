package com.example.CPRO2221_Campus_Workshop_Booking_System.user;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AppUserService {
    private final AppUserRepository users;
    private final PasswordEncoder encoder;

    public AppUserService(AppUserRepository users, PasswordEncoder encoder) {
        this.users = users;
        this.encoder = encoder;
    }

    public boolean emailExists(String email) {
        return users.existsByEmailIgnoreCase(email);
    }

    public void register(String name, String email, String password) {
        String passwordHash = encoder.encode(password);
        users.save(new AppUser(name, email, passwordHash, Role.STUDENT));
    }
}
