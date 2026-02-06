package reto2_encapsulamiento;

public class Persona {

    // Atributos privados: nadie puede acceder directamente
    private String nombre;
    private int edad;

    // Constructor: obliga a crear una persona con datos iniciales
    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        setEdad(edad); // usamos el setter para validar desde el inicio
    }

    // Getter: permite LEER la edad
    public int getEdad() {
        return edad;
    }

    // Setter: permite MODIFICAR la edad de forma controlada
    public void setEdad(int edad) {
        if (edad > 0) {
            this.edad = edad;
        } else {
            System.out.println("Edad inválida. Debe ser mayor que 0.");
        }
    }

    // Getter para el nombre
    public String getNombre() {
        return nombre;
    }

    // Metodo de comportamiento
    public void saludar() {
        System.out.println(
                "Hola, mi nombre es " + nombre + " y tengo " + edad + " años"
        );
    }
}
