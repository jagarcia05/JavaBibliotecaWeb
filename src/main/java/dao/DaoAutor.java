package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import conexiones.Conexion;
import entidades.Autor;
import entidades.Socio;

public class DaoAutor {

	public DaoAutor() {
		super();
	}
	
	public void insertarAutor(Autor a) {
		String Query= "insert into Autor(idAutor,nombre,Fechanacimiento) values (S_AUTOR.NEXTVAL,?,?)";
		Connection con=null;
		try {
			 con= new conexiones.Conexion().getConexion();
			PreparedStatement pt = con.prepareStatement(Query);
			con.setAutoCommit(false);
			
			pt.setString(1, a.getNombre());
			pt.setDate(2, a.getFechaNacimiento());
			con.commit();
			
			pt.execute();
			pt.close();
			System.out.println("usuario añadido");
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally {
			try {
				con.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
	public ArrayList<Autor> getAutor() {
		
		Autor a = null;
		ArrayList<Autor> listaAutores = new ArrayList<Autor>();
		String query ="select * from Autor";
		Connection con = null;
		PreparedStatement pt = null;
		ResultSet rs = null;
		try {
			con = new conexiones.Conexion().getConexion();
			pt= con.prepareStatement(query);
			con.setAutoCommit(false);
			rs= pt.executeQuery();
			
			while(rs.next()) {
			listaAutores.add(a= new Autor(rs.getInt(1),rs.getNString(2),rs.getDate(3)));
				
				
				
			}
			con.commit();
			pt.close();
			rs.close();
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally {
			try {
				con.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return listaAutores;
		
		
	}
	public  Autor getAutorid (int idAutor) {
		Autor a = null;
		String query ="select * from Autor where idAutor=?";
		Connection con = null;
		PreparedStatement pt = null;
		ResultSet rs = null;
		try {
			con = new conexiones.Conexion().getConexion();
			con.setAutoCommit(false);
			pt= con.prepareStatement(query);
			pt.setInt(1, idAutor);
			rs= pt.executeQuery();
			
			if(rs.next()) {
				a= new Autor(rs.getInt(1),rs.getNString(2),rs.getDate(3));
				
				
				
			}
			
			con.commit();
			pt.close();
			rs.close();
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally {
			try {
				con.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return a;
		
	}
	public void removeAutor(Autor a) {
		
		
		Connection con = null;
		String Query = "delete from autor where idautor=?" ;
		PreparedStatement ps=null;
		
		try {
			con = new conexiones.Conexion().getConexion();
			con.setAutoCommit(false);
			ps=con.prepareStatement(Query);
		
			ps.setInt(1,a.getIdAutor());
			
			ps.execute();
			
			con.commit(); 	
			ps.close();
			System.out.println("borrrado correctamente");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally {
			try {
				con.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
	}
	public void updateAutor(Autor a) {

		Connection con = null;
		String Query = "update autor set Autorid=?, nombre=?, fechaNaciemiento=?";
		PreparedStatement ps=null;
		
		try {
			con = new conexiones.Conexion().getConexion();
			con.setAutoCommit(false);
			ps=con.prepareStatement(Query);
			ps.setInt(1,a.getIdAutor() );
			ps.setString(2, a.getNombre());
			ps.setDate(0, a.getFechaNacimiento());
			ps.execute();
			con.commit();
			ps.close();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally {
			try {
				con.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		
		
		
		
	}
	public List<Autor> listadoAutores(int pagina, int numregpag)
			throws SQLException, Exception {

		List<Autor> listasautores;
		listasautores = new ArrayList<Autor>();
		Connection con = null;
		ResultSet rs = null;
		PreparedStatement st = null;
		try {
			Conexion miconex = new Conexion();
			con = miconex.getConexion();
			String ordenSql = "SELECT idAutor, nombre, fechaNacimiento " +
                    "FROM ( " +
                    "    SELECT ROWNUM AS FILA, idAutor, nombre, fechaNacimiento " +
                    "    FROM ( " +
                    "        SELECT idAutor, nombre, fechaNacimiento " +
                    "        FROM autor " +
                    "        ORDER BY nombre " +
                    "    ) " +
                    ") " +
                    "WHERE FILA >= ? AND FILA <= ?";
//			String ordenSql = "SELECT IDSOCIO,EMAIL,NOMBRE,DIRECCION FROM SOCIO";
			System.out.println("La orden lanzada es: " + ordenSql);
			st = con.prepareStatement(ordenSql);
			st.setInt(1, (pagina * numregpag) + 1);
			st.setInt(2, (pagina * numregpag) + numregpag);
			rs = st.executeQuery();
			//Ahora tengo todas las tuplas de socio
			while (rs.next()) {
				Autor miautor= new Autor();
				miautor.setNombre(rs.getNString("nombre"));
				miautor.setIdAutor(rs.getInt("idautor"));
				miautor.setFechaNacimiento(rs.getDate("fechaNacimiento"));
				listasautores.add(miautor);
			}
			//ya tengo la lista con todos los socio.
			//tengo que seleccionar solo los que incluyen en la página pedida
//			List<Socio> listaParcial = new ArrayList<Socio>();
//			listaParcial = listasocios.subList((pagina * numregpag), (((pagina * numregpag)+ numregpag <listasocios.size()) ? (pagina * numregpag) + numregpag : listasocios.size() ));
			
//			for (int i = (pagina * numregpag); i < (((pagina * numregpag)+ numregpag <listasocios.size()) ? (pagina * numregpag) + numregpag : listasocios.size() ) ; i++) {
//				listaParcial.add(listasocios.get(i));
//			}
			
		} catch (SQLException se) {
			throw se;
		} catch (Exception e) {
			throw e;
		} finally {
			if (rs != null)
				rs.close();
			if (st != null)
				st.close();
			if (con != null)
				con.close();

		}
		return listasautores;
	}
	
	public int getTotalRegistros() throws SQLException, Exception {
		Connection con = null;
		ResultSet rs = null;
		Statement st = null;
		int numeroRegistros = 0;
		try {
			Conexion miconex = new Conexion();
			con = miconex.getConexion();
			st = con.createStatement();
			String ordenSQL = "SELECT COUNT(*) NUMEROREGISTROS FROM AUTOR";
			rs = st.executeQuery(ordenSQL);
			rs.next();
			numeroRegistros = rs.getInt("NUMEROREGISTROS");
		} catch (SQLException se) {
			throw se;
		} catch (Exception e) {
			throw e;
		} finally {
			if (rs != null)
				rs.close();
			if (st != null)
				st.close();
			if (con != null)
				con.close();

		}
		return numeroRegistros;
	}

}
