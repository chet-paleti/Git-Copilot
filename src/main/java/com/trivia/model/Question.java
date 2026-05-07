package com.trivia.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "questions")
public class Question {

    @Id
    private String id;
    
    private String categoryId;       // Reference to Category document
    
    private String question;
    
    private String[] answer;         // Array of 4 answer choices
    
    private int correctAnswer;       // Index of correct answer (0, 1, 2, or 3)

}
