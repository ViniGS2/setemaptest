import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class MapPra {
    public static void main(String[] args) {
        Map<String,Integer> map = new HashMap<>();
        String caminho = "C:\\Users\\vinic\\IdeaProjects\\setemap\\src\\arquives\\registroVotos";


        try(BufferedReader br = new BufferedReader(new FileReader(caminho))) {
            String line = br.readLine();
            while(line != null) {
                String[] linhePart = line.split(",");
                String nome = linhePart[0];
                int quantVotos = Integer.parseInt(linhePart[1]);
                map.put(nome, quantVotos);
                line = br.readLine();
            }
            for (Map.Entry<String, Integer> entrada : map.entrySet()) {
                System.out.println("Candidato: " + entrada.getKey() + " Votos: " + entrada.getValue());
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
