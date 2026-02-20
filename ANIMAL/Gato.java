

/**
 * Class Gato
 */
public class Gato extends Animal implements Sonido {

  //
  // Fields
  //

  
  //
  // Constructors
  //
  public Gato () { }

  public Gato (String nombre){
      super(nombre);
  }
  
  //
  // Methods
  


  /**
   */
  @Override
  public void mover()
  {
    System.out.println("el gato se mueve lento");
  }


  /**
   */
  @Override
  public void hacerSonido()
  {
    System.out.println("el gato dice miau");
  }


}
