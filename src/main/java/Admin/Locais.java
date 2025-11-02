package Admin;
public class Locais {
    private String Cep;
    private String Endereco;
    private int id;
    
    public Locais (int id, String Cep, String Endereco){
        this.Cep = Cep;
        this.Endereco = Endereco;
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    public String getCep() {
        return Cep;
    }

    public void setCep(String Cep) {
        this.Cep = Cep;
    }

    public String getEndereco() {
        return Endereco;
    }

    public void setEndereco(String Endereco) {
        this.Endereco = Endereco;
    }
    
}
