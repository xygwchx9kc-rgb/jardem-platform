package com.luuumic.jardem.auth;

import com.luuumic.jardem.auth.dto.*;
import com.luuumic.jardem.user.*;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository userRepo;
    private final VolunteerProfileRepository volRepo;
    private final RecipientProfileRepository recRepo;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UserRepository userRepo,
                          VolunteerProfileRepository volRepo,
                          RecipientProfileRepository recRepo,
                          PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.volRepo = volRepo;
        this.recRepo = recRepo;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/register/volunteer")
    public ResponseEntity<?> registerVolunteer(@Valid @RequestBody RegisterRequest req) {
        String email = req.email.toLowerCase().trim();
        if (userRepo.existsByEmail(email)) {
            return ResponseEntity.badRequest().body("EMAIL_ALREADY_EXISTS");
        }

        User u = new User();
        u.setFullName(req.fullName);
        u.setEmail(email);
        u.setPasswordHash(passwordEncoder.encode(req.password));
        u.setCity(req.city);
        u.setRole(Role.VOLUNTEER);
        u = userRepo.save(u);

        VolunteerProfile vp = new VolunteerProfile();
        vp.setUser(u);
        vp.setHelpCount(0);
        vp.setPoints(0);
        vp.setRankName("Newbie");
        vp.setDistrict(req.district);
        volRepo.save(vp);

        return ResponseEntity.ok(new AuthResponse(u.getId(), u.getRole().name()));
    }

    @PostMapping("/register/recipient")
    public ResponseEntity<?> registerRecipient(@Valid @RequestBody RegisterRequest req) {
        String email = req.email.toLowerCase().trim();
        if (userRepo.existsByEmail(email)) {
            return ResponseEntity.badRequest().body("EMAIL_ALREADY_EXISTS");
        }

        User u = new User();
        u.setFullName(req.fullName);
        u.setEmail(email);
        u.setPasswordHash(passwordEncoder.encode(req.password));
        u.setCity(req.city);
        u.setRole(Role.RECIPIENT);
        u = userRepo.save(u);

        RecipientProfile rp = new RecipientProfile();
        rp.setUser(u);
        rp.setDistrict(req.district);
        rp.setNeedsNote(req.needsNote);
        rp.setVerified(false);
        recRepo.save(rp);

        return ResponseEntity.ok(new AuthResponse(u.getId(), u.getRole().name()));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest req) {
        User u = userRepo.findByEmail(req.email.toLowerCase().trim())
                .orElse(null);

        if (u == null) return ResponseEntity.status(401).body("INVALID_CREDENTIALS");

        if (!passwordEncoder.matches(req.password, u.getPasswordHash())) {
            return ResponseEntity.status(401).body("INVALID_CREDENTIALS");
        }

        // For now: return id + role. Later we’ll add real sessions/JWT.
        return ResponseEntity.ok(new AuthResponse(u.getId(), u.getRole().name()));
    }
}