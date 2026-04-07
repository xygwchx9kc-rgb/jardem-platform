package com.luuumic.jardem.user;

public class VolunteerProfileResponse {
    public Long id;
    public String fullName;
    public String city;
    public int helpCount;
    public int points;
    public String rank;

    public VolunteerProfileResponse(User u, VolunteerProfile v) {
        this.id = u.getId();
        this.fullName = u.getFullName();
        this.city = u.getCity();
        this.helpCount = v.getHelpCount();
        this.points = v.getPoints();
        this.rank = v.getRankName();
    }
}
