
import java.util.*;


/**
 * Class Universidad
 */
public class Universidad {

  //
  // Fields
  //

  private String uni;
  private List<Profesor> profesores;
  
  //
  // Constructors
  //
  public Universidad () { };
  
  //

  public Universidad(String uni, List<Profesor> profesores) {
    this.uni= uni;
    this.profesores=profesores;
  }

  public void mostrarProfesores()
  {
    System.out.println("PROFESORES EN "+uni);

    for ( Profesor p : profesores){
      System.out.println("Nombre: "+p.getNombre()+" "+"Especialidad: "+p.getEspecialidad());
    }
     

  }
 


}
