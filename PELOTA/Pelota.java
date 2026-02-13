public class Pelota {

    // Atributos
    public String forma;
    public String tipo;
    protected String material;
    private String color;

    // Constructor correcto
    public Pelota(String formal, String colorl, String materiall, String tipol) {
        this.forma = formal;
        this.color = colorl;
        this.material = materiall;
        this.tipo = tipol;
        System.out.println("Construyo una pelota");
    }

    // Métodos
    public void botar() {
        System.out.println("La pelota esta botando");
    }

    public void desinflar() {
        System.out.println("Pelota ya se desinflo");
    }

    // Getters y Setters
    public void setForma(String newVar) {
        forma = newVar;
    }

    public String getForma() {
        return forma;
    }

    public void setTipo(String newVar) {
        tipo = newVar;
    }

    public String getTipo() {
        return tipo;
    }

    public void setMaterial(String newVar) {
        material = newVar;
    }

    public String getMaterial() {
        return material;
    }

    public void setColor(String newVar) {
        color = newVar;
    }

    public String getColor() {
        return color;
    }
}

