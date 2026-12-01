package edu.jhcp.springboot.commerce.service;

import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ScheduleService {
    public Map<String, String> getSchedule(){
        return Map.of(
                "days","Lunes a viernes",
                "openingTime","08:00",
                "closingTime","18:00");
    }
}
