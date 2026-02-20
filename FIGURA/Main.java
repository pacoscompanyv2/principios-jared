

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
   Cuadrado c1= new Cuadrado();
   Circulo ci1= new Circulo();

   Forma [] fa = {c1,ci1}; 

   for ( Forma x : fa){
    x.dibujar();
   }
  }


}
