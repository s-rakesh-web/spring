package com.Rakesh.My_app;

import org.springframework.stereotype.Component;

@Component
public class laptop implements Computer {

    public void compile(){
        System.out.println("Running with lots of error");
    }
}
