package com.richiekho.edu.ageProcess;

import java.time.LocalDate;

public class Processor {
    public static int calculateAge(int pYearOfBirth) {
       return (LocalDate.now().getYear() - pYearOfBirth);
    }
}
