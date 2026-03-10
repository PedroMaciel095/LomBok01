package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.ItemExecucao;

@Repository
public interface ItemExecucaoRepository extends JpaRepository<ItemExecucao, Long>{

}