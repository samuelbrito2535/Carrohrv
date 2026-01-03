package io.github.samuelbrito2535.arquiteturaspring;

import io.github.samuelbrito2535.arquiteturaspring.todos.TodoEntity;
import io.github.samuelbrito2535.arquiteturaspring.todos.TodoValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
@Scope("request")
@Component
public class BeanGerenciado {
    @Autowired
    private TodoValidator validator;

    public BeanGerenciado(TodoValidator validator) {
        this.validator = validator;
    }

    public  void utilizar(){
        var todo =new TodoEntity();
        validator.validar(todo);
    }
    @Autowired
    public void setValidator(TodoValidator validator){
        this.validator = validator;

    }

}
