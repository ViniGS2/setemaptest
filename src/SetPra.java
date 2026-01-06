import java.util.HashSet;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class SetPra {
    public static void main(String[] args) {
        java.util.Set<Integer> set = new HashSet<>();
        Scanner scanner = new Scanner(System.in);
        int quant;
        int idalunos;

        System.out.println("Quantos alunos do primeiro curso?");
        quant = scanner.nextInt();
        for(int i = 0;i<quant;i++){
            idalunos = scanner.nextInt();
            set.add(idalunos);
        }

        System.out.println("Quantos alunos do segundo curso?");
        quant = scanner.nextInt();
        for(int i = 0;i<quant;i++){
            idalunos = scanner.nextInt();
            set.add(idalunos);
        }

        System.out.println("Quantos alunos do segundo curso?");
        quant = scanner.nextInt();
        for(int i = 0;i<quant;i++){
            idalunos = scanner.nextInt();
            set.add(idalunos);
        }

        System.out.println("Quantidade Total: " + set.size());
    }
}