package grafoso;

import java.util.Scanner;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

public class grafo {

    public Nodo[] Vector;
    static char VT[];
    public void Ingresar() {
        Scanner Entrada = new Scanner(System.in);
        String En;
        System.out.println("Ingrese los vertices del Grafo");
        En = Entrada.nextLine();
        VT = En.toCharArray();
        En = "";
        System.out.println("Ingrese los Lados del Grafo con seguido de su distancia");
        En = Entrada.nextLine();
        char LD[] = En.toCharArray();
        int p = 0;
        int q = 0;

        char numC;
        int num = 0;
        //Creo matriz de adyacencia
        long MA[][] = new long[VT.length][VT.length];

        for (int j = 0; j < LD.length; j++) {
            p = 0;
            q = 0;
            while (VT[p] != LD[j]) {
                p++;
            }
            j++;
            while (VT[q] != LD[j]) {
                q++;
            }
            j++;
            numC = LD[j];
            num = Character.getNumericValue(numC);
            MA[p][p] = 0;
            MA[p][q] = num;

        }
        for (int i = 0; i < MA.length; i++) {
            for (int j = 0; j <MA[0].length; j++) {
                if (i != j && MA[i][j]==0){
                MA[i][j]=999999999;
                }
            }
            
        }
        //Muestro La matriz 
        System.out.println("Matriz de Adyacencia y peso, los 999... significan que son nodos no adyacentes igual que el 0");
        System.out.println("");
        for (int i = 0; i < MA.length; i++) {
            for (int j = 0; j < MA[0].length; j++) {
                System.out.print(MA[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("");
        //Creo matriz de Incidencia
        //llenamos los bordes
        String MI[][] = new String[VT.length + 1][(LD.length / 3) + 1];

        char aux;
        MI[0][0] = "0";
        for (int i = 1; i < MI.length; i++) {
            for (int j = 1; j < MI[0].length; j++) {
                MI[i][j] = " 0";
            }
        }
        for (int k = 1; k < VT.length + 1; k++) {
            String S = String.valueOf(VT[k - 1]);
            MI[k][0] = S;
        }
        String t = "";
        int y = 0;
        for (int i = 1; i < (LD.length / 3) + 1; i++) {
            t = t + LD[y];
            y++;
            t = t + LD[y];
            y += 2;
            MI[0][i] = t;
            t = "";

        }
        //lenamos el contenido
        int l = 0;
        for (int j = 0; j < VT.length; j++) {
            p = 0;
            for (int i = 0; i < LD.length; i += 3) {

                if (VT[l] != LD[i] && VT[l] != LD[i + 1]) {
                    p++;
                } else {
                    if (p != 0) {
                        
                        MI[l + 1][p + 1] = " 1";
                        p++;
                    } else {
                        MI[l + 1][p + 1] = " 1";
                        p++;
                    }

                }
                
            }
            l++;
        }
        //mostramos la matriz 
        System.out.println("Matriz de Incidencia");
        System.out.println("");
        for (int i = 0; i < MI.length; i++) {
            for (int j = 0; j < MI[0].length; j++) {
                System.out.print(MI[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("");
        //Mostrar grafo
        MostrarG B = new MostrarG();
        B.pintarGrafo(MA, VT);

        //Creamos lista de adyacencia
        System.out.println("Lista de Adyacencia");
        System.out.println("");
        Vector = new Nodo[VT.length];
        Nodo Conex = null;
        Nodo z = null;
        for (int i = 0; i < MA.length; i++) {
            Conex = new Nodo(VT[i], Conex);
            Vector[i] = Conex;
            z = Vector[i];
            for (int j = 0; j < MA[0].length; j++) {
                if (MA[i][j] != 0 && MA[i][j] != 999999999) {

                    Conex = new Nodo(VT[j], Conex);
                    z.setLiga(Conex);
                    z = Conex;
                }

            }

        }
        //Mostramos lista de adyacencia
        char a;
        for (int i = 0; i < Vector.length; i++) {
            if (Vector.length != 0) {
                z = Vector[i];
                a = (char) Vector[i].getDato();
                System.out.print("| " + a + " |--> ");
                while (z.getLiga() != null) {
                    z = z.getLiga();
                    a = (char) z.getDato();
                    System.out.print("| " + a + " |--> ");
                }
                System.out.println("");
            }
        }
        DistMin x = new DistMin ();
        System.out.println(x.algoritmoFloyd(MA));
        System.out.print("bfs: ");
        //BFS(Vector[0].getDato(),VT);
        System.out.println();
         boolean []marked= new boolean[VT.length];
         System.out.print("dfs: ");

        DFS(VT[0],marked);
        
    }
    
    public void DFS(char s, boolean []marked) {
    	System.out.print(s);
    	int cont=0;
        for (int i = 0; i < VT.length; i++) {
			if(s==VT[i]) {
				cont=i;
			}		
		}
        marked[cont]=true;
        char next;
        int i, cont2=0;
        for (int j = 0; j < Vector.length; j++) {
        	Nodo x=Vector[j];
        	do{
        		next=x.getDato();
        		for (int k = 0; k < VT.length; k++) {
					if(next==VT[k]) {
						cont2=j;
					}
				}
        		if(!marked[cont2]) {
        			DFS(VT[cont2],marked);
        			
        		}
        		x=x.getLiga();
        	}while(x!=null);
			
		}
        
    }
    
    public void BFS(char s, char VT[]) {
   	
    	int[] distance = new int[VT.length];
        Queue <Character> q= new LinkedList<Character>();
        System.out.print(s);
        q.add(s);
        int p;
        for (int i = 0; i < distance.length; i++) {
			distance[i]=0;
		}
        for ( int i = 0; i < distance.length; i++) {
			if(VT[i]==s) {
				distance[i]=1;
			}
		}
        char  next,actual;
        int i,actual2 = 0, next2=0;
        while(!q.isEmpty()) {
        	actual=q.poll();
        	for (int j = 0; j < VT.length; j++) {
				if(VT[j]==actual) {
					actual2=j;
				}
			}
        	for (int n = 0; n < distance.length; n++) {			
	        	Nodo x=Vector[n];
	        	do {
	        		next=x.getDato();
	        		for (int j = 0; j < VT.length; j++) {
	        			if(next==VT[j]) {
	        				next2=j;
	        			}					
					}
	        		if(distance[next2]==0) {
	
	        			 distance[next2]=1;
	        			 System.out.print(VT[next2]);
	        			 q.add(VT[next2]);
	        		}  		
	        		x=x.getLiga();
	        	}while(x.getLiga()!=null);
        	}
        }
    }
}
