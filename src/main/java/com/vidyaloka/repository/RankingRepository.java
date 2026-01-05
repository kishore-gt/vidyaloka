package com.vidyaloka.repository;

import com.vidyaloka.model.Ranking;
import com.vidyaloka.model.Ranking.RankingCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RankingRepository extends JpaRepository<Ranking, Long> {

    List<Ranking> findByRankingYearAndCategory(Integer rankingYear, RankingCategory category);

    List<Ranking> findByRankingYearAndCategoryOrderByRankAsc(Integer rankingYear, RankingCategory category);

    List<Ranking> findByRankingYearAndCategoryOrderByRankDesc(Integer rankingYear, RankingCategory category);

    List<Ranking> findByInstitutionId(Long institutionId);

    List<Ranking> findByRankingAgency(String rankingAgency);
}
