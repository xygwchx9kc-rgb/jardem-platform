package com.luuumic.jardem.user;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;

@RestController
@RequestMapping("/api/recipient")
public class RecipientController {

    private final UserRepository userRepo;
    private final RecipientProfileRepository recRepo;

    public RecipientController(UserRepository userRepo, RecipientProfileRepository recRepo) {
        this.userRepo = userRepo;
        this.recRepo = recRepo;
    }

    @GetMapping("/{recipientId}/profile")
    public ResponseEntity<?> getRecipientProfile(@PathVariable Long recipientId) {

        User u = userRepo.findById(recipientId).orElse(null);
        if (u == null) return ResponseEntity.notFound().build();
        if (u.getRole() != Role.RECIPIENT) return ResponseEntity.badRequest().body("USER_IS_NOT_RECIPIENT");

        RecipientProfile rp = recRepo.findById(recipientId).orElse(null);
        if (rp == null) return ResponseEntity.badRequest().body("RECIPIENT_PROFILE_NOT_FOUND");

        return ResponseEntity.ok(new LinkedHashMap<String, Object>() {{
            put("id", u.getId());
            put("fullName", u.getFullName());
            put("city", u.getCity());
            put("district", rp.getDistrict());
            put("needsNote", rp.getNeedsNote());
            put("verified", rp.isVerified());
        }});
    }
}
