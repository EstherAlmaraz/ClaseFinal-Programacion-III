package com.esther;

import com.google.gson.Gson;

public class Main {
    public static void main(String[] args) {
       Gson gson=new Gson();
       Persona p=new Persona("Álvaro","Lozano");
       String personJSON=gson.toJson(p);
       System.out.println("Persona en formato JSON: "+personJSON);
    }
}