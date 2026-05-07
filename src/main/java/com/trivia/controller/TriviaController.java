package com.trivia.controller;

import com.trivia.model.Category;
import com.trivia.model.Question;
import com.trivia.repository.CategoryRepository;
import com.trivia.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.Random;

@RestController
@RequestMapping("/api/trivia")
@CrossOrigin(origins = "*")
public class TriviaController {

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private QuestionRepository questionRepository;

    private Random random = new Random();

    // ============ Category Endpoints ============

    @GetMapping("/categories")
    public ResponseEntity<List<Category>> getAllCategories() {
        List<Category> categories = categoryRepository.findAll();
        return ResponseEntity.ok(categories);
    }

    @GetMapping("/categories/{id}")
    public ResponseEntity<Category> getCategoryById(@PathVariable String id) {
        Optional<Category> category = categoryRepository.findById(id);
        return category.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/categories")
    public ResponseEntity<Category> createCategory(@RequestBody Category category) {
        Category savedCategory = categoryRepository.save(category);
        return ResponseEntity.ok(savedCategory);
    }

    @PutMapping("/categories/{id}")
    public ResponseEntity<Category> updateCategory(@PathVariable String id, @RequestBody Category category) {
        if (!categoryRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        category.setId(id);
        Category updatedCategory = categoryRepository.save(category);
        return ResponseEntity.ok(updatedCategory);
    }

    @DeleteMapping("/categories/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable String id) {
        if (!categoryRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        categoryRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }

    // ============ Question Endpoints ============

    @GetMapping("/questions")
    public ResponseEntity<List<Question>> getAllQuestions() {
        List<Question> questions = questionRepository.findAll();
        return ResponseEntity.ok(questions);
    }

    @GetMapping("/questions/{id}")
    public ResponseEntity<Question> getQuestionById(@PathVariable String id) {
        Optional<Question> question = questionRepository.findById(id);
        return question.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/categories/{categoryId}/questions")
    public ResponseEntity<List<Question>> getQuestionsByCategory(@PathVariable String categoryId) {
        // Verify category exists
        if (!categoryRepository.existsById(categoryId)) {
            return ResponseEntity.notFound().build();
        }
        List<Question> questions = questionRepository.findByCategoryId(categoryId);
        return ResponseEntity.ok(questions);
    }

    @GetMapping("/categories/{categoryId}/random-question")
    public ResponseEntity<Question> getRandomQuestion(@PathVariable String categoryId) {
        // Verify category exists
        if (!categoryRepository.existsById(categoryId)) {
            return ResponseEntity.notFound().build();
        }

        List<Question> questions = questionRepository.findByCategoryId(categoryId);
        
        if (questions.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Question randomQuestion = questions.get(random.nextInt(questions.size()));
        return ResponseEntity.ok(randomQuestion);
    }

    @PostMapping("/questions")
    public ResponseEntity<Question> createQuestion(@RequestBody Question question) {
        // Verify category exists
        if (!categoryRepository.existsById(question.getCategoryId())) {
            return ResponseEntity.badRequest().build();
        }
        // Validate that answer array has exactly 4 elements
        if (question.getAnswer() == null || question.getAnswer().length != 4) {
            return ResponseEntity.badRequest().build();
        }
        // Validate that correct answer is a valid index (0-3)
        if (question.getCorrectAnswer() < 0 || question.getCorrectAnswer() > 3) {
            return ResponseEntity.badRequest().build();
        }
        Question savedQuestion = questionRepository.save(question);
        return ResponseEntity.ok(savedQuestion);
    }

    @PutMapping("/questions/{id}")
    public ResponseEntity<Question> updateQuestion(@PathVariable String id, @RequestBody Question question) {
        if (!questionRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        if (!categoryRepository.existsById(question.getCategoryId())) {
            return ResponseEntity.badRequest().build();
        }
        // Validate that answer array has exactly 4 elements
        if (question.getAnswer() == null || question.getAnswer().length != 4) {
            return ResponseEntity.badRequest().build();
        }
        // Validate that correct answer is a valid index (0-3)
        if (question.getCorrectAnswer() < 0 || question.getCorrectAnswer() > 3) {
            return ResponseEntity.badRequest().build();
        }
        question.setId(id);
        Question updatedQuestion = questionRepository.save(question);
        return ResponseEntity.ok(updatedQuestion);
    }

    @DeleteMapping("/questions/{id}")
    public ResponseEntity<Void> deleteQuestion(@PathVariable String id) {
        if (!questionRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        questionRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }

}
