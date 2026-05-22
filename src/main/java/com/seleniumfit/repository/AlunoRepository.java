package com.seleniumfit.repository;

import com.seleniumfit.entity.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlunoRepository
        extends JpaRepository<Aluno,Long> {
}