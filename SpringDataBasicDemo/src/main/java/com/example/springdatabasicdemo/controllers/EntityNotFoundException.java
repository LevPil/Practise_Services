package com.example.springdatabasicdemo.controllers;

public class EntityNotFoundException extends RuntimeException{

    EntityNotFoundException(Integer id){
        super("Entity with id "+ id +" not found");
    }

}
