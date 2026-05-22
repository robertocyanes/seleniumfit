package com.seleniumfit.repository;

import com.seleniumfit.entity.Matricula;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MatriculaRepository
        extends JpaRepository<Matricula, Long> {

}