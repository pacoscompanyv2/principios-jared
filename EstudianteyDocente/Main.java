

/**
 * Class Main
 */
public class Main {

  //
  // Fields
  //

  
  //
  // Constructors
  //
  public Main () { };
  
  //
  // Methods
  //


  //
  // Accessor methods
  //

  //
  // Other methods
  //

  /**
   */
  public static void main(String[] args) {
    
   Estudiante es= new Estudiante("Jared", 19, "masculino",
    24021109, 9.0, "Software");
    
  es.mostrarDatos();
  es.datosDeAlumno();

Docente ws = new Docente("mati", 60, "masculino", 1, 48398434.0, "jefe");
ws.mostrarDatos();
ws.datosDocente();
  }


}
