package com.example.weblogicejbtest;

import javax.ejb.Stateless;

@Stateless
public class HelloBean {

    public String hello() {
        return "Hello from EJB!";
    }
}
