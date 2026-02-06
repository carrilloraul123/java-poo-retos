package reto1_persona;

public class Persona {
    private String nombre;
    private int edad;

    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad =edad;
    }
    public void saludar() {
        System.out.println("Hola mi nombre es:" + nombre + " y tengo " + edad + " años");
    }
}

/* Frase clave para que lo entiendas PARA SIEMPRE

Una clase describe,
un objeto existe,
el constructor crea,
los métodos actúan,
los atributos definen.
*/
