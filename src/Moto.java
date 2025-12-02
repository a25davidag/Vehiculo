public class Moto extends Vehiculo {

    private boolean manillar = true;

    public Moto(int ruedas, String color, boolean motor) {
        super(ruedas, color, motor);
    }

    public Moto(int ruedas, String color, boolean motor, boolean manillar) {
        super(ruedas, color, motor);
        this.manillar = manillar;
    }

    public boolean isManillar() {
        return manillar;
    }

    public void setManillar(boolean manillar) {
        this.manillar = manillar;
    }

    @Override
    public void girar(){
        if(manillar){
            System.out.println("estoy girando el manillar");
        }else {
            System.out.println("No gira por que no tiene manillar");
        }
    }

}
