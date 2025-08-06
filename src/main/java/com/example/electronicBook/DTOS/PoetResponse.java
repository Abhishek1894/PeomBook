package com.example.electronicBook.DTOS;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PoetResponse
{
    private long id;
    private String firstName;
    private String lastName;
    private String email;
    private String dateOfBirth;
    private byte[] profileImage;
}
