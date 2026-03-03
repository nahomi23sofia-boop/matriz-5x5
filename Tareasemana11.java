
package tareasemana11;
import java.util.Scanner;
public class Tareasemana11 {

    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         int[][] Matriz = new int[5][5];
         
         for(int i = 0; i < 5; i++) {
             for(int j = 0; j < 5; j++) {
                 System.out.print("[" +i + "][" + j + "]: ");
                 Matriz[i][j] = sc.nextInt();         
             }   
         }
         System.out.println();
         for(int i = 0; i < 5; i++){
             for(int j = 0; j < 5; j++) {
                 System.out.print(Matriz[i][j] + "");
             }
             System.out.println();  
    }
         sc.close();
    }
}
