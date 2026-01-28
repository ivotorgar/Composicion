public class Cama {
    private String estilo;
    private int almohadas;
    private int sabanas;
    private int colcha;
    private int altura;

    public  Cama (String estilo, int almohadas, int sabanas, int colcha, int altura){
        this.estilo = estilo;
        this.almohadas = almohadas;
        this.sabanas = sabanas;
        this.colcha = colcha;
        this.altura = altura;
    }

    public void hacer() {
        System.out.println("La cama se ha hecho");
    }

    public String getEstilo() {
        return estilo;
    }

    public int getAlmohadas() {
        return almohadas;
    }

    public int getAltura() {
        return altura;
    }

    public int getSabanas() {
        return sabanas;
    }

    public int getColcha() {
        return colcha;
    }
}
