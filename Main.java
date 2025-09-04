public class Main {
    public static void main(String[] args){
        Vehiculo Vehiculo1 = new Vehiculo("Mercedes-Benz" , "Clasea");
        Velero Velero1 = new Velero("Sloop", "Dufour" , "dos");
        Skate Skate1 = new Skate("8.25", "Pentada" , "Independent");

        System.out.println("===informacion vehiculo===");
        Vehiculo1.mostrarinfo();
        
        System.out.println("===informacion Velero===");
        Velero1.mostrarinfo();
        
        System.out.println("===informacion Skate===");
        Skate1.mostrarinfo();
        
    }
}