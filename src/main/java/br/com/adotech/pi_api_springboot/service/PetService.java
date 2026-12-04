package br.com.adotech.pi_api_springboot.service;

import br.com.adotech.pi_api_springboot.database.model.PetEntity;
import br.com.adotech.pi_api_springboot.database.repository.PetRepository;
import br.com.adotech.pi_api_springboot.dto.PetDto;
import br.com.adotech.pi_api_springboot.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
@Service
@RequiredArgsConstructor
public class PetService {

    // Transações acionadas via @Transactional
    private final PetRepository petRepository;

    // Buscar todos os pets no MySQL
    @Transactional(readOnly = true)
    public List<PetEntity> findAll() {
        return petRepository.findAll();
    }

    // Buscar pet por ID no MySql
    @Transactional(readOnly = true)
    public PetEntity findById(Integer id) throws NotFoundException {
        return petRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Pet não é encontrado com o ID: " + id));
    }

    public List<PetDto> listarPetsDisponiveis() {
        List<PetEntity> petsDisponiveis = petRepository.findByStatus("DISPONIVEL");

        List<PetDto> dtos = new ArrayList<>();

        for (PetEntity pet : petsDisponiveis){
            PetDto dto = PetDto.builder()
                    .id(pet.getId())
                    .nome(pet.getNome())
                    .especie(pet.getEspecie())
                    .porte(pet.getPorte())
                    .idadeAproximada(pet.getIdadeAproximada())
                    .descricao(pet.getDescricao())
                    .status(pet.getStatus())
                    .build();

            dtos.add(dto);
        }

        return dtos;
    }

    // Salvar um novo pet no MySQL
    @Transactional(rollbackFor = Exception.class)
    public PetEntity createPet(PetDto dto) {
        PetEntity novoPet = PetEntity.builder()
                .nome(dto.getNome())
                .especie(dto.getEspecie())
                .porte(dto.getPorte())
                .idadeAproximada(dto.getIdadeAproximada())
                .descricao(dto.getDescricao())
                .fotoUrl(dto.getFotoUrl())
                .status(dto.getStatus() != null ? dto.getStatus() : "DISPONÍVEL")
                .build();

        return petRepository.save(novoPet);
    }

    // Atualizar os dados de um pet existente no MySQL
    @Transactional(rollbackFor = Exception.class)
    public PetEntity atualizarPet(PetDto dto, Integer id) throws NotFoundException {
        PetEntity petExistente = findById(id);

        petExistente.setNome(dto.getNome());
        petExistente.setEspecie(dto.getEspecie());
        petExistente.setPorte(dto.getPorte());
        petExistente.setIdadeAproximada(dto.getIdadeAproximada());
        petExistente.setDescricao(dto.getDescricao());
        petExistente.setFotoUrl(dto.getFotoUrl());
        petExistente.setStatus(dto.getStatus());

        return petRepository.save(petExistente);
    }

    // Deletar um pet do MySQL
    @Transactional(rollbackFor = Exception.class)
    public void removerPet(Integer id) throws NotFoundException {
        PetEntity petExistente = findById(id);
        petRepository.delete(petExistente);
    }
}


