/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.eti.caue.clinicaSaepAPI.service;

import br.eti.caue.clinicaSaepAPI.database.dto.PetsRequestDTO;
import br.eti.caue.clinicaSaepAPI.database.dto.PetsResponseDTO;
import br.eti.caue.clinicaSaepAPI.database.model.PetsEntity;
import br.eti.caue.clinicaSaepAPI.database.repository.PetsRepository;
import br.eti.caue.clinicaSaepAPI.database.model.TutoresEntity;
import br.eti.caue.clinicaSaepAPI.database.repository.TutorRepository;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author digma
 */
public class PetsService {

    private final PetsRepository petsRepository; // Var do tipo TutorRepository, armazena/importa todos os comandos que tem naquela interface, para usarmos (.save, .findById...)
    private final TutorRepository tutorRepository;

    public PetsService(PetsRepository petsRepository, TutorRepository tutorRepository) {
        this.petsRepository = petsRepository;
        this.tutorRepository = tutorRepository;
    }

    public PetsResponseDTO salvar(PetsRequestDTO dto) {
        TutoresEntity tutor = tutorRepository.findById(dto.idTutor())
                .orElseThrow(() -> new RuntimeException("Tutor não encontrado!"));

        PetsEntity pet = new PetsEntity();

        pet.setNomePet(dto.nomePet());
        pet.setEspecie(dto.especie());
        pet.setRaca(dto.raca());
        pet.setTutorPet(tutor);

        PetsEntity petSalvo = petsRepository.save(pet);

        return new PetsResponseDTO(
                petSalvo.getNomePet(),
                petSalvo.getEspecie(),
                petSalvo.getRaca(),
                petSalvo.getTutorPet().getIdTutor(),
                petSalvo.getTutorPet().getNomeTutor(),
                petSalvo.getTutorPet().getTelefoneTutor()
        );
    }

    public List<PetsResponseDTO> listarTodos() {
        List<PetsEntity> listaDoBanco = petsRepository.findAll();
        List<PetsResponseDTO> listaResposta = new ArrayList<>();

        for (PetsEntity pet : listaDoBanco) {
            listaResposta.add(new PetsResponseDTO(
                    pet.getNomePet(),
                    pet.getEspecie(),
                    pet.getRaca(),
                    pet.getTutorPet().getIdTutor(),
                    pet.getTutorPet().getNomeTutor(),
                    pet.getTutorPet().getTelefoneTutor()
            ));
        }

        return listaResposta;
    }
}
