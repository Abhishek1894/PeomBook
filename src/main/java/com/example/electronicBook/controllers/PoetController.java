package com.example.electronicBook.controllers;

import com.example.electronicBook.DTOS.PoetRequest;
import com.example.electronicBook.DTOS.PoetResponse;
import com.example.electronicBook.Exceptions.PoetNotFoundException;
import com.example.electronicBook.Exceptions.DuplicateEmailException;
import com.example.electronicBook.service.PoetService;
import com.example.electronicBook.validators.CreatePoetValidationGroup;
import jakarta.validation.groups.Default;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/poets")
public class PoetController
{
    PoetService poetService;

    @Autowired
    public PoetController(PoetService poetService)
    {
        this.poetService = poetService;
    }

    @GetMapping
    public ResponseEntity<List<PoetResponse>> getPoets()
    {
        return new ResponseEntity<>(poetService.getPoets(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PoetResponse> getPoet(@PathVariable long id) throws PoetNotFoundException
    {
        return new ResponseEntity<>(poetService.getPoet(id), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<PoetResponse> registerPoet(@Validated({Default.class, CreatePoetValidationGroup.class}) @RequestBody PoetRequest poetRequest) throws DuplicateEmailException
    {
        return new ResponseEntity<>(poetService.registerPoet(poetRequest), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PoetResponse> updatePoet(@PathVariable  long id, @Validated({Default.class}) @RequestBody PoetRequest poetRequest) throws PoetNotFoundException
    {
        return new ResponseEntity<>(poetService.updatePoet(id, poetRequest), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<PoetResponse> deletePoet(@PathVariable long id) throws PoetNotFoundException
    {
        return new ResponseEntity<>(poetService.deletePoet(id), HttpStatus.OK);
    }
}
