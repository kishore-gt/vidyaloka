# AI College Recommendations Implementation

## Overview
This document describes the implementation of AI-powered college recommendations for student accounts based on their qualifications and interests.

## Features Implemented

### 1. Enhanced Student Profile Model
- **Location**: `src/main/java/com/vidyaloka/model/StudentProfile.java`
- **New Fields Added**:
  - `interests` (TEXT): Comma-separated list of interests (e.g., "Engineering, AI, Robotics, Data Science")
  - `careerGoals` (TEXT): Career aspirations (e.g., "Software Engineer, Research, Entrepreneurship")
  - `skills` (TEXT): Comma-separated skills (e.g., "Programming, Mathematics, Leadership")

### 2. AI-Powered Recommendation Service
- **Location**: `src/main/java/com/vidyaloka/service/AICollegeRecommendationService.java`
- **Algorithms Used**:
  - **Multi-factor Scoring System**: Combines 7 weighted factors:
    1. Interest Match (30% weight) - Most important
    2. Qualification Match (20% weight)
    3. Career Goals Alignment (15% weight)
    4. Skills Match (10% weight)
    5. Location Preference (10% weight)
    6. Budget Compatibility (8% weight)
    7. Institution Rating & Reputation (7% weight)

- **Features**:
  - Extracts multiple interests from both `interestedField` and `interests` fields
  - Matches interests against institution names, course names, categories, and descriptions
  - Considers student's qualification percentage and matches with institution requirements
  - Aligns career goals with course offerings
  - Matches skills with relevant courses
  - Location-based filtering
  - Budget compatibility scoring
  - Ranking and reputation analysis
  - Generates human-readable reasoning for each recommendation

### 3. REST API Endpoints
- **Location**: `src/main/java/com/vidyaloka/controller/RecommendationController.java`

#### Available Endpoints:

1. **GET `/recommendations/api/ai`**
   - Get AI recommendations for authenticated student
   - Returns: JSON with recommendations, match scores, and reasoning

2. **GET `/recommendations/api/ai/{studentId}`**
   - Get AI recommendations for specific student ID
   - Returns: JSON with recommendations for the specified student

3. **POST `/recommendations/api/ai/custom`**
   - Get recommendations with custom profile data
   - Body: StudentProfile JSON
   - Returns: JSON with recommendations based on custom profile

4. **GET `/recommendations`**
   - Display recommendations page (Thymeleaf view)
   - Supports both authenticated and guest access

### 4. Student Dashboard Integration
- **Location**: `src/main/java/com/vidyaloka/controller/StudentDashboardController.java`
- **Features**:
  - Automatically loads AI recommendations when student accesses dashboard
  - Shows personalized recommendations based on student profile
  - Falls back to top-rated institutions if no profile exists
  - Displays match percentage and reasoning for each recommendation

## How It Works

### Recommendation Algorithm Flow:

1. **Profile Analysis**:
   - Extracts all interests from `interestedField` and `interests` fields
   - Parses qualification percentage, stream, exam scores
   - Extracts skills and career goals

2. **Institution Scoring**:
   - For each institution, calculates 7 separate scores
   - Combines scores with weighted averages
   - Normalizes final score (0.0 to 1.0)

3. **Interest Matching**:
   - Checks institution name, course names, course categories
   - Matches against course descriptions
   - Supports multiple interest matching

4. **Qualification Matching**:
   - Compares student percentage with institution rating
   - Matches stream/field with course categories
   - Validates exam scores against accepted exams

5. **Career & Skills Alignment**:
   - Matches career goals with course descriptions
   - Aligns skills with relevant course offerings

6. **Additional Factors**:
   - Location preference matching
   - Budget range compatibility
   - Ranking and reputation scores

7. **Result Generation**:
   - Sorts by score (highest first)
   - Limits to top 20 recommendations
   - Generates human-readable reasoning

## Usage Examples

### Example 1: Student Profile
```json
{
  "qualificationPercentage": 85.5,
  "qualificationName": "CBSE 12th",
  "streamOrField": "Science",
  "interestedField": "Engineering",
  "interests": "Computer Science, Artificial Intelligence, Robotics",
  "careerGoals": "Software Engineer, AI Researcher",
  "skills": "Programming, Mathematics, Problem Solving",
  "examScores": "JEE Main:4500",
  "preferredLocation": "Mumbai",
  "budgetRange": "500000-1000000"
}
```

### Example 2: API Request
```bash
GET /recommendations/api/ai
Authorization: Bearer <token>
```

### Example 3: Custom Profile Recommendation
```bash
POST /recommendations/api/ai/custom
Content-Type: application/json

{
  "interestedField": "Medical",
  "interests": "Medicine, Research, Healthcare",
  "qualificationPercentage": 92.0,
  "preferredLocation": "Delhi",
  "budgetRange": "Below 500000"
}
```

## Response Format

```json
{
  "success": true,
  "recommendations": [
    {
      "institution": {
        "id": 1,
        "name": "IIT Bombay",
        "location": "Mumbai, Maharashtra",
        "rating": 4.8,
        ...
      },
      "score": 0.87,
      "reasoning": "Matches your interest in Computer Science, High ratings match your strong academic profile",
      "matchPercentage": 87
    }
  ],
  "count": 15,
  "hasProfile": true
}
```

## Benefits

1. **Personalized Recommendations**: Based on individual student profile
2. **Multi-factor Analysis**: Considers qualifications, interests, skills, goals, location, and budget
3. **Transparent Reasoning**: Provides explanations for each recommendation
4. **Scalable**: Can handle large number of institutions and students
5. **Extensible**: Easy to add new factors or modify weights
6. **RESTful API**: Can be consumed by web, mobile, or other clients

## Future Enhancements

1. **Machine Learning Integration**: Train ML models on historical data
2. **Collaborative Filtering**: Learn from similar student profiles
3. **External AI APIs**: Integrate with OpenAI, Google AI for advanced recommendations
4. **Feedback Loop**: Learn from student interactions (views, applications, acceptances)
5. **Real-time Updates**: Update recommendations as student profile changes
6. **Comparison Features**: Side-by-side comparison of recommended colleges

## Testing

To test the implementation:
1. Create/update a student profile with interests, skills, and career goals
2. Access `/student/dashboard` to see personalized recommendations
3. Use REST API endpoints to get recommendations programmatically
4. Verify recommendations match student profile criteria

## Files Modified/Created

1. `src/main/java/com/vidyaloka/model/StudentProfile.java` - Enhanced with new fields
2. `src/main/java/com/vidyaloka/service/AICollegeRecommendationService.java` - New AI service
3. `src/main/java/com/vidyaloka/controller/RecommendationController.java` - Updated with AI endpoints
4. `src/main/java/com/vidyaloka/controller/StudentDashboardController.java` - Integrated recommendations
