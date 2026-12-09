package com.becca.gymlog.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

 @RestController
public class OlaController {

     @GetMapping("/ola")
     public String ola(@RequestParam(defaultValue = "atleta") String nome){
         return "Olá, " + nome + "! Bem-vindo ao Gymlog.";
     }
}
