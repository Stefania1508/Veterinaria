public class Veterinaria {
    public static void main(String[] args) {
        Mascota Mascota1 = new Mascota("Alaska","Perro",1);
        Mascota Mascota2 = new Mascota("Estrella","Gato",2);
        Mascota Mascota3 = new Mascota("Tom","Gato",1);

        Cita c1 = new Cita("15/08/2025","11:00AM","Vacunacion");
        Cita c2 = new Cita("25/08/2025","12:00PM","Operacion");
        Cita c3 = new Cita("05/08/2025","02:00PM","Vacunacion");

        System.out.println("Cita para: " + Mascota1.nombre + " (" + Mascota1.tipoAnimal + ") " + "el " + c1.fecha + " a las " + c1.hora + " por " + c1.motivo);
        System.out.println("Cita para: " + Mascota2.nombre + " (" + Mascota2.tipoAnimal + ") " + "el " + c2.fecha + " a las " + c2.hora + " por " + c2.motivo);
        System.out.println("Cita para: " + Mascota3.nombre + " (" + Mascota3.tipoAnimal + ") " + "el " + c3.fecha + " a las " + c3.hora + " por " + c3.motivo);
    }

}
