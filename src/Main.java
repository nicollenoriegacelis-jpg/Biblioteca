public class Main {
    public static void main(String[] args) {

        Biblioteca L1 = new Biblioteca("Cien años de soledad" , "Gabriel Garcia Marquez" , 5 , true );
        L1.biblioteca();

        Biblioteca L2 = new Biblioteca("la voragine" , "Jose Eustacion Rivera" , 0, false);
        L2.biblioteca();

        Biblioteca L3 = new Biblioteca();
        L3.titulo("Nombre del libro");
        L3.autor("autor");
        L2.copias(  20 ,  15 );
        System.out.println("Disponibilidad: " + L3.disponible());
    }
}