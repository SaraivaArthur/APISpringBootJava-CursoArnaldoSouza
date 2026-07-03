package com.produtosapi.todolist.service;

import java.util.List;

import org.springframework.data.domain.ExampleMatcher;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Example;

import com.produtosapi.todolist.entity.Todo;
import com.produtosapi.todolist.repository.TodoRepository;

@Service
public class TodoService {
    private final TodoRepository todoRepository;

    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }
    
    public List<Todo> salvarVarios(List<Todo> todos) {
        todoRepository.saveAll(todos);
        return list();
    }

    public List<Todo> create(Todo todo) {
        todoRepository.save(todo);
        return list();
    }

    public List<Todo> list() {
        Sort sort = Sort.by("nome").ascending();
        return todoRepository.findAll(sort);
    }

    public List<Todo> update(Todo todo) {
        todoRepository.save(todo);
        return list();
    }

    public List<Todo> delete(Long id) {
        todoRepository.deleteById(id);
        return list();
    }

    public List<Todo> buscarComFiltros(String nome, Integer quantidade, Double preco, String status) {
        Todo filtro = new Todo();
        filtro.setNome(nome);
        filtro.setQuantidade(quantidade);
        filtro.setPreco(preco);
        filtro.setStatus(status);
        
        ExampleMatcher matcher = ExampleMatcher.matching()
                .withIgnoreNullValues()
                .withStringMatcher(ExampleMatcher.StringMatcher.CONTAINING)
                .withIgnoreCase();

        if (quantidade == null) matcher = matcher.withIgnorePaths("quantidade");
        if (preco == null) matcher = matcher.withIgnorePaths("preco");

        Example<Todo> example = Example.of(filtro, matcher);
        return todoRepository.findAll(example);
    }
}
