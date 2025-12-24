package com.springcore.ci;


//Constructor Injecting
public class ConstructorInjecting {
    private String name;
    private int personId;


    //Parametrized Constructor
    public ConstructorInjecting(String name, int personId){
        this.name=name;
        this.personId=personId;

    }

    @Override
    public String toString() {
        return this.name+" : "+this.personId;
    }
}
