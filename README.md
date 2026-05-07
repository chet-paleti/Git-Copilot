# Trivia App Backend

Spring Boot backend for the Trivia App using MongoDB as the data store.

## Prerequisites

- Java 17 or higher
- Maven 3.6.0 or higher
- MongoDB running locally on `mongodb://localhost:27017`

## Project Structure

```
trivia-backend/
├── src/
│   └── main/
│       ├── java/com/trivia/
│       │   ├── TriviaBackendApplication.java      # Main Spring Boot app
│       │   ├── controller/
│       │   │   └── TriviaController.java          # REST API endpoints
│       │   ├── model/
│       │   │   ├── Category.java                  # Category model
│       │   │   ├── Question.java                  # Question model
│       │   │   └── AnswerChoice.java              # Answer choice model
│       │   └── repository/
│       │       ├── CategoryRepository.java        # Category MongoDB repository
│       │       └── QuestionRepository.java        # Question MongoDB repository
│       └── resources/
│           └── application.properties             # App configuration
├── pom.xml                                        # Maven configuration
└── README.md                                      # This file
```

## Database Structure

### Collections

**categories** collection:
```json
{
  "_id": ObjectId,
  "name": "String"
}
```

**questions** collection:
```json
{
  "_id": ObjectId,
  "categoryId": "ObjectId (reference to category)",
  "question": "String",
  "answer": ["String", "String", "String", "String"],
  "correctAnswer": "int (0-3)"
}
```

## Building and Running

### Build the project:
```bash
mvn clean install
```

### Run the application:
```bash
mvn spring-boot:run
```

The server will start on `http://localhost:8081`

## API Endpoints

### Categories

**Get all categories:**
```
GET /api/trivia/categories
```

**Get a specific category by ID:**
```
GET /api/trivia/categories/{id}
```

**Create a new category:**
```
POST /api/trivia/categories
Content-Type: application/json

{
  "name": "Science"
}
```

**Update a category:**
```
PUT /api/trivia/categories/{id}
Content-Type: application/json

{
  "name": "Science"
}
```

**Delete a category:**
```
DELETE /api/trivia/categories/{id}
```

### Questions

**Get all questions:**
```
GET /api/trivia/questions
```

**Get a specific question by ID:**
```
GET /api/trivia/questions/{id}
```

**Get all questions for a category:**
```
GET /api/trivia/categories/{categoryId}/questions
```

**Get a random question from a category:**
```
GET /api/trivia/categories/{categoryId}/random-question
```

**Create a new question:**
```
POST /api/trivia/questions
Content-Type: application/json

{
  "categoryId": "category-id-here",
  "question": "What is the chemical symbol for water?",
  "answer": ["H2O", "O2", "CO2", "NaCl"],
  "correctAnswer": 0
}
```

**Update a question:**
```
PUT /api/trivia/questions/{id}
Content-Type: application/json
```

**Delete a question:**
```
DELETE /api/trivia/questions/{id}
```

## MongoDB Setup

If you don't have MongoDB running, start it with:
```bash
mongod
```

## Sample Data

Use MongoDB Compass, MongoDB Atlas, or the MongoDB shell to insert sample data:

```javascript
// First, create categories and get their IDs
db.categories.insertMany([
  { "name": "Science" },
  { "name": "History" },
  { "name": "Geography" }
])

// Get the inserted category IDs to use in questions
// For example, if Science category has ID: 507f1f77bcf86cd799439011

db.questions.insertMany([
  {
    "categoryId": ObjectId("507f1f77bcf86cd799439011"),  // Science ID
    "question": "What is the chemical symbol for water?",
    "answer": ["H2O", "O2", "CO2", "NaCl"],
    "correctAnswer": 0
  },
  {
    "categoryId": ObjectId("507f1f77bcf86cd799439011"),  // Science ID
    "question": "Which planet is known as the Red Planet?",
    "answer": ["Venus", "Mars", "Jupiter", "Mercury"],
    "correctAnswer": 1
  },
  {
    "categoryId": ObjectId("507f1f77bcf86cd799439012"),  // History ID
    "question": "Who was the first President of the United States?",
    "answer": ["Abraham Lincoln", "George Washington", "Thomas Jefferson", "John Adams"],
    "correctAnswer": 1
  },
  {
    "categoryId": ObjectId("507f1f77bcf86cd799439012"),  // History ID
    "question": "In which year did the Titanic sink?",
    "answer": ["1905", "1912", "1920", "1930"],
    "correctAnswer": 1
  },
  {
    "categoryId": ObjectId("507f1f77bcf86cd799439013"),  // Geography ID
    "question": "Which is the largest continent by area?",
    "answer": ["Africa", "Europe", "Asia", "North America"],
    "correctAnswer": 2
  },
  {
    "categoryId": ObjectId("507f1f77bcf86cd799439013"),  // Geography ID
    "question": "What is the capital of Australia?",
    "answer": ["Sydney", "Melbourne", "Canberra", "Brisbane"],
    "correctAnswer": 2
  }
])
```

## Notes

- Each question must reference a valid categoryId that exists in the categories collection
- Each answer choice must have an id (A, B, C, or D) and text
- The correctAnswerId must match one of the answer choice IDs
