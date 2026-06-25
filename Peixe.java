public class Peixe extends animals {
    private String Escama;
    private String Cor;
    private String Habitat;
    private int tamanho;
    public Peixe(String Nome, int Idade, String Especie, String Escama, String Cor, String Habitat,int tamanho){
    super(Nome, Idade,Especie);
    this.Escama = Escama;
    this.Cor = Cor;
    this.Habitat = Habitat;
    this.tamanho = tamanho;
    }
        @Override
        public void exibirinformacoes(){
        System.out.println("=====Peixe======");
        System.out.println("Nome:"+ Nome);
        System.out.println("idade:"+Idade);
        System.out.println("Especie:"+Especie);
        System.out.println("Escama:"+Escama);
        System.out.println("Cor:"+Cor);
        System.out.println("Habitat:"+Habitat);
        System.out.println("tamanho:"+tamanho);
        }
    }