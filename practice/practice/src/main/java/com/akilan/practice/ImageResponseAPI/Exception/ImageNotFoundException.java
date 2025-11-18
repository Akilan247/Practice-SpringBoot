package com.akilan.practice.ImageResponseAPI.Exception;

public class ImageNotFoundException extends Exception {

    public ImageNotFoundException(){
        super();
    }
    public ImageNotFoundException(String msg){
        System.out.println(msg);
    }
}
