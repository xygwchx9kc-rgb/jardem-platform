package com.luuumic.jardem.user;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RecipientProfileRepository extends JpaRepository<RecipientProfile, Long> {

    List<RecipientProfile> findAllByDistrictIgnoreCase(String district);
}