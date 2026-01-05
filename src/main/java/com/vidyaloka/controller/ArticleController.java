package com.vidyaloka.controller;

import com.vidyaloka.model.Article;
import com.vidyaloka.model.Article.ArticleCategory;
import com.vidyaloka.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/articles")
public class ArticleController {

    @Autowired
    private ArticleService articleService;

    @GetMapping
    public String listArticles(@RequestParam(required = false) String category, Model model) {
        try {
            List<Article> articles;

            if (category != null && !category.isEmpty()) {
                try {
                    ArticleCategory articleCategory = ArticleCategory.valueOf(category.toUpperCase());
                    articles = articleService.getArticlesByCategory(articleCategory);
                    if (articles == null) {
                        articles = new java.util.ArrayList<>();
                    }
                } catch (IllegalArgumentException e) {
                    articles = articleService.getAllArticles();
                    if (articles == null) {
                        articles = new java.util.ArrayList<>();
                    }
                } catch (Exception e) {
                    articles = new java.util.ArrayList<>();
                }
            } else {
                try {
                    articles = articleService.getAllArticles();
                    if (articles == null) {
                        articles = new java.util.ArrayList<>();
                    }
                } catch (Exception e) {
                    articles = new java.util.ArrayList<>();
                }
            }

            model.addAttribute("articles", articles);
            model.addAttribute("selectedCategory", category);
            model.addAttribute("categories", ArticleCategory.values());
            return "articles";
        } catch (Exception e) {
            org.slf4j.LoggerFactory.getLogger(ArticleController.class).error("Error loading articles: {}", e.getMessage(), e);
            model.addAttribute("articles", new java.util.ArrayList<>());
            model.addAttribute("selectedCategory", category);
            model.addAttribute("categories", ArticleCategory.values());
            return "articles";
        }
    }

    @GetMapping("/{id}")
    public String articleDetail(@PathVariable Long id, Model model) {
        try {
            try {
                articleService.incrementViewCount(id);
            } catch (Exception e) {
                // Ignore view count errors
            }
            return articleService.getArticleById(id)
                    .map(article -> {
                        model.addAttribute("article", article);
                        return "article-detail";
                    })
                    .orElse("redirect:/articles");
        } catch (Exception e) {
            org.slf4j.LoggerFactory.getLogger(ArticleController.class).error("Error loading article detail: {}", e.getMessage(), e);
            return "redirect:/articles";
        }
    }

    @GetMapping("/live")
    public String liveArticles(Model model) {
        try {
            List<Article> articles = articleService.getLiveArticles();
            model.addAttribute("articles", articles != null ? articles : new java.util.ArrayList<>());
            model.addAttribute("pageTitle", "Live Updates");
            return "articles";
        } catch (Exception e) {
            org.slf4j.LoggerFactory.getLogger(ArticleController.class).error("Error loading live articles: {}", e.getMessage(), e);
            model.addAttribute("articles", new java.util.ArrayList<>());
            model.addAttribute("pageTitle", "Live Updates");
            return "articles";
        }
    }
}
