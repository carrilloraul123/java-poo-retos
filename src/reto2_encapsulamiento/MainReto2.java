package reto2_encapsulamiento;

public class MainReto2 {

    public static void main(String[] args) {

        // Creamos un objeto Persona
        Persona persona = new Persona("Raúl", 25);

        // Mostramos información
        persona.saludar();

        // Intentamos cambiar la edad a un valor inválido
        persona.setEdad(-5);

        // La edad no cambia porque es inválida
        persona.saludar();

        // Ahora cambiamos la edad correctamente
        persona.setEdad(30);

        // Verificamos que sí cambió
        persona.saludar();
    }
}
