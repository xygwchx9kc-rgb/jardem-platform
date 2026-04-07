package com.luuumic.jardem.user;

import com.luuumic.jardem.auth.dto.NearestRecipientItem;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/volunteer")
public class VolunteerController {

    private final UserRepository userRepo;
    private final VolunteerProfileRepository volRepo;
    private final RecipientProfileRepository recRepo;

    public VolunteerController(UserRepository userRepo,
                               VolunteerProfileRepository volRepo,
                               RecipientProfileRepository recRepo) {
        this.userRepo = userRepo;
        this.volRepo = volRepo;
        this.recRepo = recRepo;
    }

    // Simple JSON response for help action
    public record HelpResult(int helpCount, int points, String rankName) {}

    /**
     * GET /api/volunteer/{volunteerId}/nearest
     * Returns recipients whose district == volunteer.district
     */
    @GetMapping("/{volunteerId}/nearest")
    public ResponseEntity<?> getNearestRecipients(@PathVariable Long volunteerId) {

        User volunteerUser = userRepo.findById(volunteerId).orElse(null);
        if (volunteerUser == null) return ResponseEntity.notFound().build();

        if (volunteerUser.getRole() != Role.VOLUNTEER) {
            return ResponseEntity.badRequest().body("USER_IS_NOT_VOLUNTEER");
        }

        VolunteerProfile vp = volRepo.findById(volunteerId).orElse(null);
        if (vp == null) return ResponseEntity.badRequest().body("VOLUNTEER_PROFILE_NOT_FOUND");

        // You MUST have district field in VolunteerProfile + saved during registration
        String district = vp.getDistrict();
        if (district == null || district.isBlank()) {
            return ResponseEntity.badRequest().body("VOLUNTEER_DISTRICT_NOT_SET");
        }

        List<RecipientProfile> recipients = recRepo.findAllByDistrictIgnoreCase(district);

        List<NearestRecipientItem> result = recipients.stream()
                .map(rp -> {
                    User u = rp.getUser();
                    return new NearestRecipientItem(
                            u.getId(),
                            u.getFullName(),
                            u.getCity(),
                            rp.getDistrict(),
                            rp.getNeedsNote()
                    );
                })
                .toList();

        return ResponseEntity.ok(result);
    }

    /**
     * POST /api/volunteer/{volunteerId}/help/{recipientUserId}
     * +100 points, helpCount++, auto-rank update
     */
    @PostMapping("/{volunteerId}/help/{recipientUserId}")
    @Transactional
    public ResponseEntity<?> markHelped(@PathVariable Long volunteerId,
                                        @PathVariable Long recipientUserId) {

        User volunteerUser = userRepo.findById(volunteerId).orElse(null);
        if (volunteerUser == null) return ResponseEntity.notFound().build();

        if (volunteerUser.getRole() != Role.VOLUNTEER) {
            return ResponseEntity.badRequest().body("USER_IS_NOT_VOLUNTEER");
        }

        VolunteerProfile vp = volRepo.findById(volunteerId).orElse(null);
        if (vp == null) return ResponseEntity.badRequest().body("VOLUNTEER_PROFILE_NOT_FOUND");

        User recUser = userRepo.findById(recipientUserId).orElse(null);
        if (recUser == null) return ResponseEntity.badRequest().body("RECIPIENT_NOT_FOUND");

        if (recUser.getRole() != Role.RECIPIENT) {
            return ResponseEntity.badRequest().body("USER_IS_NOT_RECIPIENT");
        }

        // Update volunteer stats
        vp.setHelpCount(vp.getHelpCount() + 1);
        vp.setPoints(vp.getPoints() + 100);

        // Rank logic: Bronze < 500, Silver >= 500, Golden >= 1000
        vp.setRankName(calcRank(vp.getPoints()));

        volRepo.save(vp);

        return ResponseEntity.ok(new HelpResult(vp.getHelpCount(), vp.getPoints(), vp.getRankName()));
    }

    private String calcRank(int points) {
        if (points >= 1000) return "Golden";
        if (points >= 500) return "Silver";
        return "Bronze";
    }

    @GetMapping("/{volunteerId}/profile")
    public ResponseEntity<?> getVolunteerProfile(@PathVariable Long volunteerId) {
        User u = userRepo.findById(volunteerId).orElse(null);
        if (u == null) return ResponseEntity.notFound().build();
        if (u.getRole() != Role.VOLUNTEER) return ResponseEntity.badRequest().body("USER_IS_NOT_VOLUNTEER");

        VolunteerProfile vp = volRepo.findById(volunteerId).orElse(null);
        if (vp == null) return ResponseEntity.badRequest().body("VOLUNTEER_PROFILE_NOT_FOUND");

        return ResponseEntity.ok(new java.util.LinkedHashMap<String, Object>() {{
            put("id", u.getId());
            put("fullName", u.getFullName());
            put("city", u.getCity());
            put("district", vp.getDistrict());
            put("helpCount", vp.getHelpCount());
            put("points", vp.getPoints());
            put("rankName", vp.getRankName());
        }});
    }


    @GetMapping("/ranking")
    public ResponseEntity<?> getVolunteerRanking() {

        List<VolunteerProfile> profiles = volRepo.findAllByOrderByPointsDesc();

        List<?> result = profiles.stream().map(vp -> {
            User u = vp.getUser();
            return new java.util.LinkedHashMap<String, Object>() {{
                put("userId", u.getId());
                put("fullName", u.getFullName());
                put("city", u.getCity());
                put("points", vp.getPoints());
                put("rankName", vp.getRankName());
            }};
        }).toList();

        return ResponseEntity.ok(result);
    }

}
