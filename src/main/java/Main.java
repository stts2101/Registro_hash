//import java.util.Arrays;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        TablaHash listaUsuarios = new TablaHash();
        menu(listaUsuarios);
    }

    private static boolean menu(TablaHash t){
        int fin = -1;
        Scanner teclado = new Scanner(System.in);
        do {
            System.out.println(" 3. eliminar usuario \n " +
                    "2. agregar Usuario \n" +
                    "1. iniciar sesion \n" +
                    "0. Salir");
            String op = teclado.nextLine();
            if(op.length()!=1 ||!op.matches("-?\\d+(\\.\\d+)?")){
                System.out.println("Opcion invalida.");
                continue;
            }
            fin = Integer.parseInt( op );
            if (fin == 1){
                inicioSesionMenu(t);
            }
            else if (fin == 2){
                agregarMenu(t);
            }
            else if (fin == 3){
                eliminarMenu(t);
            }

        }while (fin!=0);
        return true;
    }
    private static void agregarMenu(TablaHash t){
        Scanner teclado = new Scanner(System.in);
        String usuario;
        String password;
        System.out.println("Registrar usuario:");
        usuario = teclado.nextLine();
        System.out.println("Asignar contraseña: ");
        password = teclado.nextLine();
        t.agregarDato(usuario,password);

    }
    private static void eliminarMenu(TablaHash t){
        Scanner teclado = new Scanner(System.in);
        String usuario;
        System.out.println("Eliminar usuario:");
        usuario = teclado.nextLine();
        t.eliminarRegistro(usuario);
    }
    private static void inicioSesionMenu(TablaHash t){
        Scanner teclado = new Scanner(System.in);
        System.out.println("Usuario inicio sesion; ");
        String user2 = teclado.nextLine();
        System.out.println("contraseña cuenta: ");
        String pass2 = teclado.nextLine();
        t.inicioSesion(user2, pass2);
    }



}
