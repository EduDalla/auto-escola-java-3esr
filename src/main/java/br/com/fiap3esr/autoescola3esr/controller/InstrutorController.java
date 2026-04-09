package br.com.fiap3esr.autoescola3esr.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/instrutores")
public class InstrutorController {

    @PostMapping
    public String instrutores() {
        return "Cadastrado com sucesso!";
    }

}
