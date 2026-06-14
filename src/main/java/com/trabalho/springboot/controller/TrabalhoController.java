package com.trabalho.springboot.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TrabalhoController {

    // Exercício 1 - Aluno
    @GetMapping("/aluno")
    public String getAluno() {
        return "Nome: João da Silva<br>Curso: Sistemas de Informação";
    }

    // Exercício 2 - Professor
    @GetMapping("/professor")
    public String getProfessor() {
        return "Professor: Ana Paula Canal<br>Disciplina: Sistemas Operacionais";
    }

    // Exercício 3 - Calculadora
    @GetMapping("/calculadora")
    public String calcular(
            @RequestParam double a,
            @RequestParam double b,
            @RequestParam String operacao) {

        double resultado = 0;

        switch (operacao.toLowerCase()) {
            case "soma":
                resultado = a + b;
                break;
            case "subtracao":
                resultado = a - b;
                break;
            case "multiplicacao":
                resultado = a * b;
                break;
            case "divisao":
                if (b == 0) {
                    return "Erro: Não é possível dividir por zero!";
                }
                resultado = a / b;
                break;
            default:
                return "Operação inválida!";
        }

        if (resultado == (long) resultado) {
            return String.format("Resultado: %d", (long) resultado);
        } else {
            return String.format("Resultado: %s", resultado);
        }
    }
}