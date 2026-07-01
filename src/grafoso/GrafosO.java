package grafoso;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class GrafosO {

    public static void main(String[] args) {
        Scanner Entrada = new Scanner(System.in);
        int x = 0;
        grafo A = new grafo();
        
        
        do {
            System.out.println("\nMenu De Opciones: \n"
                    + "1.Ingresar grafo.\n"
                    + ""
                    );
            x = Entrada.nextInt();
            switch (x) {
                case 1 :
                    A.Ingresar();
                    break;
                case 2 :
                    
                    
                   
                    
                /*    int num = 0;
                    System.out.println("\n\tDistancia Minima");
                    System.out.print("Numero de nodos que tiene el grafo a resolver? ");//Podemos cambiar estos ingresos por el envio de los datos que ya tenemos
                    do {                        
                        try {
                            InputStreamReader l1 = new InputStreamReader(System.in);
                            BufferedReader l2 = new BufferedReader(l1);
                            num = Integer.valueOf(l2.readLine()).intValue();
                        } 
                        catch (IOException e) {
                            System.out.println("Error: "+e);
                            System.out.println("Ingresa el Numero de nodos que tiene el grafo a resolver: ");
                        }
                        catch (NumberFormatException e2){
                            System.out.println("Error: "+e2);
                            System.out.println("Ingresa el Numero de nodos que tiene el grafo a resolver: ");
                        }
                        if (num<3 || num>26){
                        System.out.print(" * El numero de nodos debe estar entre 3 y 26 ");
                        }
                    } while (num<3 || num > 26);
                  //  DistMin B = new DistMin(num);*/
                default:
                    System.out.println("Numero errado");
            }
        } while (x != 10);

    }

}
