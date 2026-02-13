/**
 * Class Persona
 */
public class Persona {

  // Atributos
  private int edad;
  private String nombre;

  // Constructor vacío
  public Persona() { }

  // Constructor con parámetros
  public Persona(String nombre, int edad) {
    this.nombre = nombre;
    this.edad = edad;
  }

  // Setters y Getters
  public void setEdad(int edad) {
    this.edad = edad;
  }

  public int getEdad() {
    return edad;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }

  public String getNombre() {
    return nombre;
  }

  // Método saludar
  public void saludar() {
    System.out.println("Hola, me llamo " + nombre + " y tengo " + edad + " años.");
  }
}

