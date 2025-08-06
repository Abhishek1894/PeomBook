package com.example.electronicBook.service;

import com.example.electronicBook.DTOS.PoetRequest;
import com.example.electronicBook.DTOS.PoetResponse;
import com.example.electronicBook.Exceptions.PoetNotFoundException;
import com.example.electronicBook.Exceptions.DuplicateEmailException;
import com.example.electronicBook.model.Poet;
import com.example.electronicBook.repository.PoetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import com.example.electronicBook.mapper.Mappers;

import java.time.LocalDate;
import java.util.List;

@Service
public class PoetService
{
    PoetRepository poetRepository;

    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    @Autowired
    public PoetService(PoetRepository poetRepository)
    {
        this.poetRepository = poetRepository;
    }


    public List<PoetResponse> getPoets()
    {
        List<Poet> list = poetRepository.findAll();
        return list.stream().map(Mappers::convert).toList();
    }

    public PoetResponse getPoet(long id) throws PoetNotFoundException
    {
        Poet poet = poetRepository.findById(id).orElse(null);

        if(poet == null)
            throw new PoetNotFoundException("Poet with id : " + id + " do not exist");

        return Mappers.convert(poet);
    }


    public PoetResponse registerPoet(PoetRequest poetRequest) throws DuplicateEmailException
    {
        if(poetRepository.existsByEmail(poetRequest.getEmail()))
            throw new DuplicateEmailException("Poet with emial id : " + poetRequest.getEmail() + " already exists");

        Poet poet = Mappers.convert(poetRequest);
//        author.setPassword(encoder.encode(author.getPassword()));
        Poet savedPoet = poetRepository.save(poet);
        return Mappers.convert(poet);
    }

    public PoetResponse updatePoet(long id, PoetRequest poetRequest) throws PoetNotFoundException
    {
        if(!poetRepository.existsById(id))
            throw new PoetNotFoundException("Poet with id : " + id + " do not exists");

        Poet poet = poetRepository.findById(id).orElse(null);
        if(poet == null)
            throw new PoetNotFoundException("Poet with id : " + id + " do not exists");

        poet.setEmail(poetRequest.getEmail());
        poet.setDateOfBirth(LocalDate.parse(poetRequest.getDateOfBirth()));
        poet.setFirstName(poetRequest.getFirstName());
        poet.setLastName(poetRequest.getLastName());

        poet = poetRepository.save(poet);
        return Mappers.convert(poet);
    }


    public PoetResponse deletePoet(long id) throws PoetNotFoundException
    {
        if(!poetRepository.existsById(id))
            throw new PoetNotFoundException("Poet with id : " + id + " do not exists");

        Poet poet = poetRepository.findById(id).orElse(null);
        if(poet == null)
            throw new PoetNotFoundException("Poet with id : " + id + " do not exists");

        poetRepository.delete(poet);
        return Mappers.convert(poet);
    }
}
