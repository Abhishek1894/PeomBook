package com.example.electronicBook.DTOS;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PoemResponse
{
    private long id;
    private String name;
    private String content;
    private String publishTime;
    private long poet_id;
    private String poetFirstName;
    private String poetLastName;
    private String poetEmail;
}
