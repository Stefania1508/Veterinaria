public class Mascota {
    String nombre;
    String tipoAnimal;
    Integer edad;  

    public Mascota(String nombre,String tipoAnimal,Integer edad){
    this.nombre = nombre;
    this.tipoAnimal = tipoAnimal;
    this.edad = edad;
    }

    public void MostrarInfo(){
        System.out.println("Nombre:" + nombre);
        System.out.println("Tipo de Animal" + tipoAnimal);
        System.out.println("Edad:" + edad);
    }

}


