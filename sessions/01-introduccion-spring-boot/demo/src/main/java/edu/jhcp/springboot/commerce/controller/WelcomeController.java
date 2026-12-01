package edu.jhcp.springboot.commerce.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

// @RestController: indica que esta clase atenderá solicitudes web y devolverá datos.
@RestController
public class WelcomeController {

    private static final Logger logger = LoggerFactory.getLogger(WelcomeController.class);
    // @GetMapping: relaciona una dirección HTTP GET con un método Java.
    @GetMapping("/api/welcome")
    public Map<String,String> welcome() {
        // Map<String, String>: representa los datos que Spring convertirá automáticamente en JSON
        // mediante su infraestructura web.
        System.out.println( "WelcomeController.welcome()");
        return Map.of("message", "Bienvenido a nuestra tienda",
            "application", "Commerce API",
            "status", "running");
    }

    @GetMapping("/api/store")
    public Map<String, String> store(){
        logger.info("Metodo store");
          return Map.of("name","Tienda Yonder"
          , "Descripcion","vendo algo"
          , "city", "Cucuta");

    }
    @GetMapping("/api/contact")
    public Map<String, String> contacto(){
        logger.info("Datos de contacto");
        return Map.of("email","yondermaldonado23@gmail.com"
                , "phone","3121254679"
                , "address", "cl. 10 #1-123");
    };
    @GetMapping("/api/schedule")
    public Map<String, String> schedule(){
        logger.info("Horarios de atención");
        return Map.of("days","lunes, martes, miercoles, jueves, viernes"
                , "openingTime","08:00"
                , "closingTime", "16:00");
    };
    @GetMapping("/api/product")
    public Map<String, Object> product (){
        logger.info("Producto destacado");
        return Map.of("id", 12
                , "name","Arroz"
                , "available", true);
    };
    @GetMapping("/api/catalog")
    public List<Map<String, Object>> catalog (){
        logger.info("Catálogo de productos");
        List<Map<String, Object>> hola = List.of(
                Map.of("id", 1, "name","Arroz", "available", true, "precio", 12),
                Map.of("id", 2, "name","Pan", "available", true, "precio", 13),
                Map.of("id", 3, "name","Cebolla", "available", true, "precio", 14));

        return hola;


    };
}
