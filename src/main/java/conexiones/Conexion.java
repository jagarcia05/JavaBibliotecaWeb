package conexiones;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.SQLException;

import javax.naming.InitialContext;
import javax.sql.DataSource;

import oracle.jdbc.pool.OracleDataSource;

public class Conexion {

	public Conexion() {
		// TODO Auto-generated constructor stub
	}

	 public Connection getConexion() throws SQLException,Exception{
	    	//String url="jdbc:oracle:thin:S2DAWBIBLIOTECA30/S2DAWBIBLIOTECA30@10.0.1.12:1521:oradai";
	    	String DNDI="jdbc/bibliotecaaza";
	        Connection con=null;
	        try{
	        	                InitialContext ctx = new InitialContext();
	        	                DataSource ds = (DataSource)ctx.lookup(DNDI);
	        	                con =ds.getConnection();
	        	
	            
	            System.out.println("Data Source definido y conexion establecida");
	        }
	        catch(SQLException sqle){
	            throw sqle;
	        }
	        catch(Exception e){
	            throw e;
	        }
	        return con;
	    }

}
