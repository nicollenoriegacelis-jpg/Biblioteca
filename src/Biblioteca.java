import java.sql.SQLOutput;

public class Biblioteca {

    private String titulo;
    private String autor;
    private int cantidadDisponible;
    private boolean estado; // true = disponible, false = no disponible

  //CONSTRUCTOR VACIO

    public Biblioteca() {
    }

  //CONSTRUCTOR CON PARAMETROS

    public Biblioteca(String titulo, String autor, int cantidadDisponible, boolean estado) {
        this.titulo = titulo;
        this.autor = autor;
        this.cantidadDisponible = cantidadDisponible;
        this.estado = estado;
    }

  //GETTER AND SETTER

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getCantidadDisponible() {
        return cantidadDisponible;
    }

    public void setCantidadDisponible(int cantidadDisponible) {
        this.cantidadDisponible = cantidadDisponible;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    //TO STRING
    @Override
    public String toString() {
        return "Biblioteca{" +
                "titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", cantidadDisponible=" + cantidadDisponible +
                ", estado=" + estado +
                '}';
    }

    public void biblioteca(){
        System.out.println("titulo"+ this.getTitulo());
        System.out.println("autor"+ this.getAutor());
        System.out.println("cantidadDisponible"+ this.getCantidadDisponible());
        System.out.println("estado"+ this.estado);

    }
    public void titulo(String titulo){
        this.titulo = titulo;
        System.out.println("titulo:" + titulo);
    }

    public void autor (String autor){
        this.autor = autor;
        System.out.println("autor:" + autor);
    }
       public void copias (int inventario, int prestar){
        this.cantidadDisponible = inventario - prestar;
           System.out.println("prestados" + prestar);
           System.out.println("disponibles" + cantidadDisponible);
       }
       public boolean disponible (){
        return cantidadDisponible<0;
       }




}
