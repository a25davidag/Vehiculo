public class Coche extends Vehiculo {
    private int puertas;

    public Coche(int ruedas, String color, boolean motor, int puertas) {
        super(ruedas, color, motor);
        this.puertas = puertas;
    }

    public int getPuertas() {
        return puertas;
    }

    public void setPuertas(int puertas) {
        this.puertas = puertas;
    }
    @Override
    public void girar (){
        System.out.println("Estoy girando el volante");
    }
}
