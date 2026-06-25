public class animals {
    protected String Especie;
    protected String Nome;
    protected int Idade;

    public animals(String Nome,int Idade, String Especie){
        this.Nome = Nome;
        this.Idade = Idade;
        this.Especie = Especie;
    }
    public void exibirinformacoes(){
        System.out.println("nome: "+Nome);
        System.out.println("idade: "+Idade);
        System.out.println("especie: "+Especie);
    }
}