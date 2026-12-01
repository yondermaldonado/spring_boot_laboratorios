package edu.jhcp.springboot.commerce.controller;

import edu.jhcp.springboot.commerce.service.ScheduleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class ScheduleController {

    @Autowired
    private ScheduleService scheduleService;

    @GetMapping("/api/schedule")
    public Map<String, String> schedule(ScheduleService scheduleService){
        return scheduleService.getSchedule();
    }

}
