public class MaquinaSoldar {
    private String marca;
    private String modelo;
    private int potencia;
    private String[] metales;

    public MaquinaSoldar(String marca, String modelo, int potencia, String[] metales) {
        this.marca = marca;
        this.modelo = modelo;
        this.potencia = potencia;
        this.metales = metales;
    }

    public void soldar(String metal) {
        boolean puede = false;
        for (String m : metales) {
            if (m.equalsIgnoreCase(metal)) {
                puede = true;
                break;
            }
        }
        if (puede) {
            System.out.println("La máquina de soldar " + marca + " " + modelo + " suelda el " + metal + ".");
        } else {
            System.out.println("La máquina de soldar " + marca + " " + modelo + " no puede soldar " + metal + ".");
        }
    }
}