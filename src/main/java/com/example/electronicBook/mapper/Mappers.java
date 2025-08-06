package com.example.electronicBook.mapper;

import com.example.electronicBook.DTOS.PoemRequest;
import com.example.electronicBook.DTOS.PoemResponse;
import com.example.electronicBook.DTOS.PoetRequest;
import com.example.electronicBook.DTOS.PoetResponse;
import com.example.electronicBook.model.Poem;
import com.example.electronicBook.model.Poet;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Mappers
{
    public static PoetResponse convert(Poet poet)
    {
        PoetResponse poetResponse = new PoetResponse();
        poetResponse.setId(poet.getId());
        poetResponse.setEmail(poet.getEmail());
        poetResponse.setLastName(poet.getLastName());
        poetResponse.setFirstName(poet.getFirstName());
        poetResponse.setDateOfBirth(String.valueOf(poet.getDateOfBirth()));
        poetResponse.setProfileImage(poet.getProfileImage());

        return poetResponse;
    }

    public static Poet convert(PoetRequest poetRequest)
    {
        Poet poet = new Poet();

        poet.setEmail(poetRequest.getEmail());
        poet.setLastName(poetRequest.getLastName());
        poet.setFirstName(poetRequest.getFirstName());
        poet.setPassword(poetRequest.getPassword());
        poet.setDateOfBirth(LocalDate.parse(poetRequest.getDateOfBirth()));

        return poet;
    }

    public static Poem convert(PoemRequest poemRequest, Poet poet)
    {
        Poem poem = new Poem();
        poem.setName(poemRequest.getName());
        poem.setContent(poemRequest.getContent());
        poem.setPoet(poet);
        return poem;
    }

    public static PoemResponse convert(Poem poem)
    {
        PoemResponse poemResponse = new PoemResponse();

        poemResponse.setId(poem.getId());
        poemResponse.setName(poem.getName());
        poemResponse.setContent(poem.getContent());
        poemResponse.setPoet_id(poem.getPoet().getId());
        poemResponse.setPoetFirstName(poem.getPoet().getFirstName());
        poemResponse.setPoetLastName(poem.getPoet().getLastName());
        poemResponse.setPoetEmail(poem.getPoet().getEmail());
        poemResponse.setPublishTime(String.valueOf(poem.getPublishTime()));

        return poemResponse;
    }
}
