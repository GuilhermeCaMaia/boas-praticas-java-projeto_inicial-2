package br.com.alura.adopet.api.service;

import br.com.alura.adopet.api.dto.CadastrarPetDTO;
import br.com.alura.adopet.api.dto.PetDTO;
import br.com.alura.adopet.api.model.Abrigo;
import br.com.alura.adopet.api.model.Pet;
import br.com.alura.adopet.api.repository.PetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PetService {

    @Autowired
    private PetRepository petRepository;

    public List<PetDTO> listarTodosDisponiveis(){
        return petRepository.findAllByAdotadoFalse()
                .stream().map(PetDTO::new).toList();
    }

    public void CadastrarPet(Abrigo abrigo, CadastrarPetDTO dto){
        petRepository.save(new Pet(dto,abrigo));
    }
}
