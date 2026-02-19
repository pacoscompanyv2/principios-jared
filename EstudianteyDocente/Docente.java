

/**
 * Class Docente
 */
public class Docente extends Persona {

  //
  // Fields
  //

  public int idTrabajador;
  public double salario;
  public String departamentos;
  
  //
  // Constructors
  //
  public Docente () { }
  public Docente(String nombre, int edad, String sexo,int idTrabajador, double salario, String departamentos){
    super(nombre, edad,sexo);
    this.idTrabajador= idTrabajador;
    this. salario= salario;
    this.departamentos= departamentos;
  }
  
  //
  // Methods
  //


  //
  // Accessor methods
  //

  public void datosDocente()
  {
    System.out.println("el id del trabajador es "+ idTrabajador);
    System.out.println("el salario del trabajador es "+salario);
    System.out.println("el departameno es " +departamentos);
  }


}
