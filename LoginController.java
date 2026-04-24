package com.university.controller;

import com.university.dao.StudentDAO;
import com.university.model.Student;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpSession;

@Controller
public class LoginController {

    private StudentDAO studentDAO;

    public void setStudentDAO(StudentDAO studentDAO) {
        this.studentDAO = studentDAO;
    }

    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }

    @PostMapping("/login")
    public ModelAndView login(@RequestParam String email,
                              @RequestParam String password,
                              HttpSession session) {

        Student student = studentDAO.validateLogin(email, password);

        if (student != null) {
            session.setAttribute("student", student);
            return new ModelAndView("redirect:/courses");
        } else {
            ModelAndView mv = new ModelAndView("login");
            mv.addObject("error", "Invalid email or password");
            return mv;
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}