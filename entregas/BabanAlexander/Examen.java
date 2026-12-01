import java.util.Scanner;

public class Examen {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
       String tecla=sc.nextLine();
       int [] pos={12,37};
       int fila = 20;
       int columna = 40;
       int altoVista = 11;
       int anchoVista = 11;


    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }


static void movimiento(int pos,String tecla, int fila, int columna){
final int FILA=0;
final int COLUMNA=1;
int deltaFila= "s".equalsIgnoreCase(tecla)? 1 : ("w".equalsIgnoreCase(tecla))? -1 : 0;
int deltaColumna="d".equalsIgnoreCase(tecla)? 1 : ("a".equalsIgnoreCase(tecla))? -1 : 0;
int nuevaFila=pos[FILA]+deltaFila;
int nuevaColumna=pos[COLUMNA]+deltaColumna;
boolean limteMapa= (nuevaFila>=0 && nuevaFila<fila) && ( nuevaColumna>=0 && nuevaColumna<columna);
if(limteMapa){

 pos[FILA]=nuevaFila;
 pos[COLUMNA]=nuevaColumna;

}

else{

    System.out.println("Te has salido del limite de la matriz");
}

}

}
