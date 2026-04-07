package com.luuumic.jardem.user;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VolunteerProfileRepository extends JpaRepository<VolunteerProfile, Long> {
    List<VolunteerProfile> findAllByOrderByPointsDesc();

}