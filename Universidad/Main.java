import java.util.ArrayList;
import java.util.List;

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
  Profesor p1 = new Profesor("Jared", "mate");  
    Profesor p2 = new Profesor("DIEGO","GEI");

    List<Profesor> listaProfesores = new ArrayList<>();
    listaProfesores.add(p1);
    listaProfesores.add(p2);

    Universidad uni = new Universidad("USBI", listaProfesores);

    uni.mostrarProfesores();
 }


}
