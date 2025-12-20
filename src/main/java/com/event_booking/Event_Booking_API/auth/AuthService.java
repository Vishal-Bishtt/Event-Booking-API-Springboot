package com.event_booking.Event_Booking_API.auth;

import com.event_booking.Event_Booking_API.user.Role;
import com.event_booking.Event_Booking_API.user.User;
import com.event_booking.Event_Booking_API.user.UserRepository;
import lombok.Data;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Data
@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    //register
    public void register(String name, String email, String rawPassword){
        if(userRepository.findByEmail(email).isPresent()){
            throw new IllegalStateException("Email already registered");
        }
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPasswordHash(passwordEncoder.encode(rawPassword));
        user.setRole(Role.USER);
        user.setCreatedAt(LocalDateTime.now());
        userRepository.save(user);
    }
    //login
    public String login(String email, String rawPassword){
        User user = userRepository.findByEmail(email).orElseThrow(()-> new IllegalArgumentException("Invalid credentials"));
        if(!passwordEncoder.matches(rawPassword,user.getPasswordHash())){
            throw new IllegalArgumentException("Invalid credentials");
        }
        return jwtUtil.generateToken(
                user.getId(),
                user.getEmail(),
                user.getRole()
        );
    }
}
