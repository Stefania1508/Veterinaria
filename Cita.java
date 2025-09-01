
public class Cita {
    String fecha;
    String hora;
    String motivo;

    public Cita(String fecha,String hora,String motivo){
        this.fecha = fecha;
        this.hora = hora;
        this.motivo = motivo;
    }

    public void MostrarInfor(){
        System.out.println("Fecha:" + fecha);
        System.out.println("Hora:" + hora);
        System.out.println("Motivo:" + motivo);
    }
    
}
