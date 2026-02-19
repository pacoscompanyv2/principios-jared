

/**
 * Class Estudiante
 */
public class Estudiante extends Persona {

  //
  // Fields
  //

  public int matricula;
  public double promedio;
  public String licenciatura;
  
  //
  // Constructors
  //
  public Estudiante () { }
  public Estudiante( String nombre, int edad, String sexo,int matricula, double promedio, String licenciatura){
    super(nombre, edad, sexo);
    this.matricula= matricula;
    this. promedio= promedio;
    this.licenciatura= licenciatura;
  }
  
  //
  // Methods
  //


  //
  // Accessor methods
  //

  public void datosDeAlumno()
  {
    System.out.println("la matricula es "+ matricula);
    System.out.println("el promedio es " + promedio);
    System.out.println("la licenciatura es "+ licenciatura);
  }


}
