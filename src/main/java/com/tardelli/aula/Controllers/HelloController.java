/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ernakh.demo.Controllers;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 *
 * @author fabri
 */
@Controller
@RequestMapping("/hello")
public class HelloController {
    
    @GetMapping("/hello")
    @ResponseBody
    public String hello()
    {
            return "HELLO World!";
    }
    
    @GetMapping("/world")
    @ResponseBody
    public String world()
    {
            return "Hello WORLD!";
    }
    
    @PostMapping("/world/{valor}")
    @ResponseBody
    @ResponseStatus(HttpStatus.CREATED)
    public String retornaValor(@PathVariable String valor)
    {
        return valor;
    }
    
    @PostMapping("/hello/{valor1}")
    @ResponseBody
    @ResponseStatus(HttpStatus.CREATED)
    public int retornaSoma(@PathVariable int valor1, @RequestBody int valor2)
    {
        return valor1 + valor2;
    }
}
