package com.university.controller;

import com.university.dao.CourseDAO;
import com.university.model.Student;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpSession;

@Controller
public class CourseController {

    private CourseDAO courseDAO;

    public void setCourseDAO(CourseDAO courseDAO) {
        this.courseDAO = courseDAO;
    }

    @GetMapping("/courses")
    public ModelAndView showCourses(HttpSession session) {
        Student student = (Student) session.getAttribute("student");

        if (student == null) {
            return new ModelAndView("redirect:/login");
        }

        ModelAndView mv = new ModelAndView("courses");
        mv.addObject("courses", courseDAO.getAllCourses());
        return mv;
    }

    @PostMapping("/register/{courseId}")
    public ModelAndView registerCourse(@PathVariable int courseId,
                                       HttpSession session) {

        Student student = (Student) session.getAttribute("student");

        if (student == null) {
            return new ModelAndView("redirect:/login");
        }

        boolean result = courseDAO.registerCourse(student.getStudentId(), courseId);

        ModelAndView mv = new ModelAndView("success");

        if (result) {
            mv.addObject("message", "Course registered successfully!");
        } else {
            mv.addObject("message", "You have already registered for this course.");
        }

        return mv;
    }
}