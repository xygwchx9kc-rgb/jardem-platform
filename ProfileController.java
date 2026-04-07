package com.luuumic.jardem.user;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ProfileController {

    private final UserRepository userRepo;
    private final VolunteerProfileRepository volRepo;
    private final RecipientProfileRepository recRepo;

    public ProfileController(UserRepository userRepo,
                             VolunteerProfileRepository volRepo,
                             RecipientProfileRepository recRepo) {
        this.userRepo = userRepo;
        this.volRepo = volRepo;
        this.recRepo = recRepo;
    }

    @GetMapping("/profile/{id}")
    public Object getProfile(@PathVariable Long id) {
        User user = userRepo.findById(id).orElseThrow();

        if (user.getRole() == Role.VOLUNTEER) {
            VolunteerProfile vp = volRepo.findById(id).orElseThrow();
            return new VolunteerProfileResponse(user, vp);
        } else {
            RecipientProfile rp = recRepo.findById(id).orElseThrow();
            return new RecipientProfileResponse(user, rp);
        }
    }
}
