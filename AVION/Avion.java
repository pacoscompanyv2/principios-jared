public class Avion {

    // Atributos
    public String aerolinea;
    public String capacidad;
    protected String velocidad;
    private String cantidadMotores;

    // Constructor correcto
    public Avion(String aerolineal, String cantidaddemotores, String velocidadl, String capacidadl) {
        this.aerolinea = aerolineal;
        this.cantidadMotores = cantidaddemotores;
        this.velocidad = velocidadl;
        this.capacidad = capacidadl;
        System.out.println("Construyo un avión");
    }

    // Métodos
    public void acelerar() {
        System.out.println("El avion acelero");
    }

    public void elevarse() {
        System.out.println("El avion se elevo");
    }

    public void desacelerar() {
        System.out.println("El avion desacelero");
    }

    public void aterrizar() {
        System.out.println("El avion aterrizo");
    }

    // Getters y Setters
    public void setAerolinea(String newVar) {
        aerolinea = newVar;
    }

    public String getAerolinea() {
        return aerolinea;
    }

    public void setCapacidad(String newVar) {
        capacidad = newVar;
    }

    public String getCapacidad() {
        return capacidad;
    }

    public void setVelocidad(String newVar) {
        velocidad = newVar;
    }

    public String getVelocidad() {
        return velocidad;
    }

    public void setCantidadMotores(String newVar) {
        cantidadMotores = newVar;
    }

    public String getCantidadMotores() {
        return cantidadMotores;
    }
}

