/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package br.eti.caue.clinicaSaepAPI.database.dto;

// No ResquestDTO, esclhemos o que será solicitao ao usuario informar (coisas como id não são necessárias pq o banco cria sozinho)

public record PetsRequestDTO(
    String nomePet,
    String especie,
    String raca,
    Long idTutor // Puxamos somente o ID, depois o controller e service pegam esse id e buscam o objeto TutoresEntity inteiro.
    ) {
    // Aqui deixamos vazio, os próximos passos como conexão com o banco serão feitos com o controller e o service
}
