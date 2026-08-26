package br.com.model;
//Coisas pedidas para a classe cliente (10/12):
//-cpf : String FEITO
//-nome : String FEITO
//-email : String FEITO
//---------------------------------------------------
//+Cliente(cpf : String, nome : String, email : String) FEITO
//+Metodos getters para cpf nome e email FEITO
//+setNome(nome : String) : void; FEITO
//+setEmail(email : String): void; FEITO
//equals hashcode e to string: FEITO
public class Cliente {
    private String cpf;
    private String nome;
    private String email;

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((cpf == null) ? 0 : cpf.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Cliente other = (Cliente) obj;
        if (cpf == null) {
            if (other.cpf != null)
                return false;
        } else if (!cpf.equals(other.cpf))
            return false;
        return true;
    }


    //Método to string
    @Override
    public String toString() {
        return "Cliente [, nome=" + nome + ", email=" + email + "]";
    }

    //Método Construtor
    public Cliente(String cpf, String nome, String email) {
        this.cpf = cpf;
        this.nome = nome;
        this.email = email;
    }

    //Métodos getters
    public String getCpf() {
        return cpf;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    //Métodos setters
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    
}
