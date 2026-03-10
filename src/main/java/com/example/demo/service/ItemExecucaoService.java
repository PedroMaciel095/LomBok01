package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.ItemExecucao;
import com.example.demo.repository.ItemExecucaoRepository;

@Service
public class ItemExecucaoService {

	@Autowired
	private ItemExecucaoRepository repository;

	public List<ItemExecucao> listar(){
		return repository.findAll();
	}

	public ItemExecucao salvar(ItemExecucao item){
		return repository.save(item);
	}

	public ItemExecucao buscarPorId(Long id){
		return repository.findById(id).orElse(null);
	}

	public void deletar(Long id){
		repository.deleteById(id);
	}

}