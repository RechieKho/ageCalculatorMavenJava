package com.richiekho.edu.ageProcess;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class ProcessorTest {
    
    @Test
    public void checkCorrectAge() {
        final int currentYear = LocalDate.now().getYear();
        final int yearOfBirth = 2000;
        final int age = currentYear - yearOfBirth;
        assertTrue(Processor.calculateAge(yearOfBirth) == age);
    }
}
