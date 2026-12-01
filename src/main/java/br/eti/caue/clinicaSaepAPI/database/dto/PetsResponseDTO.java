/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package br.eti.caue.clinicaSaepAPI.database.dto;

// No ResponseDTO escolhemos o que será informado do banco, então informações não necessárias não são enviadas por segurança (Dados Sensíveis)

public record PetsResponseDTO(
    String nomePet,
    String especie,
    String raca,
    long tutorPet,
    String nomeTutor,
    int telefoneTutor      
    ) {

}
