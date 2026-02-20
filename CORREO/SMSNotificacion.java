

/**
 * Class SMSNotificacion
 */
public class SMSNotificacion extends Notificacion  implements Envia{

  //
  // Fields
  //

  
  //
  // Constructors
  //
  public SMSNotificacion () { }

  public SMSNotificacion(String mensaje, String destinatario){
    super(mensaje, destinatario);
  }


  /**
   */
  @Override
  public void enviar()
  {
    System.out.println("enviando SMS al número "+mensaje+destinatario);
  }


}
