import java.io.*;
import java.nio.charset.StandardCharsets;
public class App {
	public static void main(String[] args) {
		String caminho = "src/teste.csv"; // exemplo
		try (BufferedReader br = new BufferedReader(
			    new InputStreamReader(new FileInputStream(caminho), StandardCharsets.UTF_8))) {

			String linha = br.readLine(); // cabeC'alho
			while ((linha = br.readLine()) != null) {
				String[] dados = linha.split(";", -1); // separador ;
				String nome = dados[0].trim();
				String cargo = dados[1].trim();
				double remuneracao = Double.parseDouble(dados[2].replace(",", "."));
// Inserir em C!rvore
				System.out.println(nome + ", " + cargo + ", " + remuneracao);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}