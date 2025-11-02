
package DAO;

import Conexao.ConexaoBD;
import Usuario.Agenda;
import Usuario.Usuario;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class daoUsuario {
    public boolean existe (Usuario usuario)throws Exception{
        String sql = "SELECT * FROM tb_usuario WHERE login = ? AND senha = ?";
        try (Connection conn = ConexaoBD.obtemConexao();
        PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, usuario.getLogin());
            ps.setString(2, usuario.getSenha());
            try (ResultSet rs = ps.executeQuery()){
                return rs.next();
                
            }
        }
    }
    public void agendar (Agenda agenda) throws Exception{
    String sql = "INSERT INTO tb_agendamentos (local, data, CPF) VALUES (?, ?, ?)";
    try(Connection conn = ConexaoBD.obtemConexao();
            PreparedStatement ps = conn.prepareStatement(sql)){
       ps.setString(1, agenda.getLocal());
       ps.setDate(2, new java.sql.Date(agenda.getData().getTime()));
       ps.setString(3, agenda.getCPF());
       ps.executeUpdate();
      ps.close();
      conn.close();
    }
    }
    public void desmarcar(Agenda agenda) throws Exception{
        String sql = "DELETE FROM tb_agendamentos WHERE CPF = ?";
        try (Connection conn = ConexaoBD.obtemConexao();
                PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, agenda.getCPF());
            ps.execute();
        }
        
    }
     public void CadastrarUsuario (Usuario usuario) throws Exception{
       String sql = "INSERT INTO tb_usuario (login,senha) values (?,?)";
      try (Connection conn = ConexaoBD.obtemConexao();
              PreparedStatement ps = conn.prepareStatement(sql)){
          ps.setString(1,usuario.getLogin());
          ps.setString(2,usuario.getSenha());
          ps.execute();
}
     }
}
