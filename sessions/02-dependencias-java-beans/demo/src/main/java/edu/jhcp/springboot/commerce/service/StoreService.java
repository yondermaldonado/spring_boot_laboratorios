package edu.jhcp.springboot.commerce.service;

import org.springframework.stereotype.Service;

import java.util.Map;


@Service
public class StoreService {

    public Map<String, String> getStore(){
        return Map.of(
                "name", "Commerce API Store",
                "description", "Tienda de accesorios de tecnología",
                "city", "Bucaramanga"
        );
    };

}
