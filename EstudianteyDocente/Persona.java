

/**
 * Class Persona
 */
public class Persona {

  //
  // Fields
  //

  public String nombre;
  public int edad;
  public String sexo;
  
  //
  // Constructors
  //
  public Persona () { }

  public Persona( String nombre, int edad, String sexo){
    this.nombre= nombre;
    this.edad= edad;
    this.sexo=sexo;

  }
  
  //
  // Methods
  //


  //
  // Accessor methods
  //

  /**
   * Set the value of nombre
   * @param newVar the new value of nombre
   */
  
  /**
   * Get the value of nombre
   * @return the value of nombre
   */

  
  
  

 
  public void mostrarDatos()
  {
    System.out.println(" el nombre es "+nombre);
    System.out.println(" la edad es " +edad);
    System.out.println("el sexo es "+sexo);
  }


}
