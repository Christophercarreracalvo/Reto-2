public class Main {
    public static void main(String[] args) {
        // Crear pasaportes
        Pasaporte pasaporte1 = new Pasaporte("12345", "Costarricense", "2020-01-01", "2030-01-01", true);
        Pasaporte pasaporte2 = new Pasaporte("67890", "Costarricense", "2010-01-01", "2020-01-01", false);

        // Crear personas
        Persona persona1 = new Persona("Romario", "Salas Cerdas", pasaporte1);
        Persona persona2 = new Persona("Daniela", "Gomez Soto", pasaporte2);

        // Crear mascota
        Mascota mascota = new Mascota("Firulais", "Perro", 3);
        persona1.adoptarMascota(mascota);
        persona2.adoptarMascota(mascota);

        // Crear máquina de soldar
        String[] metales = {"hierro", "acero"};
        MaquinaSoldar maquina = new MaquinaSoldar("Miller Electric", "ME123X", 5000, metales);
        persona1.setMaquinaSoldar(maquina);

        // Ejemplos
        persona1.tomarVuelo("España");
        persona2.tomarVuelo("Alemania");

        persona1.jugar();
        persona2.jugar();

        persona1.soldar("hierro");
        persona1.soldar("titanio");
    }
}