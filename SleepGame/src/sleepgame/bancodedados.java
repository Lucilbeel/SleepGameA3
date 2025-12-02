package sleepgame;

import java.io.*;

public class bancodedados {
    private static final String ARQUIVO_PONTOS = "pontos.txt";
    private static final String ARQUIVO_PERSONAGEM = "personagem.txt";
    private static final String ARQUIVO_DESBLOQUEADOS = "desbloqueados.txt";
    
    static {
        
      File fileDesbloqueados = new File(ARQUIVO_DESBLOQUEADOS);
        if (!fileDesbloqueados.exists()) {
            resetarDesbloqueados(); 
        }
      File filePontos = new File(ARQUIVO_PONTOS);
      if (!filePontos.exists()) {
          try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePontos))){
              bw.write("0");
          } catch (IOException e) {
              System.out.println("Erro ao criar arquivo de pontos: " + e.getMessage());
          }
      }
    File filePersonagem = new File(ARQUIVO_PERSONAGEM);
    if (!filePersonagem.exists()) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePersonagem))) {
            bw.write("Vessel");
        } catch (IOException e) {
            System.out.println("Erro ao criar arquivo de personagem: " + e.getMessage());
        }
    }
    }
    
    public static int lerPontos() {
        try(BufferedReader br = new BufferedReader(new FileReader(ARQUIVO_PONTOS))){
            String linha = br.readLine();
            return Integer.parseInt(linha.trim());
        } catch(Exception e){
            System.out.println("Erro ao ler pontos " + e.getMessage());
            return 0;
        }
    }
    
    public static void salvarPontos(int pontos) {
        try(BufferedWriter bw =  new BufferedWriter(new FileWriter(ARQUIVO_PONTOS))) {
            bw.write(String.valueOf(pontos));
        } catch (IOException e) {
            System.out.println("Erro ao salvar pontos  " + e.getMessage());
        }
    }
    
    public static void salvarPersonagem(String nomePersonagem){
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARQUIVO_PERSONAGEM))){
            bw.write(nomePersonagem);
        } catch (IOException e){
            System.out.println("Erro ao salvar personagem: " + e.getMessage());
        }
    }
    
    public static String lerPersonagem(){
        try (BufferedReader br = new BufferedReader(new FileReader(ARQUIVO_PERSONAGEM))){
            String linha = br.readLine();
            if(linha == null || linha.trim().isEmpty()){
                return "Vessel";
            }
            return linha.trim();
        }catch (Exception e){
            System.out.println("Erro ao ler personagem" + e.getMessage());
            return "Vessel";
        }
    }
    public static void adicionarDesbloqueado(String nome) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARQUIVO_DESBLOQUEADOS, true))) { 
            bw.newLine();
            bw.write(nome);
        } catch (IOException e) {
            System.out.println("Erro ao salvar desbloqueado: " + e.getMessage());
        }
    }
    public static String lerDesbloqueados() {
        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader(ARQUIVO_DESBLOQUEADOS))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                sb.append(linha).append(","); // Junta tudo numa linha só pra facilitar
            }
        } catch (Exception e) {
            return "Vessel";
        }
        return sb.toString();
    }
    public static void resetarDesbloqueados() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARQUIVO_DESBLOQUEADOS))) {
            bw.write("Vessel");
        } catch (IOException e) {
            System.out.println("Erro ao resetar desbloqueados: " + e.getMessage());
        }
    }
}
