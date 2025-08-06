package com.example.electronicBook.Exceptions;

public class PoemNotFoundException extends  Exception
{
    public PoemNotFoundException(String message)
    {
        super(message);
    }
}
