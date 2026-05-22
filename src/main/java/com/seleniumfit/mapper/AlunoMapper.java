package com.seleniumfit.mapper;

import com.seleniumfit.dto.AlunoDTO;
import com.seleniumfit.entity.Aluno;
import org.springframework.stereotype.Component;

@Component
public class AlunoMapper {

    public AlunoDTO toDTO(Aluno aluno) {

        if (aluno == null) {
            return null;
        }

        return new AlunoDTO(
                aluno.getId(),
                aluno.getNome(),
                aluno.getIdade(),
                aluno.getPlano()
        );
    }

    public Aluno toEntity(AlunoDTO dto) {

        if (dto == null) {
            return null;
        }

        return new Aluno(
                dto.getId(),
                dto.getNome(),
                dto.getIdade(),
                dto.getPlano()
        );
    }
}