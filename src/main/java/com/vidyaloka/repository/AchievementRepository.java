package com.vidyaloka.repository;

import com.vidyaloka.model.Achievement;
import com.vidyaloka.model.Achievement.AchievementCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AchievementRepository extends JpaRepository<Achievement, Long> {
    Optional<Achievement> findByAchievementCode(String code);
    List<Achievement> findByCategory(AchievementCategory category);
    List<Achievement> findAll();
}
