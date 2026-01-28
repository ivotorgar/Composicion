class Coche {
    private Motor motor;
    private Rueda rueda;

    public Coche() {
        this.motor = new Motor();
        this.rueda = new Rueda();
    }

    // Getters
    public Motor getMotor() {
        return motor;
    }

    public Rueda getRueda() {
        return rueda;
    }
}
