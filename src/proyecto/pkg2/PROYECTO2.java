package proyecto.pkg2;

/**
 *
 * @author Arnold Patu
 */
import java.util.Scanner;
public class PROYECTO2 {
    public static void main(String[] args) {
        int n1,n2,n3,suma;
        Scanner lectura=new Scanner(System.in);
        //entrada
        System.out.print("Ingrese numero 1: ");
        n1=lectura.nextInt();
        System.out.print("Ingrese numero 2: ");
        n2=lectura.nextInt();
        System.out.print("Ingrese numero 3: ");
        n3=lectura.nextInt();
        //proceso
        suma=n1+n2+n3;
        //salida
        System.out.println("La suma es: "+suma);
    }
    
}
