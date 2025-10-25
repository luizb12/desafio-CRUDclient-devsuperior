package com.DesafioClient.demo.services;

import com.DesafioClient.demo.dto.ClientDTO;
import com.DesafioClient.demo.entities.Client;
import com.DesafioClient.demo.repositories.ClientRepository;
import com.DesafioClient.demo.services.excepitions.DatabaseException;
import com.DesafioClient.demo.services.excepitions.ResourceNotFoundExcepition;
import jakarta.persistence.EntityNotFoundException;
import org.antlr.v4.runtime.RecognitionException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class ClientService {

    @Autowired
    private ClientRepository repository;

    @Transactional(readOnly = true)
    public Page<ClientDTO> findAll (Pageable pageable){
        Page<Client> result = repository.findAll(pageable);
        return result.map(x -> new ClientDTO(x));
    }

    @Transactional(readOnly = true)
    public ClientDTO findBy (Long id){
     Client client = repository.findById(id).orElseThrow(
             ()-> new ResourceNotFoundExcepition("Recurso nao encontrado"));
     return new ClientDTO(client);
    }

    @Transactional
    public ClientDTO insert (ClientDTO dto){
        Client entity = new Client();
        copyDtoToEntity(dto, entity);
        entity = repository.save(entity);
        return new ClientDTO(entity);
    }

    @Transactional
    public ClientDTO update (Long id, ClientDTO dto){

       try {
           Client entity = repository.getReferenceById(id);
           copyDtoToEntity(dto, entity);
           entity = repository.save(entity);
           return new ClientDTO(entity);
       }

        catch (EntityNotFoundException e){
           throw new ResourceNotFoundExcepition("Recurso nao encontrado");
        }
    }

    @Transactional
    public void delete (Long id){
        if (!repository.existsById(id)){
            throw new ResourceNotFoundExcepition("id nao Encontrado");
        }
        try {
            repository.deleteById(id);
        }
        catch (DataIntegrityViolationException e){
            throw new DatabaseException("Cliente com id" + id + "nao Encontrado");
        }
    }

    public void copyDtoToEntity(ClientDTO dto, Client entity){
        entity.setName(dto.getName());
        entity.setCpf(dto.getCpf());
        entity.setIncome(dto.getIncome());
        entity.setBirthDate(dto.getBirthDate());
        entity.setChildren(dto.getChildren());
    }
}
