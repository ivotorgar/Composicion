public class Lampara {

    private String estilo;
    private Boolean bateria;
    private int calificacion;

    public  Lampara(String estilo, Boolean bateria, int calificacion){
        this.estilo = estilo;
        this.bateria = bateria;
        this.calificacion = calificacion;
    }

    public void  encender(){
        System.out.println("La Lampara se ha encendido");
    }

    public  String getEstilo(){
        return estilo;
    }
    public boolean hayBateria(){
        return bateria;
    }
    public  int getCalificacion(){
        return calificacion;
    }

}
