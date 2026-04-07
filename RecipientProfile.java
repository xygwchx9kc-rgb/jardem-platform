package com.luuumic.jardem.user;

import jakarta.persistence.*;

@Entity
@Table(name = "recipient_profiles")
public class RecipientProfile {

    @Id
    private Long id; // same as user id

    @OneToOne(optional = false)
    @MapsId
    @JoinColumn(name = "user_id")
    private User user;

    @Column(length = 120)
    private String district; // e.g., Almaly, Medeu, etc.

    @Column(length = 300)
    private String needsNote; // short note: "Need groceries", "Medicine", etc.

    @Column(nullable = false)
    private boolean verified = false; // later can be true after NGO/admin check

    // getters/setters
    public Long getId() { return id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public String getDistrict() { return district; }
    public void setDistrict(String district) { this.district = district; }
    public String getNeedsNote() { return needsNote; }
    public void setNeedsNote(String needsNote) { this.needsNote = needsNote; }
    public boolean isVerified() { return verified; }
    public void setVerified(boolean verified) { this.verified = verified; }
}