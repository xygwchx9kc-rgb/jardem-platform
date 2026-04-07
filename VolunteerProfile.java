package com.luuumic.jardem.user;

import jakarta.persistence.*;

@Entity
@Table(name = "volunteer_profiles")
public class VolunteerProfile {

    @Id
    private Long id; // same as user id

    @OneToOne(optional = false)
    @MapsId
    @JoinColumn(name = "user_id")
    private User user;

    @Column(name = "help_count", nullable = false)
    private int helpCount = 0;

    @Column(nullable = false)
    private int points = 0;

    @Column(name = "rank_name", nullable = false, length = 50)
    private String rankName = "Newbie";

    @Column(name = "district", length = 120)   // ✅ NEW
    private String district;

    // ---------- getters & setters ----------
    public String getDistrict() { return district; }
    public void setDistrict(String district) { this.district = district; }

    public Long getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public int getHelpCount() {
        return helpCount;
    }

    public void setHelpCount(int helpCount) {
        this.helpCount = helpCount;
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    public String getRankName() {
        return rankName;
    }

    public void setRankName(String rankName) {
        this.rankName = rankName;
    }
}
