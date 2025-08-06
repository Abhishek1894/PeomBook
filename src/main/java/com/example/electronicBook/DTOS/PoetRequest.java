package com.example.electronicBook.DTOS;

import com.example.electronicBook.validators.CreatePoetValidationGroup;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PoetRequest
{
    @NotNull(message = "first name is required")
    private String firstName;

    @NotNull(message = "last name is required")
    private String lastName;

    @NotNull(message = "email name is required")
    @Email(message = "email should be valid")
    private String email;

    @NotBlank(groups = CreatePoetValidationGroup.class ,message = "Password is required")
    private String password;

    @NotNull(message = "dateOfBirth name is required")
    private String dateOfBirth;

    @Override
    public String toString()
    {
        return "{firstname : " + firstName + ", lastname : " + lastName + ", password : " + password + ", email :" + email + ", dob : " + dateOfBirth + "}";
    }
}
