package com.aula2.demo.controller;

import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.Random;

@RestController
@RequestMapping("/")
public class aula_01 {

    @GetMapping("/saudacao/{nome}")
    public String saudacao(@PathVariable String nome) {
        return "Olá, " + nome + "! Bem-vindo(a) ao Spring Boot!";
    }

    @GetMapping("/soma/{numero1}/{numero2}")
    public Integer soma(@PathVariable Integer numero1,
                        @PathVariable Integer numero2) {
        return numero1 + numero2;
    }

    @GetMapping("/info")
    public String info() {
        String nomeApp = "Minha API Spring Boot";
        String versaoJava = System.getProperty("java.version");
        String dataHora = LocalDateTime.now().toString();

        return "Aplicação: " + nomeApp +
                "\nJava: " + versaoJava +
                "\nData/Hora: " + dataHora +
                "\nStatus: Aplicação funcionando!";
    }

    @GetMapping("/motivacao")
    public String motivacao() {
        String[] mensagens = {
                "Nunca desista dos seus objetivos!",
                "Você é capaz de coisas incríveis!",
                "Cada dia é uma nova oportunidade!",
                "Confie no processo!",
                "O sucesso vem com consistência!"
        };

        Random random = new Random();
        int indice = random.nextInt(mensagens.length);

        return mensagens[indice];
    }
}
