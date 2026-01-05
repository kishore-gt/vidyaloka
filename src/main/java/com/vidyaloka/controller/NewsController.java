package com.vidyaloka.controller;

import com.vidyaloka.model.Article;
import com.vidyaloka.model.Article.ArticleCategory;
import com.vidyaloka.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/news")
public class NewsController {

    @Autowired
    private ArticleService articleService;

    /**
     * Display news and current affairs page
     * Supports filtering by field (MBA, Medical, Engineering, Design) and category
     */
    @GetMapping
    public String news(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String field,
            @RequestParam(required = false) String search,
            Model model) {
        
        try {
            List<Article> articles;
            
            // Filter news and current affairs articles
            List<Article> allArticles;
            try {
                allArticles = articleService.getAllArticles();
                if (allArticles == null) {
                    allArticles = new java.util.ArrayList<>();
                }
            } catch (Exception e) {
                allArticles = new java.util.ArrayList<>();
            }
        
            if (search != null && !search.isEmpty()) {
                try {
                    var searchResults = articleService.searchArticles(search);
                    if (searchResults != null) {
                        articles = searchResults.stream()
                                .filter(a -> a != null && isNewsCategory(a.getCategory()))
                                .collect(Collectors.toList());
                    } else {
                        articles = new java.util.ArrayList<>();
                    }
                } catch (Exception e) {
                    articles = new java.util.ArrayList<>();
                }
            } else if (field != null && !field.isEmpty()) {
                // Filter by field (MBA, Medical, Engineering, Design)
                try {
                    var fieldArticles = articleService.getArticlesByField(field);
                    if (fieldArticles != null) {
                        articles = fieldArticles.stream()
                                .filter(a -> a != null && isNewsCategory(a.getCategory()))
                                .collect(Collectors.toList());
                    } else {
                        articles = new java.util.ArrayList<>();
                    }
                } catch (Exception e) {
                    articles = new java.util.ArrayList<>();
                }
            } else if (category != null && !category.isEmpty()) {
                try {
                    ArticleCategory articleCategory = ArticleCategory.valueOf(category.toUpperCase());
                    if (isNewsCategory(articleCategory)) {
                        var categoryArticles = articleService.getArticlesByCategory(articleCategory);
                        articles = categoryArticles != null ? categoryArticles : new java.util.ArrayList<>();
                    } else {
                        articles = allArticles.stream()
                                .filter(a -> a != null && isNewsCategory(a.getCategory()))
                                .collect(Collectors.toList());
                    }
                } catch (IllegalArgumentException e) {
                    articles = allArticles.stream()
                            .filter(a -> a != null && isNewsCategory(a.getCategory()))
                            .collect(Collectors.toList());
                } catch (Exception e) {
                    articles = new java.util.ArrayList<>();
                }
            } else {
                articles = allArticles.stream()
                        .filter(a -> a != null && isNewsCategory(a.getCategory()))
                        .collect(Collectors.toList());
            }

            model.addAttribute("articles", articles);
            model.addAttribute("selectedCategory", category);
            model.addAttribute("selectedField", field);
            model.addAttribute("searchQuery", search);
            model.addAttribute("categories", getNewsCategories());
            model.addAttribute("fields", getFieldCategories());
            
            // Get featured/trending articles
            List<Article> trendingArticles = articles.stream()
                    .filter(a -> a != null && a.getIsLive() != null && a.getIsLive())
                    .limit(5)
                    .collect(Collectors.toList());
            model.addAttribute("trendingArticles", trendingArticles);
            
            return "news";
        } catch (Exception e) {
            org.slf4j.LoggerFactory.getLogger(NewsController.class).error("Error loading news: {}", e.getMessage(), e);
            model.addAttribute("articles", new java.util.ArrayList<>());
            model.addAttribute("selectedCategory", category);
            model.addAttribute("selectedField", field);
            model.addAttribute("searchQuery", search);
            model.addAttribute("categories", getNewsCategories());
            model.addAttribute("fields", getFieldCategories());
            model.addAttribute("trendingArticles", new java.util.ArrayList<>());
            return "news";
        }
    }

    /**
     * Display current affairs specifically
     */
    @GetMapping("/current-affairs")
    public String currentAffairs(
            @RequestParam(required = false) String search,
            Model model) {
        
        List<Article> articles = articleService.getArticlesByCategory(ArticleCategory.CURRENT_AFFAIRS);
        
        if (search != null && !search.isEmpty()) {
            articles = articles.stream()
                    .filter(a -> a.getTitle().toLowerCase().contains(search.toLowerCase()) ||
                               (a.getContent() != null && a.getContent().toLowerCase().contains(search.toLowerCase())))
                    .collect(Collectors.toList());
        }

        model.addAttribute("articles", articles);
        model.addAttribute("searchQuery", search);
        model.addAttribute("categoryName", "Current Affairs");
        
        return "current-affairs";
    }

    /**
     * Display education news
     */
    @GetMapping("/education")
    public String educationNews(
            @RequestParam(required = false) String search,
            Model model) {
        
        List<Article> articles = articleService.getArticlesByCategory(ArticleCategory.EDUCATION_NEWS);
        
        if (search != null && !search.isEmpty()) {
            articles = articles.stream()
                    .filter(a -> a.getTitle().toLowerCase().contains(search.toLowerCase()))
                    .collect(Collectors.toList());
        }

        model.addAttribute("articles", articles);
        model.addAttribute("searchQuery", search);
        model.addAttribute("categoryName", "Education News");
        
        return "news";
    }

    /**
     * Article detail page
     */
    @GetMapping("/{id}")
    public String articleDetail(@PathVariable Long id, Model model) {
        articleService.incrementViewCount(id);
        return articleService.getArticleById(id)
                .map(article -> {
                    model.addAttribute("article", article);
                    
                    // Get related articles
                    List<Article> relatedArticles = articleService.getArticlesByCategory(article.getCategory())
                            .stream()
                            .filter(a -> !a.getId().equals(id))
                            .limit(5)
                            .collect(Collectors.toList());
                    model.addAttribute("relatedArticles", relatedArticles);
                    
                    return "news-detail";
                })
                .orElse("redirect:/news");
    }

    /**
     * REST API endpoint for news
     * Supports filtering by field (MBA, Medical, Engineering, Design) and category
     */
    @GetMapping("/api")
    @ResponseBody
    public List<Article> getNewsAPI(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String field) {
        
        List<Article> articles;
        
        if (field != null && !field.isEmpty()) {
            // Filter by field (MBA, Medical, Engineering, Design)
            articles = articleService.getArticlesByField(field).stream()
                    .filter(a -> isNewsCategory(a.getCategory()))
                    .collect(Collectors.toList());
        } else if (category != null && !category.isEmpty()) {
            try {
                ArticleCategory articleCategory = ArticleCategory.valueOf(category.toUpperCase());
                if (isNewsCategory(articleCategory)) {
                    articles = articleService.getArticlesByCategory(articleCategory);
                } else {
                    articles = articleService.getAllArticles().stream()
                            .filter(a -> isNewsCategory(a.getCategory()))
                            .collect(Collectors.toList());
                }
            } catch (IllegalArgumentException e) {
                articles = articleService.getAllArticles().stream()
                        .filter(a -> isNewsCategory(a.getCategory()))
                        .collect(Collectors.toList());
            }
        } else {
            articles = articleService.getAllArticles().stream()
                    .filter(a -> isNewsCategory(a.getCategory()))
                    .collect(Collectors.toList());
        }
        
        return articles;
    }

    /**
     * Check if category is news-related
     */
    private boolean isNewsCategory(ArticleCategory category) {
        return category == ArticleCategory.CURRENT_AFFAIRS ||
               category == ArticleCategory.EDUCATION_NEWS ||
               category == ArticleCategory.TECHNOLOGY_NEWS ||
               category == ArticleCategory.EXAM_NEWS ||
               category == ArticleCategory.ADMISSION_UPDATES ||
               category == ArticleCategory.COLLEGE_NEWS;
    }

    /**
     * Get list of news categories
     */
    private List<ArticleCategory> getNewsCategories() {
        return Arrays.asList(
                ArticleCategory.CURRENT_AFFAIRS,
                ArticleCategory.EDUCATION_NEWS,
                ArticleCategory.TECHNOLOGY_NEWS,
                ArticleCategory.EXAM_NEWS,
                ArticleCategory.ADMISSION_UPDATES,
                ArticleCategory.COLLEGE_NEWS
        );
    }

    /**
     * Get list of field categories for navigation
     */
    private List<String> getFieldCategories() {
        return Arrays.asList("MBA", "B.TECH", "MEDICAL", "DESIGN");
    }
}
