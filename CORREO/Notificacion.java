

/**
 * Class Notificacion
 */
public abstract class Notificacion {

  //
  // Fields
  //

  protected String mensaje;
  protected String destinatario;
  
  //
  // Constructors
  //
  public Notificacion () { }

  public Notificacion( String mensaje, String destinatario){
    this.mensaje= mensaje;
    this.destinatario= destinatario;

  } 

  public void registrarLog(){
    System.out.println("se registra");
  }
    
}
