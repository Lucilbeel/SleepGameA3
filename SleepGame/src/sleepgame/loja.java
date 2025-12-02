package sleepgame;

import java.util.HashMap;
import java.util.Map;

     public class loja {
         private Map<String, Integer> precos;
         private Map<String, vessel> personagens;
         public String precoIIs = "50";
         public String precoIIIs = "150";
         public String precoIvys = "300";
         public String precoEsperas = "400";
         
         public loja() {
             precos = new HashMap<>();
             personagens = new HashMap<>();
             int precoII = 50;
             int precoIII = 150;
             int precoIvy = 300;
             int precoEspera = 400;
             personagens.put("II", new persoII());
             personagens.put("III", new persoIII());
             personagens.put("Ivy", new persoIvy());
             personagens.put("Espera", new espera());
             precos.put("II", precoII);
             precos.put("III", precoIII);
             precos.put("Ivy", precoIvy);
             precos.put("Espera", precoEspera);
             String desbloqueados = bancodedados.lerDesbloqueados();
             if (desbloqueados.contains("II")) personagens.get("II").desbloquear();
             if (desbloqueados.contains("III")) personagens.get("III").desbloquear();
             if (desbloqueados.contains("Ivy")) personagens.get("Ivy").desbloquear();
             if (desbloqueados.contains("Espera")) personagens.get("Espera").desbloquear();
         }
         
         public vessel getPersonagem(String nome){
             return personagens.get(nome);
         }
         
         public boolean comprarPersonagem(String nome, int pontos) {
             if (!personagens.containsKey(nome)) return false;
             
             int preco = precos.get(nome);
             vessel personagem = personagens.get(nome);
             
             if (pontos >= preco && !personagem.isDesbloqueado()) {
                 personagem.desbloquear();
                 //pontos - preco;
                 return true;
             }
             return false;
         }
         public boolean jaPossui(String nome) {
        if (personagens.containsKey(nome)) {
            return personagens.get(nome).isDesbloqueado();
             }
        return false;
         }
         public int getPreco(String nome) {
             return precos.getOrDefault(nome, 0);
         }
     }
