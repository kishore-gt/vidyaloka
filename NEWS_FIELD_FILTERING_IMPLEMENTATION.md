# News Field-Based Filtering Implementation

**Date**: December 2024  
**Status**: ✅ Implemented

---

## Overview

Implemented field-based news filtering that allows news articles to change dynamically based on the selected navigation category (MBA, B.TECH, MEDICAL, DESIGN).

---

## Changes Made

### 1. **ArticleRepository.java** ✅

**Added:**
- New query method `findByKeyword()` to search articles by keyword in title, content, or tags

```java
@Query("SELECT a FROM Article a WHERE a.tags LIKE %:keyword% OR a.title LIKE %:keyword% OR a.content LIKE %:keyword%")
List<Article> findByKeyword(String keyword);
```

---

### 2. **ArticleService.java** ✅

**Added:**
- New method `getArticlesByField(String field)` that filters articles based on field/category

**Field Mapping:**
- **MBA**: Searches for "mba", "business", "management", "cat", "iim", "b-school"
- **Medical**: Searches for "medical", "medicine", "neet", "aiims", "mbbs", "health", "doctor"
- **Engineering/B.TECH**: Searches for "engineering", "b.tech", "btech", "jee", "iit", "nit", "technical"
- **Design**: Searches for "design", "fashion", "nid", "nift", "art", "creative"

**Implementation:**
- Searches in article title, content, and tags
- Case-insensitive matching
- Returns articles that contain any of the relevant keywords

---

### 3. **NewsController.java** ✅

**Updated:**
- Added `field` parameter to `news()` method
- Added `field` parameter to `getNewsAPI()` REST endpoint
- Added `getFieldCategories()` helper method
- Updated model to include `selectedField` and `fields` attributes

**URL Parameters:**
- `?field=MBA` - Shows MBA-related news
- `?field=MEDICAL` - Shows Medical-related news
- `?field=B.TECH` or `?field=ENGINEERING` - Shows Engineering-related news
- `?field=DESIGN` - Shows Design-related news
- `?category=EXAM_NEWS` - Shows exam news (existing functionality)
- `?search=keyword` - Search functionality (existing functionality)

**Priority:**
1. Search query (if provided)
2. Field filter (if provided)
3. Category filter (if provided)
4. All news articles (default)

---

## Usage Examples

### Frontend Integration

**Navigation Links:**
```html
<!-- MBA News -->
<a href="/news?field=MBA">MBA News</a>

<!-- Medical News -->
<a href="/news?field=MEDICAL">Medical News</a>

<!-- Engineering News -->
<a href="/news?field=B.TECH">B.TECH News</a>

<!-- Design News -->
<a href="/news?field=DESIGN">Design News</a>
```

**JavaScript/AJAX:**
```javascript
// Fetch news by field
fetch('/news/api?field=MBA')
  .then(response => response.json())
  .then(articles => {
    // Update news section with MBA articles
  });
```

**Thymeleaf Template:**
```html
<!-- Display field-filtered news -->
<div th:if="${selectedField}">
    <h2>News for: <span th:text="${selectedField}"></span></h2>
</div>

<!-- Field navigation -->
<div th:each="field : ${fields}">
    <a th:href="@{/news(field=${field})}" 
       th:text="${field}"
       th:class="${selectedField == field ? 'active' : ''}">
    </a>
</div>
```

---

## API Endpoints

### GET `/news`
**Parameters:**
- `field` (optional): Filter by field (MBA, MEDICAL, B.TECH, DESIGN)
- `category` (optional): Filter by article category
- `search` (optional): Search keyword

**Example:**
```
GET /news?field=MBA
GET /news?field=MEDICAL&category=EXAM_NEWS
GET /news?search=admission
```

### GET `/news/api`
**REST API endpoint for AJAX requests**

**Parameters:**
- `field` (optional): Filter by field
- `category` (optional): Filter by article category

**Response:** JSON array of Article objects

**Example:**
```
GET /news/api?field=MBA
```

---

## Field Keyword Mapping

| Field | Keywords Searched |
|-------|------------------|
| **MBA** | mba, business, management, cat, iim, b-school |
| **Medical** | medical, medicine, neet, aiims, mbbs, health, doctor |
| **Engineering/B.TECH** | engineering, b.tech, btech, jee, iit, nit, technical |
| **Design** | design, fashion, nid, nift, art, creative |

---

## How It Works

1. **User selects a category** (MBA, MEDICAL, B.TECH, DESIGN) from navigation
2. **URL parameter is set** (`?field=MBA`)
3. **NewsController receives the field parameter**
4. **ArticleService.getArticlesByField()** is called with the field name
5. **Articles are filtered** by searching for relevant keywords in:
   - Article title
   - Article content
   - Article tags
6. **Filtered articles are returned** and displayed

---

## Benefits

✅ **Dynamic Content**: News changes based on selected category  
✅ **Relevant Results**: Shows only articles related to the selected field  
✅ **Flexible Search**: Works with existing category and search filters  
✅ **REST API Support**: Can be used with AJAX for dynamic updates  
✅ **Backward Compatible**: Existing functionality (category, search) still works  

---

## Testing

### Test URLs:
1. **MBA News**: `http://localhost:8081/news?field=MBA`
2. **Medical News**: `http://localhost:8081/news?field=MEDICAL`
3. **Engineering News**: `http://localhost:8081/news?field=B.TECH`
4. **Design News**: `http://localhost:8081/news?field=DESIGN`
5. **Combined Filter**: `http://localhost:8081/news?field=MBA&category=EXAM_NEWS`

### API Testing:
```bash
curl "http://localhost:8081/news/api?field=MBA"
curl "http://localhost:8081/news/api?field=MEDICAL"
```

---

## Future Enhancements

1. **Add more field categories** (Law, Arts, Commerce, etc.)
2. **Improve keyword matching** with synonyms and related terms
3. **Add field-specific trending articles**
4. **Cache field-filtered results** for better performance
5. **Add field badges/tags** to articles for better categorization

---

## Summary

✅ News filtering by field (MBA, MEDICAL, B.TECH, DESIGN) is now fully implemented  
✅ Articles are dynamically filtered based on navigation selection  
✅ Both web and API endpoints support field filtering  
✅ Backward compatible with existing category and search functionality  

The news section will now automatically update when users select different categories from the navigation bar!

