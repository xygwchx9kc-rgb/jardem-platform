package com.luuumic.jardem.auth.dto;

public class NearestRecipientItem {
    public Long userId;
    public String fullName;
    public String city;
    public String district;
    public String needsNote;

    public NearestRecipientItem(Long userId, String fullName, String city, String district, String needsNote) {
        this.userId = userId;
        this.fullName = fullName;
        this.city = city;
        this.district = district;
        this.needsNote = needsNote;
    }
}
