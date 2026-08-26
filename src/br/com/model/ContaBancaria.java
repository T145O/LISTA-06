package br.com.model;

//O que foi pedido para a classe ContaBancaria: (8/9)
//-numeroConta : String = Atributo privado do tipo string FEITO
//-saldo : double = Atributo privado do tipo double FEITO
//-titular : Cliente = Atributo do tipo Cliente, ou seja para que a conta bancária
//exista é necessário existir um Cliente para o qual a conta bancária será associada DECLARAÇÃO
// FEITA IMPORT PENDENTE
//--------------------------------------------------------------------------------
//+ContaBancaria(numeroConta: String, titular: Cliente, saldoInicial: Double)
//Método que tem o mesmo nome da classe é o método construtor necessário para instanciar um
//objeto proveniente de uma clase em memória. FEITO
//+getNumeroConta():String Ausencia de parametros implica que o método sera executado de acordo com
//o objeto que o está chamando "this". FEITO
//+getSaldo() : Double FEITO
//+getTitular() : Cliente FEITO
//+depositar(valor: double) : void Método para inserir saldo dentro do objeto que está fazendo o chamado do
//mesmo. FEITO
//+sacar(valor: double) : boolean Retorna valor booleano para verificação do sucesso do processo. FEITO



public class ContaBancaria {
    private String numeroConta;
    private double saldo;
    //Adcionar import da classe cliente;
    private Cliente titular;


    //Métodos getters
    public String getNumeroConta() {
        return numeroConta;
    }


    public double getSaldo() {
        return saldo;
    }


    public Cliente getTitular() {
        return titular;
    }
    //Fim dos métodos getters
    //Método construtor
    public ContaBancaria(String numeroConta, double saldoInicial, Cliente titular) {
        this.numeroConta = numeroConta;
        this.saldo = saldoInicial;
        this.titular = titular;
        Agencia.registrarNovaConta();
    }

    public void depositar(double valor){
        this.saldo=saldo+valor;
    }

    public boolean sacar(double valor){
        if(this.saldo<valor+Agencia.TAXA_SAQUE){
            System.out.println("Saldo insuficiente");
            return false;
        }else{
            saldo=saldo-(valor+Agencia.TAXA_SAQUE);
            System.out.println("Saque Efetuado com sucesso");
            return true;
        }
    }
}