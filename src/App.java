// Nome: Miguel José
// Ra: 1261944632

import java.util.Scanner;


public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        
        int n1 , tentativas = 5;
    
        while (tentativas > 0) {
            System.out.print("Adivinhe o número , digite um numero ente 1 e 100 você tem " + tentativas + " tentativas: ");
            n1 = scanner.nextInt();
            tentativas --;

            if(n1 == 42){
                System.out.print("Parabens você acertou :)");
                break;
            }
            else{
                if (n1 > 42) {
                    System.out.print("Valor muito alto tente um número menor\n");
                }
                else{
                    System.out.print( "Valor muito baixo tente um número maior\n");}
            }

             System.out.print("Acabaram suas tentativas o núemro era 42 :(");
            
        }
        
    }
}
