package main.java.model;

public class User {
    private int id;
    private String nome;
    private String endereco;
    private String email;

    public User(int id, String nome, String endereco, String email) {
        this.id = id;
        this.nome = nome;
        this.endereco = endereco;
        this.email = email;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    } 

    public String getNome() {
        return this.nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return this.endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return String.format("""
                {
                    \"id\": \"%d\",
                    \"nome\": \"%s\",
                    \"endereco\": \"%s\",
                    \"email\": \"%s\"
                }
                """, this.id, this.nome, this.endereco, this.email
        );
    }
}