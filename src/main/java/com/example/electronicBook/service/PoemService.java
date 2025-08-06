package com.example.electronicBook.service;

import com.example.electronicBook.DTOS.PoemRequest;
import com.example.electronicBook.DTOS.PoemResponse;
import com.example.electronicBook.Exceptions.PoemNotFoundException;
import com.example.electronicBook.Exceptions.PoetNotFoundException;
import com.example.electronicBook.mapper.Mappers;
import com.example.electronicBook.model.Poem;
import com.example.electronicBook.model.Poet;
import com.example.electronicBook.repository.PoemRepository;
import com.example.electronicBook.repository.PoetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PoemService
{
    PoemRepository poemRepository;

    PoetRepository poetRepository;

    @Autowired
    public PoemService(PoemRepository poemRepository, PoetRepository poetRepository)
    {
        this.poemRepository = poemRepository;
        this.poetRepository = poetRepository;
    }


    public List<PoemResponse> getPoemByPoet(long poetId) throws PoetNotFoundException
    {
        Poet poet = poetRepository.findById(poetId)
                .orElseThrow(() -> new PoetNotFoundException("Poet with id " + poetId + " not found"));

        return poet.getPoemList().stream().map(Mappers::convert).toList();
    }

    public PoemResponse getPoemById(long poemId) throws PoemNotFoundException
    {
        Poem poem = poemRepository.findById(poemId).orElseThrow(() -> new PoemNotFoundException("Poem with id + " + poemId + " not found"));
        return Mappers.convert(poem);
    }


    public PoemResponse addPoem(PoemRequest poemRequest) throws PoetNotFoundException
    {
        Poet poet = poetRepository.findById(poemRequest.getPoet_id())
                .orElseThrow(() -> new PoetNotFoundException("Poet with id " + poemRequest.getPoet_id() + " not found"));

        // here we also need to check if poet fetched above matches with jwt token info,
        // because id of poet should be same as of id of poet who logged in and made this request

        Poem poem = Mappers.convert(poemRequest, poet); // sets fields + poem.setPoet(poet)
        poem.setPublishTime(LocalDateTime.now());

        poem = poemRepository.save(poem); // persists the poem

        return Mappers.convert(poem); // convert entity to response DTO
    }

    public PoemResponse editPoem(long poemId, PoemRequest poemRequest) throws PoemNotFoundException
    {
        Poem poem = poemRepository.findById(poemId).orElseThrow(() -> new PoemNotFoundException("Poem with id : " + poemId + " not found"));

        // before editing the poem we need to make sure the poem is edited by poet who published it
        // and logged-in user should be same as publisher poet

        poem.setName(poemRequest.getName());
        poem.setContent(poemRequest.getContent());
        return Mappers.convert(poemRepository.save(poem));
    }

    public PoemResponse deletePoem(long poemId) throws PoemNotFoundException
    {
        Poem poem = poemRepository.findById(poemId).orElseThrow(() -> new PoemNotFoundException("Poem with id : " + poemId + " not found"));
        // before deleting the poem we need to make sure the poem is deleted by poet who published it
        // and logged-in user should be same as publisher poet (can be fetched poet info through jwt token)

        poemRepository.delete(poem);
        return Mappers.convert(poem);
    }
}
