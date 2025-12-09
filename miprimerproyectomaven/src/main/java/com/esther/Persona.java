package com.esther;
/**
 * Esta clase es muy importante
 */
public class Persona {
    private String nombre;
    private String apellido;

    public Persona(String nombre, String apellido) {
        this.nombre = nombre;
        this.apellido = apellido;
    }
/**
 * Esto es un método factory que sirve para crear una persona a
 * partir de un String separado por comas
 * @param personaString String separado por comas
 * @return retorna una Persona o lanza IllegalException
 */
    public static Persona fromCSVString(String personaString){
        String[] trozos=personaString.split(",");
        if(trozos.length !=2){
            throw new IllegalArgumentException("Formato incorrecto para crear una Persona desde CSV: "+personaString);
        } else{
            return new Persona(trozos[0], trozos[1]);
        }
    }
    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }
}
