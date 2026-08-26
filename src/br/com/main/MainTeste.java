package br.com.main;
import br.com.model.*;
public class MainTeste {
    public static void main(String[] args) throws Exception {
        Cliente cliente1 = new Cliente("123456", "Cliente1", "Cliente1@gmail.com");
        Cliente cliente2 = new Cliente("1234567", "Cliente2", "Cliente2@gmail.com");

        if(cliente1.equals(cliente2)){
            System.out.println("tem dois igual, n podi");
        }else{
            System.out.println("deu bom");
        }

        ContaBancaria contaDoCliente1 = new ContaBancaria("1", 50.0, cliente1);
        contaDoCliente1.sacar(50);

       System.out.println(Agencia.getTotalContasAbertas()); 
    }
}
