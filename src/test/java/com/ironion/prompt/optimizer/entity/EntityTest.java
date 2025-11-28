package com.ironion.prompt.optimizer.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MissingInformationTest {

    @Test
    void missingInformation_shouldSetAndGetFields() {
        // Given
        MissingInformation missingInformation = new MissingInformation();
        String question = "Test question";
        String answer = "Test answer";

        // When
        missingInformation.setQuestion(question);
        missingInformation.setAnswer(answer);

        // Then
        assertEquals(question, missingInformation.getQuestion());
        assertEquals(answer, missingInformation.getAnswer());
    }
}
