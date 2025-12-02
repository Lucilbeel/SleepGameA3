package sleepgame;

public class vessel {
    private String nome;
    private int multiplicador;
    private boolean desbloqueado;

    public vessel(String nome, int multiplicador) {
        this.nome = nome;
        this.multiplicador = multiplicador;
        this.desbloqueado = true;
    }

    public int ganharPontos(int pontosBase) {
        return pontosBase * multiplicador;
    }

    public boolean isDesbloqueado() { 
        return desbloqueado;
    }
    public void desbloquear() { 
        this.desbloqueado = true;
    }
    public String getNome() { 
        return nome;
    }
    public int getMultiplicador() { 
        return multiplicador; 
    }
}

//package sleepgame;
//
//public class vessel{
//    private String nome;
//    private int multiplicador;
//    private boolean desbloqueado;
//   public vessel(String nome, double multiplicador){
//       this.nome = nome;
//       this.multiplicador = multiplicador; 
//       this.desbloqueado = true;
//   }
//   
//   public int ganharPontos(int pontosBase){
//       return pontosBase * multiplicador;
//   }
//   public boolean isDesbloqueado() {
//       return desbloqueado;
//   }
//   public void desbloquear() {
//       this.desbloqueado = true;
//   }
//   public String getNome() {
//       return nome;
//   }
//      public int getMultiplicador() {
//    return multiplicador;
//   }
//
//    
//   
//}
