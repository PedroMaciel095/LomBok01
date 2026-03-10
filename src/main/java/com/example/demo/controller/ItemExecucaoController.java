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

import com.example.demo.ItemExecucao;
import com.example.demo.service.ItemExecucaoService;

@RestController
@RequestMapping("/itemexecucao")

public class ItemExecucaoController {

	@Autowired
	private ItemExecucaoService service;

	@GetMapping
	public List<ItemExecucao> listar(){
		return service.listar();
	}

	@PostMapping
	public ItemExecucao salvar(@RequestBody ItemExecucao item){
		return service.salvar(item);
	}

	@GetMapping("/{id}")
	public ItemExecucao buscar(@PathVariable Long id){
		return service.buscarPorId(id);
	}

	@DeleteMapping("/{id}")
	public void deletar(@PathVariable Long id){
		service.deletar(id);
	}

}