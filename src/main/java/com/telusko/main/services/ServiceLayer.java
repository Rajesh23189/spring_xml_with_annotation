package com.telusko.main.services;

import org.springframework.stereotype.Service;

@Service("service") //Inside Id Bean I
public class ServiceLayer {

    public ServiceLayer()
    {
        System.out.println("ServiceLayer Bean Created");
    }
}
