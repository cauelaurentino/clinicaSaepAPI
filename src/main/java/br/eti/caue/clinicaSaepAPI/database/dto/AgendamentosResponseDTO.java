/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package br.eti.caue.clinicaSaepAPI.database.dto;

import java.time.LocalDateTime;

// No ResponseDTO escolhemos o que será informado do banco, então informações não necessárias não são enviadas por segurança (Dados Sensíveis)

public record AgendamentosResponseDTO(
    LocalDateTime datahora,
    String servico,   
    Double valor,
    Long idPet,
    String nomePet,
    String raca,
    Long idTutor,
    String nomeTutor,
    int telefoneTutor 
) {

}
