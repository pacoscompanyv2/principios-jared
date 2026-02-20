

/**
 * Class Main
 */
public class Main {

  //
  // Fields
  public static void main(String []args){
    
       Animal pe = new Perro();
         pe.mover();
       // Sonido pe1= new Perro();
            //pe1.hacerSonido();
         ((Perro)pe).hacerSonido();

         Animal ga = new Gato();
         ga.mover();
         ((Gato)ga).hacerSonido();

         

  }


}
