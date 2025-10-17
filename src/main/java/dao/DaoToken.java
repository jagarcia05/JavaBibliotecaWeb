package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import conexiones.Conexion;
import entidades.Token;

public class DaoToken {

	public DaoToken() {
		super();
	}
	public void addToken(Token t) {
		
		Connection con = null;
		PreparedStatement stmt = null;
		try {
			con = new Conexion().getConexion();
			stmt = con.prepareStatement("insert into TOKEN(email, clave, value, telefono, fecha_inicio) values(?,?,?,?,?)");
			stmt.setString(1, t.getEmail());
			stmt.setString(2, t.getClave());
			stmt.setString(3, t.getValue());
			stmt.setString(4, t.getTelefono());
			stmt.setTimestamp(5, t.getFecha());
			stmt.executeUpdate();
			con.commit();
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
			
				con.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

	public Token getToken(String email) {
		Token t = new Token();
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;
		try {
			con = new Conexion().getConexion();
			stmt = con.prepareStatement("select * from token where email = ?");
			stmt.setString(1, email);
			
			rs = stmt.executeQuery();
			if (rs.next()) {
                t.setEmail(rs.getString("email"));
                t.setClave(rs.getString("clave"));
                t.setValue(rs.getString("value"));
                t.setTelefono(rs.getString("telefono"));
                t.setFecha(rs.getTimestamp("fecha_inicio"));
                            }
			stmt.close();
			rs.close();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
			
		return t;
	}

}
