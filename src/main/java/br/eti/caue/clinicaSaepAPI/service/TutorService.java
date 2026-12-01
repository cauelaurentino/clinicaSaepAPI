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
@Service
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

            return new TutoresResponseDTO(tutorSalvo); // RESOLVER ERRO
    }

    // Ação 2: Listar todos os tutores
    public List<TutoresResponseDTO> listarTodos() {
        List<TutoresEntity> listaDoBanco = tutorrepository.findAll();
        List<TutoresResponseDTO> listaResposta = new ArrayList<>();

        for (TutoresEntity tutor : listaDoBanco) {
            listaResposta.add(new TutoresResponseDTO(tutor));  // RESOLVER ERRO
        }

        return listaResposta;
    }

}
