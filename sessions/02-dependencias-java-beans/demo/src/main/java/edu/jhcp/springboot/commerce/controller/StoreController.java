package edu.jhcp.springboot.commerce.controller;

import edu.jhcp.springboot.commerce.service.StoreService;
import edu.jhcp.springboot.commerce.service.WelcomeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController

public class StoreController {

    private final StoreService storeservice;


    public StoreController(StoreService storeservice) {
        this.storeservice = storeservice;
    }

    @GetMapping("/api/store")
    public Map<String, String> store() {
        return storeservice.getStore();
    }
}
