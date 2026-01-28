public class MainEncapsulacion {

    public static void main(String[] args) {

        Impresora impresora = new Impresora(50, true);

        System.out.println("Nivel de tóner tras añadir: " + impresora.añadirToner(30));
    }
}

