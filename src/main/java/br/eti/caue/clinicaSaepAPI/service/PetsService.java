/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.eti.caue.clinicaSaepAPI.service;

import br.eti.caue.clinicaSaepAPI.database.repository.PetsRepository;


/**
 *
 * @author digma
 */
public class PetsService {
    private final PetsRepository petsRepository; // Var do tipo TutorRepository, armazena/importa todos os comandos que tem naquela interface, para usarmos (.save, .findById...)

    public PetsService(PetsRepository petsRepository) {
        this.petsRepository = petsRepository;
    }
    
}

