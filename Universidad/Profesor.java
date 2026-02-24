


/**
 * Class Profesor
 */
public class Profesor {

  //
  // Fields
  //

  private String nombre;
  private String especialidad;
  
  //
  // Constructors
  //
  public Profesor () { };

  public Profesor(String nombre, String especialidad){
this.nombre=nombre;
this.especialidad=especialidad;
  }
  
 
  public String getEspecialidad(){
    return especialidad;
  }

  public String getNombre(){
    return nombre;
  }


}
