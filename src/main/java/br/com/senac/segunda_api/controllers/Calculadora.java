package br.com.senac.segunda_api.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/calcular")
public class Calculadora {

    @GetMapping("/somar")
    public ResponseEntity<String> somar(
            @RequestParam double numero1,
            @RequestParam double numero2) {

        double resultado = numero1 + numero2;
        return ResponseEntity.ok("Resultado: " + resultado);
    }

    @GetMapping("/subtrair")
    public ResponseEntity<String> subtrair(
            @RequestParam double numero1,
            @RequestParam double numero2) {

        double resultado = numero1 - numero2;
        return ResponseEntity.ok("Resultado: " + resultado);
    }

    @GetMapping("/multiplicar")
    public ResponseEntity<String> multiplicar(
            @RequestParam double numero1,
            @RequestParam double numero2) {

        double resultado = numero1 * numero2;
        return ResponseEntity.ok("Resultado: " + resultado);
    }

    @GetMapping("/dividir")
    public ResponseEntity<String> dividir(
            @RequestParam double numero1,
            @RequestParam double numero2) {

        if (numero2 == 0) {
            return ResponseEntity.badRequest()
                    .body("Não é possível dividir por zero!");
        }

        double resultado = numero1 / numero2;
        return ResponseEntity.ok("Resultado: " + resultado);
    }
}