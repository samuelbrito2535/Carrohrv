package io.github.samuelbrito2535.arquiteturaspring.todos;

import org.springframework.stereotype.Component;

@Component
public class TodoValidator {
    private TodoRepository repository;

    public TodoValidator(TodoRepository repository) {
        this.repository = repository;
    }

    public void validar (TodoEntity todo){
         if (existeTodoComDescricao(todo.getDescricao())){
             throw new IllegalArgumentException("já existe um TODO Com esta descrição");
         }
     }

     private boolean existeTodoComDescricao(String descricao){
         return repository.existsByDescricao(descricao);
     }
}
