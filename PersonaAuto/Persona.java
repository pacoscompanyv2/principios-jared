public class Persona{
 
public  Persona(){}
 public String nombre;
public Auto auto;

public Persona(String nombre, Auto auto){
this.nombre= nombre;
this.auto=auto;


}

public void mostrarAuto(){
    System.out.println(nombre+" tiene un "+auto.getAuto());
}




}