package io.github.samuelbrito2535.arquiteturaspring.todos;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import static jdk.internal.org.jline.utils.Colors.s;

@Service
public class TodoService {
    private TodoValidator validator;
    private MailSender mailSender;
    private TodoRepository repository ;

    public TodoService(TodoValidator validator, MailSender mailSender, TodoRepository repository) {
        this.validator = validator;
        this.mailSender = mailSender;
        this.repository = repository;
    }

    public TodoEntity salvar(TodoEntity novoTodo){
        validator.validar(novoTodo);
        return repository.save(novoTodo);
    }

    public void atualizarStatus(TodoEntity todo){
         repository.save(todo);
         String status = todo.getConcluido()==Boolean.TRUE ? "Concluido":"não concluido";
         mailSender.enviar("todo de codigo"+ todo.getDescricao()+"foi"+ status);
    }

    public TodoEntity buscarPorId(Integer id){
        return repository.findById(id).orElse(null);
    }


}
