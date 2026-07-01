package grafoso;

/*import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;*/
public class DistMin {

    public String algoritmoFloyd(long[][] mAdy) {
        int vertices = mAdy.length;
        long matrizAdyacencia[][] = mAdy;
        String caminos[][] = new String[vertices][vertices];
        String caminosAuxiliares[][] = new String[vertices][vertices];
        String caminoRecorrido = "", cadena = "", caminitos = "";
        int i, j, k;
        float temporal1, temporal2, temporal3, temporal4, minimo;
        // Inicializamos las matrices caminos y caminos auxiliares
        for (i = 0; i < vertices; i++) {
            for (j = 0; j < vertices; j++) {
                caminos[i][j] = "";
                caminosAuxiliares[i][j] = "";
            }
        }
        for (k = 0; k < vertices; k++) {
            for (i = 0; i < vertices; i++) {
                for (j = 0; j < vertices; j++) {
                    temporal1 = matrizAdyacencia[i][j];
                    temporal2 = matrizAdyacencia[i][k];
                    temporal3 = matrizAdyacencia[k][j];
                    temporal4 = temporal2 + temporal3;
                    //Encontrando al minimo
                    minimo = Math.min(temporal1, temporal4);
                    if (temporal1 != temporal4) {
                        if (minimo == temporal4) {
                            caminoRecorrido = "";
                            caminosAuxiliares[i][j] = k + "";
                            caminos[i][j] = caminosR(i, k, caminosAuxiliares, caminoRecorrido) + (k + 1);
                        }
                    }
                    matrizAdyacencia[i][j] = (long) minimo;
                }
            }
        }
        //agregando el camino a cadena
        for (i = 0; i < vertices; i++) {
            for (j = 0; j < vertices; j++) {
                cadena = cadena + "{" + matrizAdyacencia[i][j] + "}";
            }
            cadena = cadena + "\n";
        }

        for (i = 0; i < vertices; i++) {
            for (j = 0; j < vertices; j++) {
                if (matrizAdyacencia[i][j] != 1000000000) {
                    if (i != j) {
                        if (caminos[i][j].equals("")) {
                            caminitos += "De (" + (i + 1) + "--->" + (j + 1) + ") Irse por...(" + (i + 1) + ", " + (j + 1) + ")\n";
                        } else {
                            caminitos += "De (" + (i + 1) + "--->" + (j + 1) + ") Irse por..(" + (i + 1) + ", " + caminos[i][j] + ", " + (j + 1) + ")\n";
                        }
                    }
                }
            }
        }
        return "La Matriz De Caminos Mas Cortos Entre Los Diferente Vertices Es:\n"+cadena+"\nLos Diferentes Caminos Mas Cortos Entre Vertices Son:\n"+caminitos;
    }
    public String caminosR(int i, int k, String [][] caminosAuxiliares, String caminoRecorrido){
        if (caminosAuxiliares[i][k].equals("")){
        return "";
        }else {
            //recursividad al millon
            caminoRecorrido += caminosR(i, Integer.parseInt(caminosAuxiliares[i][k].toString()), caminosAuxiliares, caminoRecorrido)+(Integer.parseInt(caminosAuxiliares[i][k].toString())+1)+", ";
            return caminoRecorrido;
        }
    }
    /*   //Atributos
    int[][] MA;
    int nNodos;
    List conj_s = new ArrayList();
    List conjComp_s = new ArrayList();
    List caminos = new ArrayList();
    String tmp;
    InputStreamReader l1;
    BufferedReader l2;

     DistMin(int numNodos) {
        MA = new int[numNodos][numNodos];
        int aux = 0;
        l1 = new InputStreamReader(System.in);
        l2 = new BufferedReader(l1);
        nNodos = numNodos;
        cargaDesdeTeclado();
        do {
            try {
                System.out.print(" * Ingrese el nodo origen: ");
                aux = ((int) ((l2.readLine()).toUpperCase()).charAt(0)) - 65;
            } 
            catch (IOException e2) {
                System.out.println("Error: "+e2);
                aux = -1;
            }
            catch(StringIndexOutOfBoundsException e3){
                System.out.println("Error: "+e3);
                aux = -1;
            }
        }while (aux < 0 || aux > nNodos - 1);
        MA[aux][aux]=0;
        resuelve(aux);
    }
    
    private void cargaDesdeTeclado (){
    boolean ocurrioError;
    System.out.println(" * Ingresa los datos solicitados: ");
        for (int cuenta = 1; cuenta <= nNodos; cuenta++) {
            for (int cnt = 1; cnt <= nNodos; cnt++) {
                if (cnt != cuenta){
                System.out.println("Peso de la arista dirigida del nodo " + (char) (cuenta+64) + " al nodo " + (char) (cnt+64));
                System.out.println("Ingresa 0 si la arista no existe!!! ");
                ocurrioError =  false;
                
                try {
                    MA[cuenta - 1][cnt - 1] = Integer.valueOf(l2.readLine()).intValue();
                    ocurrioError = (MA[cuenta - 1][cnt - 1]<0?true:false);
                    MA[cuenta - 1][cnt - 1] = (MA[cuenta - 1][cnt - 1]==0?-1:MA[cuenta - 1][cnt - 1]);
                } 
                catch (IOException e0) {
                    System.out.println("Error: "+e0);
                    ocurrioError = true;
                }
                catch (NumberFormatException e){
                    System.out.println("Error: "+e);
                    ocurrioError = true;
                }
                if (ocurrioError){
                cnt--;
                }
            }
            else {
                  MA[cuenta - 1][cuenta - 1] = -1;  
                }
        }
    }
}
    private void resuelve (int origen){
    int nod;
    int minimo;
    int aux;
    int nodCambio = 0;
    int intento;
    String tmp2;
    //Inicializamos listas
        for (int i = 0; i < nNodos; i++) {
            if (i!= origen){
            conjComp_s.add(""+i);
            }else{
            conj_s.add(""+i);
            caminos.add("");
            }
        }
    //Aplicamos cliclo i de Distan Min (diksjtra)    
    for (int i = 0; i < nNodos; i++){
    minimo = -1;
        for (int j = 0; j < conjComp_s.size(); j++) {
            nod = Integer.valueOf((String)(conjComp_s.get(j))).intValue();
            aux = min(nod);
            if (minimo==-1 || (aux < minimo && aux != -1)){
            minimo = aux;
            nodCambio = j;
            }
            
        }
        if (minimo != -1){
            conj_s.add(""+(String)(conjComp_s.get(nodCambio)));
            conjComp_s.remove(nodCambio);
        }
    }
    //Imprimimos los resultados
    System.out.print("\n -> Resultados <-");
        for (int k = 0; k < caminos.size(); k++) {
            if (k!=origen){
            tmp= (String)(caminos.get(k))+ (char)(k+65);
            caminos.set(k, tmp);
            }
            for (int j = 0; j < caminos.size(); j++) {
                if (j!=origen){
                intento=0;
                tmp = (String)(caminos.get(j));
                    while (tmp.charAt(0) != (char)(origen+65) && intento<10){
                    aux = tmp.charAt(0)-65;
                    tmp = ((String)(caminos.get(aux)))+ tmp.substring(1,tmp.length());
                    if (++intento==10){
                        tmp="*"+tmp;
                    }
                    }//Sino da poner ; aqui
                    imprimeCamino(tmp,j,origen);
                }
               System.out.println("\n -> Fin <-"); 
            }
        }
    }
    private int min(int dest){
    int min = -1;
    int nod = 0;
    int nodOrig = -1;
    int aux;
    
        for (int i = 0; i < conj_s.size(); i++) {
            nod = Integer.valueOf((String)(conj_s.get(i))).intValue();
            if (MA[nod][nod] != -1 && MA[nod][dest] != -1){
            aux = MA[nod][nod]+MA[nod][dest];
            }else{
            aux = -1;
            }
            if ((aux < min && aux != -1) || min == -1){
            min = aux;
            nodOrig=nod;
            }
        }
        if (min != -1){
            MA[dest][dest] = min;
            caminos.set(dest,""+(char)(nodOrig+65));
        }
        return min;
    }
    private void imprimeCamino (String cam, int nod, int o){
        System.out.print("\n Camino: "); 
        if (cam.charAt(0)=='*'){
        System.out.print("No hay camino porque no conocemos el punto inicial: " + (char)(o+65) + " a:" + cam.charAt(cam.length()-1)); 
        }else {
            for (int i = 0; i < cam.length(); i++) {
                System.out.print("" + cam.charAt(i) + (i == cam.length()-1?"":"->"));
                System.out.print("Distancia: " + MA[nod][nod]); 
            }
        }
        
    }*/
}
