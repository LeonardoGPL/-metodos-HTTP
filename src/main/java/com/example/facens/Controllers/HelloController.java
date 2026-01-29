/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.facens.Controllers;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author leogo
 */
@Controller
@RequestMapping("/hello")
public class HelloController {
    //@GetMapping("/teste")
    @GetMapping("/hello")
    @ResponseBody
   // public String meuEndPoint()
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
     public String retornaValor(@PathVariable String valor){
         return valor;
     }
     
     @PostMapping("/hello/{valor1}")
     @ResponseBody
     @ResponseStatus(HttpStatus.CREATED)
     public int retornaSoma(@PathVariable int valor1, @RequestBody int valor2)
     {
         return valor1 + valor2;
     }
     
     //Exercicio 1 - Hello Nome
   @GetMapping("/hello/{nome}")
     @ResponseBody
     public String olaNome(@PathVariable String nome){
         return "Olá,"+ nome +"!";
     }
   
     @GetMapping("/calc")
     @ResponseBody
     public String calcSoma(@RequestParam int a, @RequestParam int b)
     {
         int resultado = a + b;
         return "Resultado:" + resultado;
     }
     
    @GetMapping("/convert")
    @ResponseBody
    public String converter(@RequestParam double valor, @RequestParam String de, @RequestParam String para) {
        
        String unD = de.toUpperCase();
        String unP = para.toUpperCase();
        if (!valido(unD) || !valido(unP)){
            return "Erro: Unidade somente em C, F ou K";
        }
        double result;
        
        if (unD.equals(unP)){
            result = valor;
        }else if (unD.equals("C")){
            if (unP.equals("F")) result = (valor * 9/5) + 32; //C to F
            else result = valor + 273.15; //F to C
        }else if (unD.equals("F")){
            if (unP.equals("C")) result = (valor - 32) * 5/9; //F to C
            else result = (valor-32) * 5/9 + 273.15; //F to K
        }else {
            if (unP.equals("C")) result = valor - 273.15; //K to C
            else result = (valor-273.15) * 9/5 + 32; //K to F
        }
        
        return "Resultado" + result;
    }
    public boolean valido(String un){
        return un.equals("C") || un.equals("F") || un.equals("K");
    }
     
    /**
     @GetMapping("/convert/{valor}/{de}/{para}")
    @ResponseBody
    public double converter(@PathVariable double valor, @PathVariable String de, @PathVariable String para) {
        double resultado = converterTemperatura(valor, de.toUpperCase(), para.toUpperCase());
        return resultado;

    }

    private double converterTemperatura(double v, String de, String para) {

        if (de.equals("C") && para.equals("F")) {
            return (v * 9 / 5) + 32;
        }
        if (de.equals("F") && para.equals("C")) {
            return (v - 32) * 5 / 9;
        }
        if (de.equals("C") && para.equals("K")) {
            return v + 273.15;
        }
        if (de.equals("K") && para.equals("C")) {
            return v - 273.15;
        }
        if (de.equals("F") && para.equals("K")) {
            return (v - 32) * 5 / 9 + 273.15;
        }
        if (de.equals("K") && para.equals("F")) {
            return (v - 273.15) * 9 / 5 + 32;
        }

        return v;
    }
   */  
}



