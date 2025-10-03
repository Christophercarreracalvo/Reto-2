public class Persona {
    private String nombre;
    private String apellidos;
    private Pasaporte pasaporte;
    private Mascota mascota;
    private MaquinaSoldar maquina;

    public Persona(String nombre, String apellidos, Pasaporte pasaporte) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.pasaporte = pasaporte;
    }

    public void sacarPasaporte(Pasaporte p) {
        this.pasaporte = p;
    }

    public void tomarVuelo(String destino) {
        if (pasaporte != null && pasaporte.isEstaVigente()) {
            System.out.println(nombre + " " + apellidos + " toma un vuelo a " + destino + ".");
        } else {
            System.out.println(nombre + " " + apellidos + " no puede tomar el vuelo, ya que su pasaporte no está vigente.");
        }
    }

    public void adoptarMascota(Mascota mascota) {
        this.mascota = mascota;
    }

    public void jugar() {
        if (mascota != null) {
            mascota.jugar();
        } else {
            System.out.println(nombre + " no tiene mascota para jugar.");
        }
    }

    public void setMaquinaSoldar(MaquinaSoldar maquina) {
        this.maquina = maquina;
    }

    public void soldar(String metal) {
        if (maquina != null) {
            maquina.soldar(metal);
        } else {
            System.out.println(nombre + " no tiene una máquina de soldar.");
        }
    }
}