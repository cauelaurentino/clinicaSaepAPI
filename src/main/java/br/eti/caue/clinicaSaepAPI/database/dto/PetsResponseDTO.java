/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package br.eti.caue.clinicaSaepAPI.database.dto;

/**
 *
 * @author digma
 */
public record PetsResponseDTO(
    String nomePet,
    int raca,
    Long idTutor,
    String nomeTutor,
    int telefoneTutor      
    ) {
}
