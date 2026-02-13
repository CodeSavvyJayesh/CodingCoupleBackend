package com.example.backend.repository;

import com.example.backend.model.Preference;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PreferenceRepository extends JpaRepository {
   Preference findByUserID(Long userId);
}
