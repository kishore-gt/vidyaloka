package com.vidyaloka.service;

import com.vidyaloka.model.Article;
import com.vidyaloka.model.Article.ArticleCategory;
import com.vidyaloka.repository.ArticleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ArticleService {

    @Autowired
    private ArticleRepository articleRepository;

    public List<Article> getAllArticles() {
        return articleRepository.findAllOrderByPublishedDateDesc();
    }

    public Optional<Article> getArticleById(Long id) {
        return articleRepository.findById(id);
    }

    public Article saveArticle(Article article) {
        return articleRepository.save(article);
    }

    public void deleteArticle(Long id) {
        articleRepository.deleteById(id);
    }

    public List<Article> getArticlesByCategory(ArticleCategory category) {
        return articleRepository.findByCategory(category);
    }

    public List<Article> getLiveArticles() {
        return articleRepository.findLiveArticles();
    }

    public List<Article> getLatestArticles() {
        return articleRepository.findTop10ByOrderByPublishedDateDesc();
    }

    public List<Article> searchArticles(String title) {
        return articleRepository.findByTitleContainingIgnoreCase(title);
    }

    public void incrementViewCount(Long id) {
        Optional<Article> articleOpt = articleRepository.findById(id);
        if (articleOpt.isPresent()) {
            Article article = articleOpt.get();
            article.setViewCount(article.getViewCount() + 1);
            articleRepository.save(article);
        }
    }

    /**
     * Get news and current affairs articles
     */
    public List<Article> getNewsAndCurrentAffairs() {
        return articleRepository.findAll().stream()
                .filter(a -> a.getCategory() == ArticleCategory.CURRENT_AFFAIRS ||
                           a.getCategory() == ArticleCategory.EDUCATION_NEWS ||
                           a.getCategory() == ArticleCategory.TECHNOLOGY_NEWS ||
                           a.getCategory() == ArticleCategory.EXAM_NEWS ||
                           a.getCategory() == ArticleCategory.ADMISSION_UPDATES ||
                           a.getCategory() == ArticleCategory.COLLEGE_NEWS)
                .sorted((a, b) -> b.getPublishedDate().compareTo(a.getPublishedDate()))
                .collect(java.util.stream.Collectors.toList());
    }

    /**
     * Get current affairs articles specifically
     */
    public List<Article> getCurrentAffairs() {
        return articleRepository.findByCategory(ArticleCategory.CURRENT_AFFAIRS);
    }

    /**
     * Get trending/popular articles (based on view count)
     */
    public List<Article> getTrendingArticles(int limit) {
        return articleRepository.findAll().stream()
                .filter(Article::getIsLive)
                .sorted((a, b) -> Integer.compare(
                        b.getViewCount() != null ? b.getViewCount() : 0,
                        a.getViewCount() != null ? a.getViewCount() : 0))
                .limit(limit)
                .collect(java.util.stream.Collectors.toList());
    }

    /**
     * Get articles filtered by field/category (MBA, Medical, Engineering, Design)
     */
    public List<Article> getArticlesByField(String field) {
        if (field == null || field.trim().isEmpty()) {
            return getAllArticles();
        }

        String fieldLower = field.toLowerCase().trim();
        List<String> keywords = new java.util.ArrayList<>();

        // Map field names to search keywords
        switch (fieldLower) {
            case "mba":
            case "business":
            case "management":
                keywords.add("mba");
                keywords.add("business");
                keywords.add("management");
                keywords.add("cat");
                keywords.add("iim");
                keywords.add("b-school");
                break;
            case "medical":
            case "medicine":
            case "health":
                keywords.add("medical");
                keywords.add("medicine");
                keywords.add("neet");
                keywords.add("aiims");
                keywords.add("mbbs");
                keywords.add("health");
                keywords.add("doctor");
                break;
            case "engineering":
            case "b.tech":
            case "btech":
            case "tech":
                keywords.add("engineering");
                keywords.add("b.tech");
                keywords.add("btech");
                keywords.add("jee");
                keywords.add("iit");
                keywords.add("nit");
                keywords.add("technical");
                break;
            case "design":
            case "fashion":
            case "art":
                keywords.add("design");
                keywords.add("fashion");
                keywords.add("nid");
                keywords.add("nift");
                keywords.add("art");
                keywords.add("creative");
                break;
            default:
                keywords.add(fieldLower);
        }

        // Search articles by keywords in title, content, or tags
        List<Article> allArticles = getAllArticles();
        return allArticles.stream()
                .filter(article -> {
                    String title = article.getTitle() != null ? article.getTitle().toLowerCase() : "";
                    String content = article.getContent() != null ? article.getContent().toLowerCase() : "";
                    String tags = article.getTags() != null ? article.getTags().toLowerCase() : "";
                    
                    String combined = title + " " + content + " " + tags;
                    
                    return keywords.stream().anyMatch(keyword -> combined.contains(keyword));
                })
                .collect(java.util.stream.Collectors.toList());
    }
}
