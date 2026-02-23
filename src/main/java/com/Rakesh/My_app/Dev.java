package com.Rakesh.My_app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;


@Component
//@Qualifier("laptop")  // when we use qualifier this will use the specified class when there are two class with same function name extracted  from same interface.

public class Dev {
    @Autowired //field injection
    Computer comp;
//    public Dev(laptop laptop){
//        this.laptop=laptop;           constructor injection
//    }


//    @Autowired
//    public void setLaptop(laptop laptop){
//        this.laptop=laptop;                  setter injection
//    }


    public void Debug() {

        comp.compile();
        System.out.println("Debugging something");
    }
}
