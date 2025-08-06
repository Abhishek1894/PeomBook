package com.example.electronicBook.controllers;

import com.example.electronicBook.DTOS.PoemRequest;
import com.example.electronicBook.DTOS.PoemResponse;
import com.example.electronicBook.Exceptions.PoemNotFoundException;
import com.example.electronicBook.Exceptions.PoetNotFoundException;
import com.example.electronicBook.service.PoemService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/poems")
public class PoemController
{

    PoemService poemService;

    @Autowired
    public PoemController(PoemService poemService)
    {
        this.poemService = poemService;
    }


    @GetMapping("/poet/{poetId}")
    public ResponseEntity<List<PoemResponse>> getPoemsByPoet(@PathVariable long poetId) throws PoetNotFoundException
    {
        return new ResponseEntity<>(poemService.getPoemByPoet(poetId), HttpStatus.OK);
    }


    @GetMapping("/{poemId}")
    public ResponseEntity<PoemResponse> getPoemsById(@PathVariable long poemId) throws PoemNotFoundException
    {
        return new ResponseEntity<>(poemService.getPoemById(poemId), HttpStatus.OK);
    }


    @PostMapping
    public ResponseEntity<PoemResponse> addPoem(@Valid @RequestBody PoemRequest poemRequest) throws PoetNotFoundException
    {
        return new ResponseEntity<>(poemService.addPoem(poemRequest), HttpStatus.CREATED);
    }


    @PutMapping("/{poemId}")
    public ResponseEntity<PoemResponse> editPoem(@PathVariable long poemId, @Valid @RequestBody PoemRequest poemRequest) throws PoemNotFoundException
    {
        return new ResponseEntity<>(poemService.editPoem(poemId,poemRequest), HttpStatus.CREATED);
    }


    @DeleteMapping("/{poemId}")
    public ResponseEntity<PoemResponse> deletePoem(@PathVariable long poemId) throws PoemNotFoundException
    {
        return new ResponseEntity<>(poemService.deletePoem(poemId), HttpStatus.OK);
    }
}
