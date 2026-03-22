package com.chaiyarin.solution_unit_test_course_2026.services;

import java.time.DayOfWeek;
import java.time.LocalDate;

import org.springframework.stereotype.Service;

@Service
public class DateUtilityService {

    public boolean isWeekend(LocalDate date) {
        // if (date == null) { // ยังไม่ต้องเขียนใน lesson 2
        //     throw new IllegalArgumentException("Date cannot be null");
        // }
        DayOfWeek day = date.getDayOfWeek();
        return day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY;
    }
}
