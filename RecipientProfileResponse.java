package com.luuumic.jardem.user;

public class RecipientProfileResponse {

    public Long id;
    public String fullName;
    public String city;
    public String district;
    public String needsNote;
    public boolean verified;

    public RecipientProfileResponse(User user, RecipientProfile profile) {
        this.id = user.getId();
        this.fullName = user.getFullName();
        this.city = user.getCity();
        this.district = profile.getDistrict();
        this.needsNote = profile.getNeedsNote();
        this.verified = profile.isVerified();
    }
}
