public class Skate extends Vehiculo {
    private String marcatrucks;
    
    public Skate(String modelo , String marca , String marcatrucks) {
    super(marca, modelo);
    this.marcatrucks = marcatrucks;
    }
    public void mostrarinfo(){
        super.mostrarinfo();
        System.out.println("Marca trucks:" + marcatrucks);
    }
}