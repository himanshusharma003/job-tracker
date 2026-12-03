

package com.jobtracker.jobtracker;
import
org.springframework.web.bind.annotation
.GetMapping;
import 
org.springframework.web.bind.annotation.RestController;

@RestController 
public class JobTrackerController {
    @GetMapping("/hello")
    public String sayHello(){
        return "Hello! Welcome to Job Tracker.";
    }
    @GetMapping("/welcome")
    public WelcomeResponse welcome(){
        return new WelcomeResponse("Hello! Welcome to Job Tracker.",
                                   "Job Tracker"

        );
    }
    
}

