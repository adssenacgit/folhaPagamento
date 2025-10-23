package com.senac.johnny.repository;

import com.senac.johnny.entity.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FuncionarioRepository extends JpaRepository<Funcionario, Integer> {


    Optional<Funcionario> findByMatricula(String matricula);
}
