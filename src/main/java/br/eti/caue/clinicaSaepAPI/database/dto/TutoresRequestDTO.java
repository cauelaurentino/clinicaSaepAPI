/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package br.eti.caue.clinicaSaepAPI.database.dto;

// No ResquestDTO, esclhemos o que será solicitao ao usuario informar (coisas como id não são necessárias pq o banco cria sozinho)

public record TutoresRequestDTO( // Mandamos tudo como parametros, quando o java compila transforma tudo em variaveis
    String nomeTutor,
    int cpfTutor,
    int telefoneTutor   
    ) {
    // Aqui deixamos vazio, os próximos passos como conexão com o banco serão feitos com o controller e o service
}
