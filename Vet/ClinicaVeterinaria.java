class Animal{
    private String nome;
    private int idade;
    private double peso;

    Animal(String nome, int idade, double peso){
        this.nome = nome;
        this.idade = idade;
        setPeso(peso); //trava de segurnança para evitar peso "0"

    }


    public String getNome() {
        return this.nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return this.idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public double getPeso() {
        return this.peso;
    }

    public void setPeso(double peso) {
        
        if (peso > 0){ //trava de segurança
            this.peso = peso;
        }else{
            System.out.println("Peso invalido!!");
        }
    }

    public double calculaConsulta(){
        return 100.0;
    }
    public void exibirFicha(){
        System.out.println("Nome: "+this.nome+ "  | idade: "+this.idade+ " anos | Peso: " +this.peso+ " kg");
    }

}



class Cachorro extends Animal{
    private String porte; 

    Cachorro (String nome, int idade, double peso, String porte){
        super(nome, idade, peso);
        this.porte = porte; 
    }


    public String getPorte() {
        return this.porte;
    }

    public void setPorte(String porte) {
        this.porte = porte;
    }

    @Override 
    public double calculaConsulta(){
        double valorBase = super.calculaConsulta();
        if (this.porte.equalsIgnoreCase("Grande")) {
            return valorBase + 30.0;
        }else{
            return valorBase + 15.0;
        }
    }

    @Override 
    public void exibirFicha(){
        super.exibirFicha();
        System.out.println("Especie: cachorro | Porte: " +this.porte);
    }

}


class Gato extends Animal{
    private boolean vacinado;

    Gato(String nome, int idade, double peso, boolean vacinado){
        super(nome, idade, peso);
        this.vacinado = vacinado;

    }


    public boolean isVacinacao() {
        return this.vacinado;
    }

    public boolean getVacinacao() {
        return this.vacinado;
    }

    public void setVacinacao(boolean vacinacao) {
        this.vacinado = vacinacao;
    }


    public double calculaConsulta(){
        double valorBase =  super.calculaConsulta();
        if(!this.vacinado){
            return valorBase + 50.0;
        }else{
            return valorBase;
        }
    }

    public void exibirFicha(){
        super.exibirFicha();
        String statusVacina = this.vacinado ? "SIM" : "NÃO";
        System.out.println("Especie: Gato | Vacinado: " +statusVacina);
    }
}


public class ClinicaVeterinaria {

    public static void main(String[] args) {
        Animal[] filaAtendimento = new Animal[4];

        filaAtendimento[0] = new Cachorro("Rex",5,28.5, "Grande");
        filaAtendimento[1] = new Gato("Mingau",2,4.2,true);
        filaAtendimento[2] = new Cachorro("Mel", 3, 8.0, "Pequeno");
        filaAtendimento[3] = new Gato("Frajola", 1, 3.8, false);

        double faturamentoTotal = 0;
        int acimaDe10kg = 0;
        
        for(int i = 0; i < filaAtendimento.length; i++){
            Animal pacienteAtual = filaAtendimento[i];

            pacienteAtual.exibirFicha();

            double valorConsulta = pacienteAtual.calculaConsulta();
            System.out.println("Valor da Consulta: R$ " +valorConsulta);
            System.out.println("--------------------------------");

            faturamentoTotal += valorConsulta;

            if (pacienteAtual.getPeso() > 10) {
                acimaDe10kg++;
            }

        }

        System.out.println("Faturamento Total do Dia: R$ " +faturamentoTotal);
        System.out.println("Pacientes acima de 10 kg: " +acimaDe10kg);

    }
}