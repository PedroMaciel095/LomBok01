package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Tarefa;
import com.example.demo.service.TarefaService;

@RestController
@RequestMapping("/tarefa")

public class TarefaController {

	@Autowired
	private TarefaService service;

	@GetMapping
	public List<Tarefa> listar() {
		return service.listar();
	}

	@PostMapping
	public Tarefa salvar(@RequestBody Tarefa tarefa) {
		return service.salvar(tarefa);
	}

	@GetMapping("/{id}")
	public Tarefa buscar(@PathVariable Long id) {
		return service.buscarPorId(id);
	}

	@DeleteMapping("/{id}")
	public void deletar(@PathVariable Long id) {
		service.deletar(id);
	}

}