package dao;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;

import conexiones.Conexion;
import entidades.Prestamo;
import entidades.Socio;
import excepciones.PrestamoException;

public class DaoPrestamo {

    public DaoPrestamo() {
    }
/********************************************************************************/
    public void insertaPrestamo(Prestamo p)throws PrestamoException,SQLException,Exception{
       String ordenSQL;
       Connection con=null;
       PreparedStatement sentencia=null;
       DaoEjemplar daoEjemplar=new DaoEjemplar();
       if(daoEjemplar.findEjemplarById(p.getIdejemplar())==null)
    	   throw new PrestamoException("Ejemplar no existente o dado de baja");  
        Prestamo prestamo = findPrestamoById(p.getIdejemplar());    
       if(prestamo!=null)
			throw new PrestamoException("Préstamo duplicado. El ejemplar indicado está en préstamo");
       DaoSocio daoSocio=new DaoSocio();
       if(daoSocio.findSocioById(p.getIdsocio())==null) {
    	   throw new PrestamoException("Socio no existente");
       }
       ArrayList<Socio> sociosmorosos=daoSocio.listadoSociosMorosos();
       for(Socio s:sociosmorosos) {
    	   if(s.getIdSocio()==p.getIdsocio())
    		   throw new PrestamoException("Socio moroso. No se puede realizar el prémstamo");
       }
       ArrayList<Prestamo> prestamosfueraplazo=listadoPrestamosFueraPlazo(p.getIdsocio());
       if(!prestamosfueraplazo.isEmpty()) {
    	   throw new PrestamoException("Socio con préstamos fuera de plazo. No se puede realizar el prétamo");
    	   
       }
    
       
        try{
            Conexion miconex=new Conexion();
            con=miconex.getConexion();
            ordenSQL="select to_char(limitepenalizacion,'dd-mm-yyyy') fechalimitepenalizacion from sociopenalizado where idsocio=? and limitepenalizacion>sysdate";
            sentencia=con.prepareStatement(ordenSQL);
            sentencia.setInt(1,p.getIdsocio());
            ResultSet rs=sentencia.executeQuery();
			if (rs.next()) {
				String fechalimitepenalizacion = rs.getString("fechalimitepenalizacion");
				throw new PrestamoException("Socio penalizado hasta el " + fechalimitepenalizacion);
			}
			sentencia.close();
			rs.close();
            ordenSQL= "SELECT COUNT(*) AS numeroejemplares " +
                    "FROM prestamo " +
                    "JOIN ejemplar ON prestamo.idejemplar = ejemplar.idejemplar " +
                    "JOIN libro ON ejemplar.isbn = libro.isbn " +
                    "WHERE prestamo.idsocio = ? AND libro.isbn = ?";
            sentencia=con.prepareStatement(ordenSQL);
            sentencia.setInt(1,p.getIdsocio());
            sentencia.setString(2,daoEjemplar.findEjemplarById(p.getIdejemplar()).getIsbn());
            rs=sentencia.executeQuery();
            if (rs.next()) {
                int numeroejemplares = rs.getInt("numeroejemplares");
                if (numeroejemplares != 0) {
                    throw new PrestamoException("El socio ya tiene un ejemplar de este libro en préstamo");
                }
            } else {
                throw new SQLException("Error al obtener el conteo de ejemplares en préstamo.");
            }
			sentencia.close();
			rs.close();
            LocalDate fechadevolcion = LocalDate.now();
            fechadevolcion = fechadevolcion.plusDays(5);
            int diasemana = fechadevolcion.getDayOfWeek().getValue();
			if (diasemana == 6) {
				fechadevolcion = fechadevolcion.plusDays(2);
			} else if (diasemana == 7) {
				fechadevolcion = fechadevolcion.plusDays(1);
			}
            ordenSQL="INSERT INTO PRESTAMO(IDEJEMPLAR,IDSOCIO,FECHAPRESTAMO,fechalimitedevolucion) VALUES(?,?,SYSDATE, ?)";
            sentencia=con.prepareStatement(ordenSQL);
            sentencia.setInt(1,p.getIdejemplar());
            sentencia.setLong(2,p.getIdsocio());
            sentencia.setObject(3, fechadevolcion);
            sentencia.executeUpdate();
            sentencia.close();
            rs.close();
            
       }catch(SQLException se){
               throw se;
       }catch(Exception e){
             throw e;
       }
        finally{
        	if(sentencia!=null)
        		sentencia.close();
        	if(con!=null)
               con.close();
        }
    }
    /*********************************************************************************************************************************************************/
    public void borraPrestamo(int ejemplarid) throws PrestamoException,SQLException,Exception {
        String ordenSQL;
        int resultado = 0;
        LocalDate localDate = LocalDate.now();
        Date sqlDate = Date.valueOf(localDate);
        Prestamo prestamo = findPrestamoById(ejemplarid);
        Connection con = null;
        PreparedStatement sentencia = null;
        DaoEjemplar daoEjemplar = new DaoEjemplar();
        ResultSet rs = null;

        if (daoEjemplar.findEjemplarById(ejemplarid) == null) {
            throw new PrestamoException("Ejemplar no existente o dado de baja");
        }
        if (prestamo == null) {
            throw new PrestamoException("Préstamo no existente");
        }

        try {
            Conexion miconex = new Conexion();
            con = miconex.getConexion();

            // Inicia transacción
            con.setAutoCommit(false);
            if (sqlDate.after(prestamo.getFechalimitedevolucion())) {
            	
               
                LocalDate limite = LocalDate.now().plusDays(15);
                ordenSQL = "INSERT INTO sociopenalizado (idsocio, limitepenalizacion) VALUES (?, ?)";
                sentencia = con.prepareStatement(ordenSQL);
                sentencia.setInt(1, prestamo.getIdsocio());
                sentencia.setObject(2, limite);
                sentencia.executeUpdate();
                sentencia.close();
               
            }
          

            // Borrar el préstamo
            ordenSQL = "DELETE FROM PRESTAMO WHERE IDEJEMPLAR=?";
            System.out.println("La ORDEN DE BORRADO ES: " + ordenSQL);
            sentencia = con.prepareStatement(ordenSQL);
            sentencia.setInt(1, ejemplarid);
            resultado = sentencia.executeUpdate();
            System.out.println("Resultado de la eliminación: " + resultado);
            sentencia.close();
           
           
           

           
                ordenSQL = "INSERT INTO devolucion (idejemplar, idsocio, fechaprestamo, fechadevolucion) VALUES (?, ?, ?, SYSDATE)";
                sentencia = con.prepareStatement(ordenSQL);
                sentencia.setInt(1, prestamo.getIdejemplar());
                sentencia.setInt(2, prestamo.getIdsocio());
                sentencia.setDate(3, prestamo.getFechaprestamo()); // Asegúrate que prestamo.getFechaprestamo() sea de tipo java.sql.Date
                sentencia.executeUpdate();
                sentencia.close();
                
                
            
            // Penalizar al socio si corresponde
           

            // Confirmar la transacción
            con.commit();
            System.out.println("Transacción completada con éxito.");

        } catch (SQLException se) {
           
           
        } finally {
           con.setAutoCommit(true);
            if (sentencia != null) {
                sentencia.close();
            }
            if (con != null) {
                con.close();
            }
        }
      
    }

    /******************************************************************************************************/
    public ArrayList<Prestamo>listadoPrestamosFueraPlazo(long socio)throws SQLException,Exception{
       String ordenSQL;
       ArrayList<Prestamo> prestamosfueraplazo;
       prestamosfueraplazo = new ArrayList<Prestamo>();
       try{
             Conexion miconex=new Conexion();
             Connection con=miconex.getConexion();
             ordenSQL="SELECT IDEJEMPLAR,IDSOCIO,NOMBRE,TITULO,DIAS_DEMORA,FECHAPRESTAMO "+
                      "FROM(SELECT P.IDEJEMPLAR,P.IDSOCIO,S.NOMBRE,L.TITULO,(TRUNC(SYSDATE)-TRUNC(FECHALIMITEDEVOLUCION))DIAS_DEMORA,P.FECHAPRESTAMO "+
                      "FROM SOCIO S,PRESTAMO P,EJEMPLAR E,LIBRO L "+
                      "WHERE S.IDSOCIO=P.IDSOCIO "+
                      "AND P.IDEJEMPLAR=E.IDEJEMPLAR "+
                      "AND E.ISBN=L.ISBN "+
                      "AND TRUNC(FECHALIMITEDEVOLUCION)<TRUNC(SYSDATE)) "+
                      "WHERE IDSOCIO=?";
             PreparedStatement sentencia=con.prepareStatement(ordenSQL);
             sentencia.setLong(1,socio);
             ResultSet rs=sentencia.executeQuery();
             while(rs.next()){
                Prestamo miPrestamo=new Prestamo();
                miPrestamo.setIdejemplar(rs.getInt("IDEJEMPLAR"));
                miPrestamo.setIdsocio(rs.getInt("IDSOCIO"));
                miPrestamo.setNombreSocio(rs.getString("NOMBRE"));
                miPrestamo.setTitulo(rs.getString("TITULO"));
                miPrestamo.setDiasDemora(rs.getInt("DIAS_DEMORA"));
                miPrestamo.setFechaprestamo(rs.getDate("FECHAPRESTAMO"));
                prestamosfueraplazo.add(miPrestamo);
             }
             rs.close();
             sentencia.close();
             con.close();
       } catch (SQLException se) {
               throw se;
       } catch (Exception e) {
               throw e;
       }
       return prestamosfueraplazo;
       }
    
    /******************************************************************************************************/
    public Prestamo findPrestamoById(int idejemplar)throws SQLException,Exception {
    	
        Connection con=null;
        PreparedStatement ps=null;	
        Conexion conexion=new Conexion();
        ResultSet rs= null;
        Prestamo prestamo=null;
        try {
			con=conexion.getConexion();
			ps=con.prepareStatement("SELECT IDEJEMPLAR,IDSOCIO,FECHAPRESTAMO,FECHALIMITEDEVOLUCION "+
			          				"FROM PRESTAMO "+
					  				"WHERE IDEJEMPLAR=?");
			ps.setInt(1, idejemplar);
			rs=ps.executeQuery();
			if(rs.next()) {
				prestamo=new Prestamo();
				prestamo.setIdejemplar(rs.getInt("IDEJEMPLAR"));
				prestamo.setIdsocio(rs.getInt("IDSOCIO"));
				prestamo.setFechaprestamo(rs.getDate("FECHAPRESTAMO"));
				prestamo.setFechalimitedevolucion(rs.getDate("FECHALIMITEDEVOLUCION"));	
			}
					
		} catch (SQLException sqle) {
			throw sqle;
		} catch (Exception e) {
			throw e;
		}
        finally{
           	if(rs!=null)
           		rs.close();
           	if(con!=null)
                  con.close();
           }        
        return prestamo;
    }
    
    /***************************FIN DE LA CLASE DaoPrestamo **********************************************************************/
}