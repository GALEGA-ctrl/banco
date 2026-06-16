import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BancoAgenciaMain {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            Banco banco = new Banco();
            
            System.out.print("Digite o número do banco: ");
            banco.setNumero(sc.nextInt());
            sc.nextLine(); // limpa o buffer
            
            System.out.print("Digite o nome do banco: ");
            banco.setNome(sc.nextLine());
            
            System.out.print("Quantas agências deseja cadastrar? ");
            int qtdAgencias = sc.nextInt();
            sc.nextLine();
            
            List<Agencia> agencias = new ArrayList<>();
            
            for (int i = 1; i <= qtdAgencias; i++) {
                Agencia agencia = new Agencia();
                
                System.out.println("\nAgência " + i);
                
                System.out.print("Número da agência: ");
                agencia.setNumero(sc.nextInt());
                sc.nextLine();
                
                System.out.print("Nome da agência: ");
                agencia.setNome(sc.nextLine());
                
                agencias.add(agencia);
            }
            
            banco.setAgencias(agencias);
            
            System.out.println("\n=== DADOS CADASTRADOS ===");
            System.out.println("Número do Banco: " + banco.getNumero());
            System.out.println("Nome do Banco: " + banco.getNome());
            
            System.out.println("Agências:");
            for (Agencia agencia : banco.getAgencias()) {
                System.out.println("- Número: " + agencia.getNumero()
                        + ", Nome: " + agencia.getNome());
            }
        }
    }
}
