

/**
 * Class EmailNotificacion
 */
public class EmailNotificacion extends Notificacion implements Envia {

  //
  // Fields
  //

  
  //
  // Constructors
  //
  public EmailNotificacion () { }

  public EmailNotificacion(String mensaje, String destinatario){
    super(mensaje, destinatario);
  }


  /**
   */
  @Override
  public void enviar(){
    System.out.println("enviando Email a "+ mensaje+destinatario);
     
  }


}
