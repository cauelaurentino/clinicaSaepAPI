/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.eti.caue.clinicaSaepAPI.service;

import br.eti.caue.clinicaSaepAPI.database.dto.TutoresRequestDTO;
import br.eti.caue.clinicaSaepAPI.database.dto.TutoresResponseDTO;
import br.eti.caue.clinicaSaepAPI.database.model.TutoresEntity;
import br.eti.caue.clinicaSaepAPI.database.repository.TutorRepository;
import java.util.List;
import java.util.ArrayList;
import org.springframework.stereotype.Service;

/**
 *
 * @author digma
 */
@Service
public class TutorService {

    private final TutorRepository tutorRepository; // Var do tipo TutorRepository, armazena/importa todos os comandos que tem naquela interface, para usarmos (.save, .findById...)

    public TutorService(TutorRepository tutorrepository) {
        this.tutorRepository = tutorrepository;
    } // Fazemos esse construtor por causa do final na var TutorRepository, pq ela nunca irá mudar de valor (pq ja armazena todos os comandos necessários)

    public TutoresResponseDTO salvar(TutoresRequestDTO dto) { // "TutoresResponseDTO" é o tipo do objeto que vamos retornar e esse parâmetro "dto" do tipo TutoresRequestDTO é o que solicitamos para o usuário informar
        TutoresEntity tutor = new TutoresEntity(); // chama um construtor vazio da entidade (gerado automaticamente pelo Lombok @NoArgsConstructor ou pelo próprio Java) para reservar um espaço na memória RAM e criar uma "ficha em branco"
        
        // Setters configurados automaticamente pelo Lombok
        //Aqui estamos preenchendo a "ficha em branco" com os dados lidos do dto
        tutor.setNomeTutor(dto.nomeTutor());
        tutor.setCpfTutor(dto.cpfTutor());
        tutor.setTelefoneTutor(dto.telefoneTutor());

        TutoresEntity tutorSalvo = tutorRepository.save(tutor); // (.save) Método do JpaRepository. Quando chamado, o Hibernate pega o objeto tutor, gera o comando SQL INSERT INTO ..., grava no banco de dados e devolve o objeto atualizado

        // Salvando usando o método do JpaRepository para retornar os elementos salvando eles
        return new TutoresResponseDTO(
                tutorSalvo.getNomeTutor(),
                tutorSalvo.getCpfTutor(),
                tutorSalvo.getTelefoneTutor()
        );
    }

    // Ação 2: Listar todos os tutores
    public List<TutoresResponseDTO> listarTodos() { // Informa que essa func irá retornar uma lista com o ResponseDTO dos tutores
        List<TutoresEntity> listaDoBanco = tutorRepository.findAll(); // tutorRepository.findAll(): outro método pronto herdado de JpaRepository que dispara um SELECT * na tabela de tutores, tudo isso armazenado em uma variavel chamada listaDoBanco
        
        List<TutoresResponseDTO> listaResposta = new ArrayList<>();

        // Estrutura de repetição nativa do Java (for-each)
        for (TutoresEntity tutor : listaDoBanco) { // Depois dos ":" é a lista original vinda do banco que será percorrida do início ao fim
            listaResposta.add(new TutoresResponseDTO(
                    tutor.getNomeTutor(),
                    tutor.getCpfTutor(),
                    tutor.getTelefoneTutor()
            ));
        } // Ali em cima estamos pegando (get) ele como uma entidade, da forma que veio do banco, e aqui agora estamos transformando ele em um dto para retornar no banco
       
        return listaResposta;
    }
}
