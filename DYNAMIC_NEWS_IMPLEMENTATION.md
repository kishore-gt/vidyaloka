# Dynamic News Based on Button Selection - Implementation

**Date**: December 2024  
**Status**: ✅ Implemented

---

## Overview

Implemented dynamic news filtering that automatically updates the news section when users click on category buttons (MBA, B.TECH, MEDICAL, DESIGN) in the navigation bar.

---

## Changes Made

### 1. **index.html - News Section** ✅

**Updated:**
- Added IDs to news section elements for dynamic updates:
  - `id="news-section"` - Main news container
  - `id="news-title"` - Title that changes based on category
  - `id="article-list"` - Container for article list
  - `id="news-loading"` - Loading indicator
  - `id="no-news"` - Empty state message
  - `id="news-view-all"` - View all link that updates based on category

**Features:**
- Loading spinner while fetching news
- Dynamic title updates (e.g., "MBA News", "B.TECH News", "MEDICAL News")
- Dynamic "View All" link that filters by category
- Empty state when no news is available

---

### 2. **index.html - JavaScript** ✅

**Added:**
- `loadNewsByField(field)` function that:
  - Shows loading indicator
  - Fetches news from `/news/api?field={fieldName}`
  - Updates news title dynamically
  - Renders articles in the news section
  - Handles errors gracefully

**Updated:**
- Category tab switching logic to call `loadNewsByField()` when tabs are clicked
- Maps category buttons to field names:
  - `mba` → `MBA`
  - `btech` / `engineering` → `B.TECH`
  - `medical` → `MEDICAL`
  - `design` → `DESIGN`

---

## How It Works

### User Flow:
1. **User clicks a category button** (e.g., "B.TECH", "MBA", "MEDICAL", "DESIGN")
2. **JavaScript intercepts the click** and prevents default navigation
3. **Category tab is activated** (visual feedback)
4. **`loadNewsByField()` is called** with the appropriate field name
5. **Loading indicator is shown** while fetching
6. **API request is made** to `/news/api?field={fieldName}`
7. **News section is updated** with filtered articles
8. **Title and "View All" link are updated** to match the selected category

### API Integration:
```javascript
fetch('/news/api?field=MBA')
  .then(response => response.json())
  .then(articles => {
    // Render articles dynamically
  });
```

---

## Category Mapping

| Button | Data Category | Field Name | API Call |
|--------|--------------|------------|----------|
| **MBA** | `mba` | `MBA` | `/news/api?field=MBA` |
| **B.TECH** | `btech` / `engineering` | `B.TECH` | `/news/api?field=B.TECH` |
| **MEDICAL** | `medical` | `MEDICAL` | `/news/api?field=MEDICAL` |
| **DESIGN** | `design` | `DESIGN` | `/news/api?field=DESIGN` |

---

## Features

✅ **Dynamic Updates**: News changes instantly when button is clicked  
✅ **No Page Reload**: Updates happen via AJAX without refreshing the page  
✅ **Loading Indicator**: Shows spinner while fetching news  
✅ **Error Handling**: Gracefully handles API errors  
✅ **Empty State**: Shows message when no news is available  
✅ **Dynamic Titles**: Title changes based on selected category  
✅ **Smart Links**: "View All" link updates to show filtered news page  

---

## Example Scenarios

### Scenario 1: User clicks "B.TECH"
1. Button becomes active (highlighted)
2. News section shows "Loading news..."
3. API call: `GET /news/api?field=B.TECH`
4. News section updates with B.TECH-related articles
5. Title changes to "B.TECH News"
6. "View All" link points to `/news?field=B.TECH`

### Scenario 2: User clicks "MBA"
1. Button becomes active
2. News section shows "Loading news..."
3. API call: `GET /news/api?field=MBA`
4. News section updates with MBA-related articles
5. Title changes to "MBA News"
6. "View All" link points to `/news?field=MBA`

### Scenario 3: User clicks "MEDICAL"
1. Button becomes active
2. News section shows "Loading news..."
3. API call: `GET /news/api?field=MEDICAL`
4. News section updates with Medical-related articles
5. Title changes to "MEDICAL News"
6. "View All" link points to `/news?field=MEDICAL`

---

## Technical Details

### JavaScript Function:
```javascript
function loadNewsByField(field) {
    // 1. Show loading indicator
    // 2. Map field to API field name
    // 3. Fetch news from API
    // 4. Render articles dynamically
    // 5. Update title and links
    // 6. Handle errors
}
```

### API Endpoint:
- **URL**: `/news/api?field={fieldName}`
- **Method**: GET
- **Response**: JSON array of Article objects
- **Fields Supported**: MBA, B.TECH, MEDICAL, DESIGN

### Article Rendering:
- Displays up to 4 articles
- Shows article image, title, category, author, and date
- Includes "LIVE" badge for live articles
- Links to full article page

---

## Testing

### Test Cases:
1. ✅ Click "MBA" button → Shows MBA news
2. ✅ Click "B.TECH" button → Shows B.TECH news
3. ✅ Click "MEDICAL" button → Shows Medical news
4. ✅ Click "DESIGN" button → Shows Design news
5. ✅ Loading indicator appears during fetch
6. ✅ Empty state shows when no news available
7. ✅ Error handling works when API fails
8. ✅ Title updates correctly for each category
9. ✅ "View All" link updates correctly

---

## Browser Compatibility

✅ Works in all modern browsers:
- Chrome/Edge (latest)
- Firefox (latest)
- Safari (latest)
- Mobile browsers

**Requirements:**
- JavaScript enabled
- Fetch API support (or polyfill)

---

## Summary

✅ **Dynamic news filtering is fully implemented!**

When users click on category buttons (MBA, B.TECH, MEDICAL, DESIGN):
- News section updates automatically
- No page reload required
- Loading indicator provides feedback
- Title and links update dynamically
- Error handling ensures smooth experience

The news section now provides a seamless, interactive experience that changes based on user selection!

