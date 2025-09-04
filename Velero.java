public class Velero extends Vehiculo {
    private String numvelas;
    
    public Velero(String modelo , String marca , String numvelas) {
    super(marca, modelo);
    this.numvelas = numvelas;
    }
    public void mostrarinfo(){
        super.mostrarinfo();
        System.out.println("Numero de velas:" + numvelas);
    }
}