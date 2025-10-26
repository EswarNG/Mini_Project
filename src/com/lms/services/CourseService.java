package com.lms.services;

import com.lms.models.Course;
import com.lms.data.DataStore;
import com.lms.utils.ConsoleHelper;

public class CourseService {
    
    public static void listAllCourses() {
        ConsoleHelper.printHeader("ALL COURSES");
        if (DataStore.courses.isEmpty()) {
            ConsoleHelper.printInfo("No courses available.");
            return;
        }
        
        for (Course course : DataStore.courses.values()) {
            System.out.println("ID: " + course.getId() + " | Title: " + course.getTitle() + 
                             " | Students: " + course.getEnrolledStudents().size());
        }
    }
}