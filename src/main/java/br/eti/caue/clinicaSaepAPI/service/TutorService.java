/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.eti.caue.clinicaSaepAPI.service;

import br.eti.caue.clinicaSaepAPI.database.repository.TutorRepository;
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
    
    //.
    //.
    //.
    //.
    
}
