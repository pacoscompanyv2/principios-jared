

/**
 * Class Animal
 */
public  abstract class Animal {

  //
  // Fields
  //

  protected String nombre;
  
  //
  // Constructors
  //
  public Animal () { }

  public Animal (String nombre){
    this.nombre= nombre;
  }


  public String getNombre(){
    return nombre;
  }

  public void  mover(){
    
  }
  
  


}
