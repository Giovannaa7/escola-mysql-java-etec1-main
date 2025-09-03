package com.etec.escola.Service;

import com.etec.escola.Interface.ProfessorRepository;
import com.etec.escola.Models.Professor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProfessorService {
  private final ProfessorRepository professorRepositor ;

    public ProfessorService(ProfessorRepository professorRepositor) {
        this.professorRepositor = professorRepositor;
    }


    public List<Professor> buscarProfessor(){
        return professorRepositor.findAll();
    }

    public Professor salvarProfessor(Professor professor){
        return professorRepositor.save(professor);
    }

    public Professor buscarProfessorId(Long id){
        return professorRepositor.findById(id).orElse(null);
    }

    public  void deletarProfessor(Long id){
        professorRepositor.deleteById(id);
    }


}
