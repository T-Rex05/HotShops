package com.example.hotaccount.exception;

public class AccountNotExistedException extends Exception{




    public AccountNotExistedException(String s){
        super(s);
    }


    public AccountNotExistedException(Integer fromAccountId) {
    }
} 