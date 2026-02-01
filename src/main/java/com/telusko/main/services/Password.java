package com.telusko.main.services;

public class Password {

    private String algo;
    public Password(String algo)
    {
        System.out.println("Password Bean Created");
    }

    public void passWordAlgoUsed()
    {
        System.out.println("The Algorithm Used For Password Is "+algo);
    }
}
