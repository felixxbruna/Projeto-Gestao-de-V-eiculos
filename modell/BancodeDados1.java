package modell;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import TelasSpeed.TelaHistoricoVendas;

public class BancodeDados1 {
		// função da conexão com o banco
		   public static Connection getConnection() throws SQLException {
		        String url = "jdbc:postgresql://localhost:5432/SpeedUp";
		        String user = "postgres";
		        String pass = "senai2025";
		        return DriverManager.getConnection(url, user, pass);
		    }
		   
			public boolean validarLogin(String usuario, String senha) {  
			    // complete a função de validar login
			       String consulta = "SELECT * FROM Usuario WHERE usuario = ? AND senha = ?";
			        try (Connection con = BancodeDados1.getConnection();
			             PreparedStatement preparar = con.prepareStatement(consulta)) {
			            preparar.setString(1, usuario);
			            preparar.setString(2, senha);
			            try (ResultSet resultado = preparar.executeQuery()) {
			                return resultado.next();
			            }
			        } catch (SQLException erro) {
			            erro.printStackTrace();
			            return false;
			        }
			    
			}
			
			public int validarId(String usuario, String senha) {
			    String consulta = "SELECT id FROM Usuario WHERE usuario = ? AND senha = ?";   
			    try (Connection conn = BancodeDados1.getConnection(); 
			         PreparedStatement preparedStatement = conn.prepareStatement(consulta)) { 
			        preparedStatement.setString(1, usuario);  
			        preparedStatement.setString(2, senha);  
			        try (ResultSet resultSet = preparedStatement.executeQuery()) { 
			            if (resultSet.next()) {
			                return resultSet.getInt("id"); 
			            }
			        }
			    } catch (SQLException e) {
			        e.printStackTrace(); 
			    }
			    return -1;  
			}
			public boolean CadastrarVeiculo(String marca, int ano_fabricacao, long codigo,double quilometragem,String cidade, String chassi, String cor, double preco, String modelo, String placa, String combustivel, String uf) {
			    try (Connection conn = BancodeDados1.getConnection()) { // Tentativa de conectar com o banco de dados
			        String consulta = "INSERT INTO Veiculos (marca, ano_fabricacao, codigo_renavam ,quilometragem, cidade, chassi, cor, preco, modelo, placa, combustivel, uf) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
			        
			        try (PreparedStatement preparar = conn.prepareStatement(consulta)) {
			            preparar.setString(1, marca);
			            preparar.setInt(2, ano_fabricacao);
			            preparar.setLong(3, codigo);
			            preparar.setDouble(4, quilometragem); 
			            preparar.setString(5, cidade);
			            preparar.setString(6, chassi);
			            preparar.setString(7, cor);
			            preparar.setDouble(8, preco);
			            preparar.setString(9, modelo);
			            preparar.setString(10, placa);
			            preparar.setString(11, combustivel);
			            preparar.setString(12, uf);
			            
			            int linhasAfetadas = preparar.executeUpdate();
			            return linhasAfetadas > 0;
			        } catch (SQLException erro) {
			            erro.printStackTrace();
			            return false;
			        }
			    } catch (SQLException erro) {
			        erro.printStackTrace();
			        return false;
			    }
			}
			public boolean CadastrarVenda(String veiculo_vendido, double valor_total, String nome_comprador, long cpf_comprador ,String nome_vendedor, String forma_pagamento, double entrada, double valor_parcela) {
			    try (Connection conn = BancodeDados1.getConnection()) { // Tentativa de conectar com o banco de dados
			        String consulta = "INSERT INTO vendas ( veiculo_vendido,  valor_total,  nome_comprador,  cpf_comprador , nome_vendedor, forma_pagamento, entrada, valor_parcela) VALUES (  ?, ?, ?, ?, ?, ?, ?, ?)";
			        
			        try (PreparedStatement preparar = conn.prepareStatement(consulta)) {
			            preparar.setString(1,  veiculo_vendido);
			            preparar.setDouble(2, valor_total);
			            preparar.setString(3, nome_comprador);
			            preparar.setLong(4, cpf_comprador);
			            preparar.setString(5, nome_vendedor);
			            preparar.setString(6, forma_pagamento);
			            preparar.setDouble(7, entrada);
			            preparar.setDouble(8, valor_parcela);

			           
			            int linhasAfetadas = preparar.executeUpdate();
			            return linhasAfetadas > 0;
			        } catch (SQLException erro) {
			            erro.printStackTrace();
			            return false;
			        }
			    } catch (SQLException erro) {
			        erro.printStackTrace();
			        return false;
			    }
			}
			public boolean CadastrarColaborador(String nome_completo , long cpf ,String endereco, String bairro, int cep) {
			    try (Connection conn = BancodeDados1.getConnection()) { // Tentativa de conectar com o banco de dados
			        String consulta = "INSERT INTO Colaborador (nome_completo ,cpf , endereco, bairro, cep) VALUES (  ?, ?, ?, ?, ?)";
			        
			        try (PreparedStatement preparar = conn.prepareStatement(consulta)) {
			            preparar.setString(1,  nome_completo);
			            preparar.setLong(2, cpf);
			            preparar.setString(3, endereco);
			            preparar.setString(4, bairro);
			            preparar.setInt(5, cep);
			         

			           
			            int linhasAfetadas = preparar.executeUpdate();
			            return linhasAfetadas > 0;
			        } catch (SQLException erro) {
			            erro.printStackTrace();
			            return false;
			        }
			    } catch (SQLException erro) {
			        erro.printStackTrace();
			        return false;
			    }
			    }
			
			public static void carregarTabela(DefaultTableModel modeloTabela) {
			    modeloTabela.setRowCount(0);
			    try (Connection conn = getConnection();
			         Statement stmt = conn.createStatement();
			         ResultSet rs = stmt.executeQuery("SELECT id, marca, modelo, ano_fabricacao FROM Veiculos ORDER BY ano_fabricacao")) {

			        while (rs.next()) {
			            modeloTabela.addRow(new Object[]{
			                rs.getInt("id"),
			                rs.getString("marca"),
			                rs.getString("modelo"),
			                rs.getInt("ano_fabricacao")
			            });
			        }
			    } catch (SQLException e) {
			        e.printStackTrace();
			    }
			}

			public static void excluirVeiculo(int id, DefaultTableModel modeloTabela) {
			    try (Connection conn = getConnection();
			         PreparedStatement stmt = conn.prepareStatement("DELETE FROM Veiculos WHERE id = ?")) {
			        stmt.setInt(1, id);
			        stmt.executeUpdate();
			        carregarTabela(modeloTabela);
			    } catch (SQLException e) {
			        e.printStackTrace();
			    }
			}

			public static void editarVeiculo(int id, String marca, String modelo, int ano, DefaultTableModel modeloTabela) {
			    String sql = "UPDATE Veiculos SET marca = ?, modelo = ?, ano = ? WHERE id = ?";
			    try (Connection conn = getConnection();
			         PreparedStatement stmt = conn.prepareStatement(sql)) {

			        stmt.setString(1, marca);
			        stmt.setString(2, modelo);
			        stmt.setInt(3, ano);
			        stmt.setInt(4, id);

			        int rowsUpdated = stmt.executeUpdate();
			        if (rowsUpdated > 0) {
			            System.out.println("Veículo atualizado com sucesso!");
			        } else {
			            System.out.println("Nenhum veículo encontrado com esse ID.");
			        }

			        carregarTabela(modeloTabela);
			    } catch (SQLException e) {
			        e.printStackTrace();
			    }
			}

			public static void carregarHistorico(DefaultTableModel modeloTabela) {
			    modeloTabela.setRowCount(0);
			    try (Connection conn = getConnection();
			         Statement stmt = conn.createStatement();
			         ResultSet rs = stmt.executeQuery("SELECT veiculo_vendido, nome_comprador, nome_vendedor, forma_pagamento, valor_total FROM vendas")) {

			        while (rs.next()) {
			            modeloTabela.addRow(new Object[]{
			                rs.getString("veiculo_vendido"),
			                rs.getString("nome_comprador"),
			                rs.getString("nome_vendedor"),
			                rs.getString("forma_pagamento"),
			                rs.getDouble("valor_total")

			            });
			        }
			    } catch (SQLException e) {
			        e.printStackTrace();
			    }
			}
			
			public static void carregarColaborador(DefaultTableModel modeloTabela) {
			    modeloTabela.setRowCount(0);
			    try (Connection conn = getConnection();
			         Statement stmt = conn.createStatement();
			         ResultSet rs = stmt.executeQuery("SELECT nome_completo, cpf, endereco, bairro, cep FROM Colaborador")) {

			        while (rs.next()) {
			            modeloTabela.addRow(new Object[]{
			                rs.getString("nome_completo"),
			                rs.getString("cpf"),
			                rs.getString("endereco"),
			                rs.getString("bairro"),
			                rs.getInt("cep")

			            });
			        }
			    } catch (SQLException e) {
			        e.printStackTrace();
			    }
			}

			
}
