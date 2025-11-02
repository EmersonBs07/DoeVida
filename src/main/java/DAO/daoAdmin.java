package DAO;

import Admin.Locais;
import Conexao.ConexaoBD;
import Usuario.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;



public class daoAdmin {
   public void inserir (Locais locais) throws Exception{
       String sql = "INSERT INTO tb_locais (Endereco,Cep) values (?,?)";
      try (Connection conn = ConexaoBD.obtemConexao();
              PreparedStatement ps = conn.prepareStatement(sql)){
          ps.setString(1,locais.getEndereco());
          ps.setString(2,locais.getCep());
          ps.execute();
      }
   }
   public void excluir (Locais locais) throws Exception{
       String sql = "DELETE FROM tb_locais WHERE id =?";
      try (Connection conn = ConexaoBD.obtemConexao();
              PreparedStatement ps = conn.prepareStatement(sql)){
          ps.setInt(1, locais.getId());
          ps.execute();
 }
 }
   public void atualizar(Locais locais)throws Exception{
       String sql = "UPDATE tb_locais SET Endereco = ?, CEP = ? WHERE id =?";
       try (Connection conn = ConexaoBD.obtemConexao();
       PreparedStatement ps = conn.prepareStatement(sql)){
          ps.setString(1,locais.getEndereco());
          ps.setString(2,locais.getCep());
          ps.setInt(3,locais.getId());
           ps.execute();
       }       
   }
}