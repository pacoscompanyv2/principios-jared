public class Television {

    // Atributos
    public String forma;
    protected String marca;
    private String tamano;
    private String calidadDeVideo;

    // Constructor correcto (SIN void)
    public Television(String formal, String tamanol, String calidaddevideo, String marca) {
        this.forma = formal;
        this.tamano = tamanol;
        this.calidadDeVideo = calidaddevideo;
        this.marca = marca;
        System.out.println("Construyo una television");
    }

    // Métodos
    public void apagada() {
        System.out.println("Television apagada");
    }

    public void prendida() {
        System.out.println("Television encendida");
    }

    // Getters y Setters
    public void setForma(String newVar) {
        forma = newVar;
    }

    public String getForma() {
        return forma;
    }

    public void setMarca(String newVar) {
        marca = newVar;
    }

    public String getMarca() {
        return marca;
    }

    public void setTamano(String newVar) {
        tamano = newVar;
    }

    public String getTamano() {
        return tamano;
    }

    public void setCalidadDeVideo(String newVar) {
        calidadDeVideo = newVar;
    }

    public String getCalidadDeVideo() {
        return calidadDeVideo;
    }
}

