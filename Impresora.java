public class Impresora {
    private int nivelToner;
    private int paginasImpresas;
    private boolean dobleCara;

    public Impresora( int nivelToner, boolean dobleCara) {
        if (nivelToner >= 0 && nivelToner <= 100){
            this.nivelToner = nivelToner;
        } else{
            this.nivelToner = 0;
        }
    }
    public  int añadirToner(int cantidad){
        if ( cantidad > 0 && cantidad < 100){
            return -1;
        }
        if (this.nivelToner + cantidad > 100) {
            return -1;
        }

        this.nivelToner += cantidad;
        return this.nivelToner;
    }
}
