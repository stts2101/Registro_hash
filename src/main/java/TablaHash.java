import java.util.ArrayList;
import java.util.Comparator;
import java.util.Objects;

public class TablaHash {
    // funcion hash será suma de ASCII values.

    private String[] keys;
    private  String[] data;
    private int capacidad = 5000;


    public TablaHash() {
        this.keys = new String[capacidad];
        this.data = new String[capacidad];
    }

    public void agregarDato(String s, String data){
        int m = hashFuntion(s);
        if ( !isUsuarioRegistrado(s) ){
            this.keys[m] = s;
            this.data[m] = data;
            System.out.println(" Registro completo.");
        }
    }
    public static int hashFuntion(String s){
        int n  = 0;
        for (char c:s.toCharArray()){
            n+= (int) c;
        }
        return n%1009;
    }
    public boolean isUsuarioRegistrado(String s){
//        if (keys[])
        int n = hashFuntion(s);
        if (keys[n] == null || Objects.equals(keys[n], "**")){
            return false;
        }
        return true;

    }

    public boolean inicioSesion(String s, String p){
        if (!isUsuarioRegistrado(s)){
            return false;
        }
        int m = hashFuntion(s);
        if (data[m].equals(p)){
            System.out.println( "Logged in." );
            return true;
        }
        System.out.println("Contraseña incorrecta");
        return false;
    }
    public void eliminarRegistro(String s){
        int n = hashFuntion(s);
        if (!isUsuarioRegistrado(s)){
            System.out.println( " Usuario no existe" );
            return;
        }
        keys[n] = "**";
        data[n] = "**";
        System.out.println("Usuario Eliminado");
    }

}
