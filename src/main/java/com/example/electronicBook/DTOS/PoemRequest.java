package com.example.electronicBook.DTOS;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PoemRequest
{
    @NotNull(message = "Name of poem is required")
    String name;

    @NotNull(message = "Content of poem is required")
    String content;

    @NotNull(message = "poet id is required")
    long poet_id;
}
