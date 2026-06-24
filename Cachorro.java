public class Cachorro extends animals {
private String Pelagem;
private int Patas;

public Cachorro(String Pelagem, String Nome, String Especie, int Patas, int Idade){
super(Nome, Idade,Especie);
this.Pelagem = Pelagem;
this.Patas = Patas;

}
    @Override
    public void exibirinformacoes(){
    System.out.println("=====cachorros======");
    System.out.println("Nome:"+ Nome);
    System.out.println("idade:"+Idade);
    System.out.println("Especie:"+Especie);
    System.out.println("patas:"+Patas);
    System.out.println("pelagem:"+Pelagem);
    }
}