/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.eti.caue.clinicaSaepAPI.service;

import br.eti.caue.clinicaSaepAPI.database.dto.PetsRequestDTO;
import br.eti.caue.clinicaSaepAPI.database.dto.PetsResponseDTO;
import br.eti.caue.clinicaSaepAPI.database.dto.TutoresResponseDTO;
import br.eti.caue.clinicaSaepAPI.database.model.PetsEntity;
import br.eti.caue.clinicaSaepAPI.database.model.TutoresEntity;
import br.eti.caue.clinicaSaepAPI.database.repository.PetsRepository;
import br.eti.caue.clinicaSaepAPI.database.repository.TutorRepository;
import org.springframework.stereotype.Service;

/**
 *
 * @author DELL
 */
@Service
public class PetsService {

    private final PetsRepository petsrepository;
    private final TutorRepository tutorrepository; // Precisaremos para acessar os dados do tutor pelo id (Foreign Key)

    public PetsService(PetsRepository petsrepository, TutorRepository tutorrepository) {
        this.petsrepository = petsrepository;
        this.tutorrepository = tutorrepository;
    } // Construtor dos dois repositories

    public PetsResponseDTO salvar(PetsRequestDTO dto) {
        
        PetsEntity pet = new PetsEntity(); // Criando nova entidade (nova linha na tabela do banco)

        TutoresEntity tutor = tutorrepository.findById(dto.idTutor())
                .orElseThrow(() -> new RuntimeException("Tutor não encontrado!"));

        pet.setNomePet(dto.nomePet());
        pet.setRaca(dto.raca());
        pet.setTutorPet(tutor);
        
        petsrepository.save(pet); // Usando os métodos que o Spring Data JPA nos disponibiliza através do Repository
        
        return new PetsResponseDTO ( // Pra gente retornar um PetsResponseDTO (Resultado Visual), precisamos encaixar os campos exatamente da forma em que codamos lá
                pet.getNomePet(),
                pet.getRaca(),
                pet.getTutorPet().getIdTutor(), // E fazemos isso através da chave estrangeira do tutor
                pet.getTutorPet().getNomeTutor(), // Obtendo exatamente os dados que queeremos de lá
                pet.getTutorPet().getTelefoneTutor() // Encaixando da forma correta do response
        );
    }

}
