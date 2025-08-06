package com.example.electronicBook.Exceptions;

public class DuplicateEmailException extends Exception
{
    public DuplicateEmailException(String msg)
    {
        super(msg);
    }
}
