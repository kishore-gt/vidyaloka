package com.vidyaloka.service;

import com.vidyaloka.model.Ranking;
import com.vidyaloka.model.Ranking.RankingCategory;
import com.vidyaloka.repository.RankingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RankingService {

    @Autowired
    private RankingRepository rankingRepository;

    public List<Ranking> getAllRankings() {
        return rankingRepository.findAll();
    }

    public Optional<Ranking> getRankingById(Long id) {
        return rankingRepository.findById(id);
    }

    public Ranking saveRanking(Ranking ranking) {
        return rankingRepository.save(ranking);
    }

    public void deleteRanking(Long id) {
        rankingRepository.deleteById(id);
    }

    public List<Ranking> getRankingsByYearAndCategory(Integer rankingYear, RankingCategory category) {
        return getRankingsByYearAndCategory(rankingYear, category, "asc");
    }

    public List<Ranking> getRankingsByYearAndCategory(Integer rankingYear, RankingCategory category, String sort) {
        if ("desc".equalsIgnoreCase(sort)) {
            return rankingRepository.findByRankingYearAndCategoryOrderByRankDesc(rankingYear, category);
        }
        return rankingRepository.findByRankingYearAndCategoryOrderByRankAsc(rankingYear, category);
    }

    public List<Ranking> getRankingsByInstitution(Long institutionId) {
        return rankingRepository.findByInstitutionId(institutionId);
    }

    public List<Ranking> getRankingsByAgency(String agency) {
        return rankingRepository.findByRankingAgency(agency);
    }
}
