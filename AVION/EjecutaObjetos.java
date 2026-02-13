public class EjecutaObjetos {

    public static void main(String[] args) {

        Avion a1 = new Avion("Aeromexico", "2 motores", "900 km/h", "180 pasajeros");

        a1.acelerar();
        a1.elevarse();
        a1.desacelerar();
        a1.aterrizar();
    }
}

