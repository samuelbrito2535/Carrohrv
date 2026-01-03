package io.github.samuelbrito2535.arquiteturaspring.todos;

import org.springframework.stereotype.Component;

@Component
public class MailSender {
    public void enviar(String mensagem){
        System.out.println("Enviando email: " + mensagem);
    }
}
