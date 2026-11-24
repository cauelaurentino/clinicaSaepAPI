/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package br.eti.caue.clinicaSaepAPI.database.dto;

import java.time.LocalDateTime;

// No ResquestDTO, esclhemos o que será solicitao ao usuario informar (coisas como id não são necessárias pq o banco cria sozinho)

public record AgendamentosRequestDTO(
    LocalDateTime datahora,
    String servico,   
    Double valor,
    Long idPet
    ) {
    // Aqui deixamos vazio, os próximos passos como conexão com o banco serão feitos com o controller e o service
}
