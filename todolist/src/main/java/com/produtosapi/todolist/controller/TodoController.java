package com.produtosapi.todolist.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;

import com.produtosapi.todolist.entity.Todo;
import com.produtosapi.todolist.service.TodoService;

@RestController
@RequestMapping("/todos")
public class TodoController {

    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    @PostMapping("/salvarLista")
    public List<Todo> create(@RequestBody List<Todo> todos) {
        return todoService.salvarVarios(todos);
    }

    @GetMapping("/buscarComFiltros")
    public List<Todo> buscarComFiltros(
        @RequestParam(value = "nome", required = false) String nome,
        @RequestParam(value = "quantidade", required = false) Integer quantidade,
        @RequestParam(value = "preco", required = false) Double preco,
        @RequestParam(value = "status", required = false) String status) {
        return todoService.buscarComFiltros(nome, quantidade, preco, status);
    }

    @GetMapping
    public List<Todo> listarTodos() {
        return todoService.list();
    }

    @PutMapping("/{id}")
    public List<Todo> update(@PathVariable("id") Long id, @RequestBody Todo todo) {
        todo.setId(id);
        return todoService.update(todo);
    }

    @DeleteMapping("/{id}")
    public List<Todo> delete(@PathVariable("id") Long id) {
        return todoService.delete(id);
    }
}