package br.com.alura.adopet.api.service;

import br.com.alura.adopet.api.dto.AbrigoDTO;
import br.com.alura.adopet.api.dto.CadastrarAbrigoDTO;
import br.com.alura.adopet.api.dto.CadastrarPetDTO;
import br.com.alura.adopet.api.dto.PetDTO;
import br.com.alura.adopet.api.excepetion.ValidacaoExcepetion;
import br.com.alura.adopet.api.model.Abrigo;
import br.com.alura.adopet.api.model.Pet;
import br.com.alura.adopet.api.repository.AbrigoRepository;
import br.com.alura.adopet.api.repository.PetRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AbrigoService {
    @Autowired
    private AbrigoRepository abrigoRepository;

    @Autowired
    private PetRepository petRepository;

    public List<AbrigoDTO> listar(){
        return abrigoRepository.findAll().stream().map(AbrigoDTO::new).toList();
    }

    public void cadastrarAbrigo(CadastrarAbrigoDTO dto){
        boolean jaCadastrado = abrigoRepository.existsByNomeOrTelefoneOrEmail(
                dto.nome(), dto.telefone(), dto.email());
        if(jaCadastrado){
            throw new ValidacaoExcepetion("Dados já cadastrados para outro abrigo!");
        }
        abrigoRepository.save(new Abrigo(dto));
    }

    public List<PetDTO> listarPets(String idOuNome){
        Abrigo abrigo = carregarAbrigo(idOuNome);
        return petRepository.findByAbrigo(abrigo)
                .stream().map(PetDTO::new).toList();
    }

    // metodo de carregar abrigos aqui
    public Abrigo carregarAbrigo(String idOuNome) {
        Optional<Abrigo> optional;
        try {
            Long id = Long.parseLong(idOuNome);
            optional = abrigoRepository.findById(id);
        } catch (NumberFormatException exception) {
            optional = abrigoRepository.findByNome(idOuNome);
        }

        return optional.orElseThrow(() -> new ValidacaoExcepetion("Abrigo não encontrado"));
    }
}
