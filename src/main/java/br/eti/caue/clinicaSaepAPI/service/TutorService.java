/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.eti.caue.clinicaSaepAPI.service;

import br.eti.caue.clinicaSaepAPI.database.dto.TutoresRequestDTO;
import br.eti.caue.clinicaSaepAPI.database.dto.TutoresResponseDTO;
import br.eti.caue.clinicaSaepAPI.database.model.TutoresEntity;
import br.eti.caue.clinicaSaepAPI.database.repository.TutorRepository;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 *
 * @author digma
 */
@Service // Armazenamos as regras (CRUD)
public class TutorService {

    private final TutorRepository tutorrepository; // Var do tipo TutorRepository, armazena/importa todos os comandos que tem naquela interface, para usarmos (.save, .findById...)

    public TutorService(TutorRepository tutorrepository) {
        this.tutorrepository = tutorrepository;
    } // Fazemos esse construtor por causado final na var TutorRepository, pq ela nunca irá mudar de valor (pq ja armazena todos os comandos necessários)

    public TutoresResponseDTO salvar(TutoresRequestDTO dto) {
        TutoresEntity tutor = new TutoresEntity();
        
        tutor.setNomeTutor(dto.nomeTutor());
        tutor.setCpfTutor(dto.cpfTutor());
        tutor.setTelefoneTutor(dto.telefoneTutor());

        TutoresEntity tutorSalvo = tutorrepository.save(tutor);

            return new TutoresResponseDTO(tutorSalvo.getNomeTutor(), tutorSalvo.getCpfTutor(), tutorSalvo.getTelefoneTutor());
    }

    // Ação 2: Listar todos os tutores
    public List<TutoresResponseDTO> listarTodos() {
        List<TutoresEntity> listaDoBanco = tutorrepository.findAll();
        List<TutoresResponseDTO> listaResposta = new ArrayList<>();

        for (TutoresEntity tutor : listaDoBanco) {
            listaResposta.add(new TutoresResponseDTO(tutor.getNomeTutor(), tutor.getCpfTutor(), tutor.getTelefoneTutor()));
        }

        return listaResposta;
    }

    // Ação 3: Buscar apenas 1 tutor pelo ID
    public TutoresResponseDTO buscarPorId(Long id) {
        TutoresEntity tutor = tutorrepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tutor não encontrado!")); // Tenta achar o campo todo (nome, cpf, tel) usando o id pelo findById que obtemos do repository, e armazena esse campo na variavel tutor, se não achar da erro

        return new TutoresResponseDTO( // A partir do campo encontrado, exibe os elementos
                tutor.getNomeTutor(),
                tutor.getCpfTutor(),
                tutor.getTelefoneTutor()
        );
    }

    // Ação 4: Atualizar um tutor existente (Update)
    public TutoresResponseDTO atualizar(Long id, TutoresRequestDTO dto) { // Vai retornar um TutoresResponseDTO e recebe esses parametros la do conttroller
        TutoresEntity tutor = tutorrepository.findById(id) 
                .orElseThrow(() -> new RuntimeException("Tutor não encontrado!")); // Tenta achar o campo todo (nome, cpf, tel) usando o id pelo findById que obtemos do repository, e armazena esse campo na variavel tutor, se não achar da erro

        // 2. Sobrescreve os dados antigos pelos novos que vieram no DTO
        tutor.setNomeTutor(dto.nomeTutor());
        tutor.setCpfTutor(dto.cpfTutor());
        tutor.setTelefoneTutor(dto.telefoneTutor());

        tutorrepository.save(tutor); // Salva a entity "tutor", que acabamos de atualizar no banco

        return new TutoresResponseDTO(
                tutor.getNomeTutor(),
                tutor.getCpfTutor(),
                tutor.getTelefoneTutor()
        ); // Retorna para o front oq acabamos de salvar (Confirmação Visual)
    }

    public void deletar(Long id) {
        TutoresEntity tutor = tutorrepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tutor não encontrado!")); // Mesmo esquema, pega o objeto inteiro (nome, cpf, tel) pelo id e armazena na var tutor

        tutorrepository.delete(tutor); // Deleta pelo ".delete" que obtemos pelo repository
    }
    
        
}
