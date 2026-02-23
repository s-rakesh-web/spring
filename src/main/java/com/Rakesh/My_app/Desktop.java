package com.Rakesh.My_app;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary  // When there is a confusion btw two class which was implemented from same class this primary shows which class object to use.
public class Desktop implements Computer {

    public void compile(){
        System.out.println("Running with lots of error but faster");
    }
}
