

/**
 * Class Perro
 */
public class Perro extends Animal implements Sonido {

  //
  // Fields
  //

  
  //
  // Constructors
  //
  public Perro () { };

  public Perro( String nombre)
  {
    super(nombre);
  }
 

  /**
   */
  @Override
  public void mover()
  {
    System.out.println("el perro se mueve rapido");
  }


  /**
   */
  @Override
  public void hacerSonido(){
    System.out.println("el perro dice guao guao");
  }


}
