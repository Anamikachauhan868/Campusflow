package com.campusflow;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {
    @GetMapping({"/students", "/courses", "/enrollments"})
    public String page() {
        return "forward:/index.html";
    }
}
