

/**
 * Class SistemaAlertas
 */
public class SistemaAlertas extends SMSNotificacion {

  //
  // Fields
  //

  
  //
  // Constructors
  //
  public SistemaAlertas () { };
  
  //
  // Methods
  //


  //
  // Accessor methods
  //

  //
  // Other methods
  //

  
  public static void main(String[] args) {
    Notificacion email = new EmailNotificacion(" ¡¡Bienvenido!!"," userEmail.com");
      ((EmailNotificacion)email).enviar();
    email.registrarLog();
      SMSNotificacion sms = new SMSNotificacion("Tú codigo es 1234 ", "+522711938288");
       sms.enviar();
       sms.registrarLog();
  }


}
