package com.DesafioClient.demo.services.excepitions;

public class ResourceNotFoundExcepition extends RuntimeException{

    public ResourceNotFoundExcepition(String msg){
        super(msg);
    }
}
