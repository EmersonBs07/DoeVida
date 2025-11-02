package Usuario;

import java.sql.Date;



public class Agenda {

private Date data;
private String local;
private String CPF;

    public Agenda(String local, Date data, String CPF) {
        this.data = data;
        this.local = local;
        this.CPF = CPF;
    }

    Agenda(String CPF) {
        this.CPF = CPF;
    }
    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }

    public String getLocal() {
        return local;
    }

    public void setLocalEscolhido(String local) {
        this.local = local;
    }

    public String getCPF() {
        return CPF;
    }

    public void setCPF(String CPF) {
        this.CPF = CPF;
    }


}
